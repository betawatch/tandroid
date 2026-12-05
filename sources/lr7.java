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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lr7 extends e implements pn6, nt7, q9d {
    public static final hd4 E0 = new hd4(null, 0, null);
    public final HashMap A0;
    public final int[] B0;
    public tb C0;
    public jm0 D0;
    public el3 E;
    public float F;
    public ValueAnimator G;
    public int H;
    public yx8 I;
    public b61 J;
    public Boolean K;
    public ar7 L;
    public usa M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public lq7 S;
    public tsa T;
    public boolean U;
    public final ir7 V;
    public final HashMap W;
    public final HashMap X;
    public final dr7[] Y;
    public final fd4[] Z;
    public h35 a;
    public final lq7 a0;
    public final hr7[] b;
    public final pd4 b0;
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
    public final ts7 o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final HashSet r0;
    public boolean s;
    public final nr7[] s0;
    public u89 t0;
    public u89 u0;
    public int v0;
    public int w;
    public boolean w0;
    public is1 x;
    public boolean x0;
    public yq7 y;
    public int y0;
    public ok5 z0;

    public lr7() {
        super(null);
        byte b = 0;
        this.b = new hr7[]{new hr7(), new hr7(), new hr7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = tla.R0;
        this.R = "";
        boolean z = kh7.e1().getBoolean("news_expanded", false);
        this.U = z;
        float f = z ? 1.0f : 0.0f;
        this.V = new ir7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new dr7[3];
        this.Z = new fd4[3];
        this.a0 = new lq7(this, (byte) 7);
        this.b0 = new pd4(new zt3((byte) 23), new ad4(gd4.i(this.currentAccount), b));
        this.e0 = -1;
        this.j0 = new HashSet();
        this.k0 = new HashSet();
        this.l0 = 1;
        this.o0 = new ts7(this.currentAccount, new mq7(this, (byte) 4));
        this.r0 = new HashSet();
        this.s0 = new nr7[2];
        this.v0 = -1;
        this.y0 = -1;
        this.A0 = new HashMap();
        this.B0 = new int[]{-1, -1, -1};
    }

    public static String A1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(e97.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static boolean O0(hr7 hr7Var) {
        ArrayList arrayList = hr7Var.a;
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

    public static boolean P0(hr7 hr7Var) {
        ArrayList arrayList = hr7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof e97) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList Q1(int i) {
        String l = ts7.l(i);
        ArrayList arrayList = new ArrayList();
        ArrayList o = ncc.o(l);
        int size = o.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = o.get(i2);
            i2++;
            String i3 = ts7.i(((fcc) obj).a);
            if (!i3.isEmpty() && !i3.equals(l) && !arrayList.contains(i3)) {
                arrayList.add(i3);
            }
        }
        String language = Locale.getDefault().getLanguage();
        String lowerCase = TextUtils.isEmpty(language) ? "en" : language.toLowerCase();
        if (!lowerCase.equals(l) && !arrayList.contains(lowerCase)) {
            arrayList.add(0, lowerCase);
        }
        return arrayList;
    }

    public static float R0(View view, float f) {
        int height;
        if (view instanceof ic4) {
            ic4 ic4Var = (ic4) view;
            if (f < 0.0f) {
                f = ic4Var.getProgress();
            }
            height = pl.W1(Math.max(0.0f, Math.min(1.0f, f)), ic4Var.g0, ic4Var.h0);
        } else {
            if (view instanceof rb4) {
                rb4 rb4Var = (rb4) view;
                if (f < 0.0f) {
                    f = rb4Var.getProgress();
                }
                return (1.0f - rb4Var.g0) * pl.W1(Math.max(0.0f, Math.min(1.0f, f)), rb4Var.S.p, rb4Var.T.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static void S1(hr7 hr7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = hr7Var.a;
            HashSet hashSet = hr7Var.b;
            if (i >= arrayList.size()) {
                return;
            }
            if ((arrayList.get(i) instanceof e97) && (i2 = i2 + 1) > 300) {
                int i3 = i - 1;
                e97 e97Var = (e97) arrayList.remove(i);
                ArrayList arrayList2 = (ArrayList) hr7Var.c.remove(e97Var);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        e97 e97Var2 = (e97) obj;
                        if (e97Var2 != null && e97Var2.k != null) {
                            hashSet.remove(e97.B0(e97Var2.k) + ":" + e97Var2.k.id);
                        }
                    }
                } else if (e97Var.k != null) {
                    hashSet.remove(e97.B0(e97Var.k) + ":" + e97Var.k.id);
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

    public static void h0(vc4 vc4Var, int i, HashSet hashSet) {
        ArrayList arrayList = vc4Var.i;
        String l = ts7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        ArrayList Q1 = Q1(i);
        int size = Q1.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = Q1.get(i3);
            i3++;
            String str = (String) obj;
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
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            String str3 = (String) obj2;
            String G0 = dbc.G0(str3);
            if (G0 == null) {
                G0 = str3;
            }
            arrayList.add(new tc4(G0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                vc4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131747939, null).concat(" ￼"));
        no2 no2Var = new no2(R.drawable.news_chevron_down, 2);
        no2Var.c(pl.M(12.0f));
        spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new tc4(spannableStringBuilder, "more", null));
    }

    public static void j0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(j63.h).withEndAction(z ? null : new ob7(viewGroup, (byte) 11)).start();
    }

    public static void o0(hr7 hr7Var, List list, hd4 hd4Var) {
        HashMap hashMap = hr7Var.d;
        if (hd4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(A1(message))) {
                    hashMap.put(A1(message), hd4Var);
                }
            }
        }
    }

    public static TLRPC.Message u1(ArrayList arrayList) {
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

    public static String w1(int i, e97 e97Var) {
        return i + "_" + e97.B0(e97Var.k) + "_" + e97Var.f1();
    }

    public final void A0(Context context, int i) {
        hr7 hr7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        jr7 jr7Var = new jr7(context);
        jm0 jm0Var = this.D0;
        jm0 jm0Var2 = jm0Var;
        if (jm0Var == null) {
            h35 h35Var = new h35();
            this.a = h35Var;
            h35Var.a(getThemedColor(lvb.d6));
            jm0 jm0Var3 = new jm0(h35Var, h35Var, h35Var);
            this.D0 = jm0Var3;
            jm0Var2 = jm0Var3;
        }
        hm0 c = jm0Var2.c(jr7Var, new am0(lvb.d6, this.resourceProvider), false);
        c.r(pl.M(8.0f));
        c.s(pl.M(22.0f));
        jr7Var.setBackground(c);
        jr7Var.setPadding(pl.M(11.0f), pl.M(11.0f), pl.M(11.0f), pl.M(11.0f));
        x6f.b(jr7Var, 0.02f, 1.2f);
        int i2 = lvb.Ji;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(pl.M(14.0f), 0, pl.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = pl.M(19.0f);
        int themedColor2 = getThemedColor(lvb.Fi);
        int p1 = lvb.p1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(lvb.i0(M, M, M, M, themedColor2, p1, p1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, j0f.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(pl.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(ag6.M0(2131747974, null));
        linearLayout.addView(textView, j0f.t(-2, -2, 16, 5, 0, 0, 0));
        jr7Var.addView(linearLayout, j0f.e(-2, -1, 17));
        jr7Var.setOnClickListener(new w0(this, i, (byte) 14));
        jr7Var.setVisibility(8);
        jr7Var.setAlpha(0.0f);
        frameLayout.addView(jr7Var, j0f.e(-2, -1, 17));
        hr7Var.j = frameLayout;
        hr7Var.k = jr7Var;
        hr7Var.l = linearLayout;
        hr7Var.m = imageView;
        hr7Var.n = textView;
        hr7Var.o = Boolean.FALSE;
    }

    @Override // pn6
    public final k35 B() {
        return getBaseSimpleGlass().f();
    }

    public final void B0(String str) {
        HashSet f = es7.f(this.currentAccount);
        if (f == null) {
            f = new HashSet();
        }
        if (f.add(str)) {
            es7.m(this.currentAccount, f);
            es7.i(this.currentAccount, null);
        }
        n0();
        boolean[] zArr = new boolean[1];
        c41.b0(this).K(R.raw.msg_translate, dbc.z0(pl.U2(ag6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, dbc.F0(str, zArr, null)))), ag6.M0(2131745167, null), new lq7(this, (byte) 14)).j();
    }

    public final void B1(jd4 jd4Var) {
        this.b0.b();
        String i = gd4.i(this.currentAccount);
        if (i != null) {
            gd4.e.postRunnable(new zc4(i, jd4Var, (byte) 0));
        }
    }

    public final String C0(int i, e97 e97Var) {
        String j;
        if (i == 0 && e97Var != null && ts7.f(this.currentAccount)) {
            TLRPC.Message message = e97Var.k;
            ts7 ts7Var = this.o0;
            if (ts7Var.k(message) != 0 && (j = ts7Var.j(e97Var.k)) != null && !"?".equals(j) && dbc.F0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final void C1(int i) {
        nr7 g0 = g0(i);
        if (g0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        kq7 kq7Var = new kq7(this, i, (byte) 1);
        if (g0.g || g0.h || !g0.c.isEmpty()) {
            return;
        }
        g0.g = true;
        TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
        tL_feed_getSponsoredMessages.for_you = g0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(g0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new qc((byte) 0), new xe7(g0, kq7Var, (byte) 3));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final jd4 D0(int i, e97 e97Var, String str, String str2) {
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-e97.B0(e97Var.k)));
        long B0 = e97.B0(e97Var.k);
        long j = (M0 == null || M0.min) ? 0L : M0.access_hash;
        hr7[] hr7VarArr = this.b;
        Integer num = (Integer) hr7VarArr[i].e.get(A1(e97Var.k));
        return new jd4(B0, j, num != null ? num.intValue() : e97Var.f1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (hd4) hr7VarArr[i].d.get(A1(e97Var.k)), gd4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final void D1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            hr7 hr7Var = this.b[i];
            ak7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = hr7Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof e97) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    e97 e97Var = (e97) obj;
                    ArrayList arrayList3 = (ArrayList) hr7Var.c.get(e97Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = e97Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            e97 e97Var2 = (e97) obj2;
                            if (e97Var2 != null && (message = e97Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            TL_feed.FeedPosition feedPosition = hr7Var.G;
            TL_feed.FeedPosition feedPosition2 = hr7Var.H;
            messagesStorage.getClass();
            messagesStorage.a.b(new zb7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) feedPosition, (Object) feedPosition2, (byte) 23));
        }
    }

    public final LinearLayout E0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(pl.M(220.0f));
        linearLayout.setMinimumHeight(pl.M(64.0f));
        int themedColor = getThemedColor(lvb.F8);
        int themedColor2 = getThemedColor(lvb.E8);
        int themedColor3 = getThemedColor(lvb.I5);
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
            linearLayout2.addView(imageView, j0f.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(ag6.M0(z ? 2131747979 : 2131747972, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, j0f.t(-2, -2, 1, 0, 3, 0, 0));
            float M = pl.M(i);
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
            linearLayout2.setOnClickListener(new ey2(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, j0f.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final void E1(int i) {
        hr7 hr7Var;
        gr7 gr7Var;
        if (i >= 0) {
            hr7[] hr7VarArr = this.b;
            if (i >= hr7VarArr.length || (gr7Var = (hr7Var = hr7VarArr[i]).g) == null) {
                return;
            }
            if (gr7Var.f3.K0() < 2) {
                hr7Var.g.C0(0);
                return;
            }
            this.Y[i] = null;
            p07 p07Var = hr7Var.h;
            if (p07Var == null) {
                gr7 gr7Var2 = hr7Var.g;
                p07Var = new p07(gr7Var2, gr7Var2.f3);
                hr7Var.h = p07Var;
                p07Var.n = new iq7(this);
                p07Var.r = new fy3(this, (byte) 1);
            }
            p07Var.o(1);
            hr7Var.h.n(0, 0, false, false);
        }
    }

    public final int F0(int i) {
        hr7 hr7Var = this.b[i];
        gr7 gr7Var = hr7Var.g;
        int i2 = -1;
        if (gr7Var != null && gr7Var.getChildCount() != 0) {
            int round = Math.round(L0(i));
            for (int i3 = 0; i3 < hr7Var.g.getChildCount(); i3++) {
                View childAt = hr7Var.g.getChildAt(i3);
                hr7Var.g.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getBottom() > pl.M(1.0f) + round && (i2 < 0 || S < i2)) {
                    i2 = S;
                }
            }
        }
        return i2;
    }

    public final void F1(String str) {
        if (str.equals(this.R)) {
            return;
        }
        this.R = str;
        hr7[] hr7VarArr = this.b;
        hr7 hr7Var = hr7VarArr[2];
        lq7 lq7Var = this.S;
        if (lq7Var != null) {
            pl.r(lq7Var);
        }
        this.S = null;
        hr7Var.a.clear();
        hr7Var.b.clear();
        hr7Var.c.clear();
        hr7Var.d.clear();
        r0(2);
        hr7Var.e.clear();
        hr7Var.p = null;
        hr7Var.t = false;
        hr7Var.v = false;
        hr7Var.u = false;
        hr7Var.w = false;
        T1(hr7Var);
        byte b = 1;
        boolean z = this.N && !TextUtils.isEmpty(this.R);
        if (this.O != z) {
            this.O = z;
            gr7 gr7Var = hr7VarArr[2].g;
            j0(this.x, !z);
            j0(gr7Var, z);
            if (z) {
                gr7Var.z0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new nq7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        lq7 lq7Var2 = new lq7(this, b);
        this.S = lq7Var2;
        pl.f3(lq7Var2, 500L);
    }

    @Override // pn6
    public final void G() {
        u0();
        is1 is1Var = this.x;
        if (is1Var != null) {
            p1(is1Var.getCurrentPosition());
        }
    }

    public final void G0() {
        if (kh7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false)) {
            return;
        }
        kh7.s1(this.currentAccount).a4.edit().putBoolean("news_pinch_done", true).apply();
        this.w0 = true;
        this.x0 = this.V.b > 0.5f;
        hr7[] hr7VarArr = this.b;
        T1(hr7VarArr[0]);
        T1(hr7VarArr[1]);
    }

    public final float G1(int i) {
        gr7 gr7Var;
        View m;
        int M = pl.M(48.0f);
        if (i < 0 || i >= 2 || (gr7Var = this.b[i].g) == null || gr7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (gr7Var.f3.K0() > 0 || (m = gr7Var.f3.m(0)) == null || (gr7Var.W1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, gr7Var.getPaddingTop() - m.getY()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r0.equals(r4.e) == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int H0() {
        if (!this.N) {
            is1 is1Var = this.x;
            int currentPosition = is1Var != null ? is1Var.getCurrentPosition() : 0;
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
            if (currentPosition == 1 && this.i0 == 0 && this.m0 && N1() == 2 && !this.j0.equals(this.k0)) {
                return 2;
            }
        }
        return 0;
    }

    public final void H1(int i, e97 e97Var, boolean z) {
        B1(D0(i, e97Var, z ? "feed.likePost" : "feed.dislikePost", null));
        if (z) {
            zt2.u(null, 2131747978, c41.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        es7.k(this.currentAccount, -e97.B0(e97Var.k), new mq7(this, (byte) 5), true);
        hr7 hr7Var = this.b[i];
        if (hr7Var.a.remove(e97Var)) {
            hr7Var.c.remove(e97Var);
            T1(hr7Var);
        }
        zt2.u(null, 2131747971, c41.b0(this), R.raw.news_thumb_down, 36);
    }

    public final void I0(int i, e97 e97Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-e97.B0(e97Var.k)));
        if (TextUtils.isEmpty(ne2.K(M0, false))) {
            sb = null;
        } else {
            String K = ne2.K(getMessagesController().M0(Long.valueOf(-e97.B0(e97Var.k))), false);
            String k = a10.k(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = a10.l(k, "c/");
                l.append(-e97.B0(e97Var.k));
                l.append("/");
                l.append(e97Var.f1());
                sb = l.toString();
            } else {
                StringBuilder p = xq8.p(k, K, "/");
                p.append(e97Var.f1());
                sb = p.toString();
            }
        }
        fla flaVar = new fla(getParentActivity(), arrayList, null, ne2.V(M0), sb, false, this.resourceProvider);
        flaVar.j2 = new xp((Object) this, i, (Object) e97Var, (byte) 10);
        showDialog(flaVar);
    }

    public final void I1(boolean z, boolean z2) {
        hr7[] hr7VarArr;
        if (this.U != z) {
            this.U = z;
            Arrays.fill(this.B0, -1);
            V1(true);
            kh7.e1().edit().putBoolean("news_expanded", z).apply();
            N0();
            int i = 0;
            while (true) {
                hr7VarArr = this.b;
                if (i >= hr7VarArr.length) {
                    break;
                }
                dr7[] dr7VarArr = this.Y;
                if (z2) {
                    dr7 dr7Var = dr7VarArr[i];
                    if (dr7Var != null) {
                        dr7Var.d = false;
                    }
                } else {
                    dr7VarArr[i] = s0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.W.values().iterator();
            while (it.hasNext()) {
                ((ir7) it.next()).a(f);
            }
            this.V.a(f);
            if (kh7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) || this.w0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                T1(hr7VarArr[i2]);
            }
        }
    }

    public final int J0() {
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (nsaVar.getOccupyStatusBar() ? pl.m : 0);
    }

    public final void J1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof qn6) {
                    ((qn6) eVar).F.a(z, true);
                }
            }
        }
    }

    public final int K0(int i) {
        int M = pl.M((H0() != 0 ? 60 : 0) + 72) + this.H;
        return i == 2 ? Math.max(M, this.P) : M;
    }

    public final void K1(boolean z) {
        if (this.N == z) {
            return;
        }
        this.N = z;
        if (!z) {
            F1("");
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        this.G = ofFloat;
        ofFloat.addUpdateListener(new nq7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(j63.h);
        this.G.start();
        W1(0, true);
        W1(1, true);
        U1(true);
    }

    public final float L0(int i) {
        return Math.max(J0(), ((pl.M(48.0f) + (J0() - pl.M(9.0f))) - pl.M(4.0f)) - G1(i));
    }

    public final void L1(rb4 rb4Var) {
        final mr7 ad = rb4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final ny5 L = ny5.L(this, rb4Var);
                ny5 M = L.M();
                b8 b8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, ag6.M0(2131753741, null), new oo1(L, b), false);
                M.k();
                byte b2 = 3;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = l11.x(parse, null, null, l11.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: tq7
                        public final /* synthetic */ lr7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            mr7 mr7Var = ad;
                            ny5 ny5Var = L;
                            lr7 lr7Var = this.b;
                            switch (b3) {
                                case 0:
                                    ny5Var.v();
                                    lr7Var.t1(mr7Var);
                                    break;
                                default:
                                    lr7Var.h1(ny5Var, mr7Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof b8) {
                        b8 b8Var2 = (b8) C;
                        b8Var2.setMultiline(false);
                        om textView = b8Var2.getTextView();
                        textView.setMaxWidth(pl.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, b2));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new uq7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b3 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new uq7(this, ad, b3), false);
                }
                byte b4 = 6;
                L.b(R.drawable.msg_channel, ag6.M0(2131744846, null), new a20(L, M, b4), false);
                L.k();
                L.b(R.drawable.msg_copy, ag6.M0(2131751724, null), new uq7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, ag6.M0(2131754939, null), new lq7(this, b4), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, ag6.M0(2131745902, null), new Runnable(this) { // from class: tq7
                        public final /* synthetic */ lr7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            mr7 mr7Var = ad;
                            ny5 ny5Var = L;
                            lr7 lr7Var = this.b;
                            switch (b32) {
                                case 0:
                                    ny5Var.v();
                                    lr7Var.t1(mr7Var);
                                    break;
                                default:
                                    lr7Var.h1(ny5Var, mr7Var);
                                    break;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.H;
                if (linearLayout != null) {
                    b8 b8Var3 = null;
                    for (int i = 0; i < linearLayout.getChildCount(); i++) {
                        if (linearLayout.getChildAt(i) instanceof b8) {
                            if (b8Var == null) {
                                b8Var = (b8) linearLayout.getChildAt(i);
                            }
                            b8Var3 = (b8) linearLayout.getChildAt(i);
                        }
                    }
                    if (b8Var != null) {
                        b8Var.m(12, true, b8Var == b8Var3);
                    }
                    if (b8Var3 != null && b8Var3 != b8Var) {
                        b8Var3.m(12, false, true);
                    }
                }
                int M2 = pl.M(16.0f) + pl.M(8.0f) + (pl.M(48.0f) * (tL_sponsoredMessage.can_report ? 4 : 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int J0 = J0() + iArr[1];
                int M3 = pl.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int height = (this.fragmentView.getRootView().getHeight() - J0) - M3;
                int width = rb4Var.getWidth();
                int height2 = rb4Var.getHeight();
                float M4 = width - pl.M(16.0f);
                float f = width;
                float x = wx6.x((height - M2) - pl.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = pl.M(22.0f) / x;
                N0();
                L.Z(new er7(M5, x, getThemedColor(lvb.d6)));
                L.x = true;
                L.y = true;
                L.C = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.R = true;
                L.a0 = x;
                L.Z = true;
                L.V = J0;
                L.W = M3;
                L.n0 = true;
                L.f0 = true;
                L.S = (byte) 3;
                L.d0(((1.0f - x) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final int M0() {
        nsa nsaVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - pl.M(48.0f)) / 2) + ((nsaVar == null || !nsaVar.getOccupyStatusBar()) ? 0 : pl.m);
    }

    public final void M1() {
        nsa nsaVar;
        View backButton;
        gr7 gr7Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (nsaVar = this.simpleActionBar) == null || (backButton = nsaVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        ok5 ok5Var = this.z0;
        if (ok5Var != null) {
            ok5Var.f(true);
        }
        ok5 ok5Var2 = new ok5(getParentActivity(), 1);
        ok5Var2.q(true);
        ok5Var2.d = 3500L;
        ok5Var2.U = true;
        ok5Var2.e = true;
        ok5Var2.r(12.0f);
        ok5Var2.n(11.0f, 7.15f, 11.0f, 6.85f);
        ok5Var2.v(14.0f);
        ok5Var2.g1 = pl.O(16.0f);
        ok5Var2.E = pl.O(7.0f);
        ok5Var2.F = pl.O(6.0f);
        ok5Var2.h1 = pl.O(2.5f);
        ok5Var2.i1 = pl.O(4.0f);
        this.z0 = ok5Var2;
        ok5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, pl.M(8.0f), 0);
        is1 is1Var = this.x;
        hr7 hr7Var = this.b[is1Var != null ? is1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (gr7Var = hr7Var.g) == null) {
            ok5Var2.l(getBaseSimpleGlass().c);
        } else {
            ok5Var2.V0 = gr7Var;
            ok5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131747956, null));
        spannableStringBuilder.setSpan(new ofc(pl.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) ag6.M0(2131747955, null));
        ok5Var2.u(spannableStringBuilder);
        ok5Var2.r0 = new mj7(this, ok5Var2, (byte) 6);
        ((FrameLayout) this.fragmentView).addView(ok5Var2, j0f.e(-1, rt7.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        ok5Var2.p(0.0f, scaleX - ok5Var2.getPaddingLeft());
        ok5Var2.setTranslationY((height - pl.O(1.67f)) + pl.M(4.0f));
        ok5Var2.w();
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

    public final int N1() {
        byte b = this.i0;
        if (b != 0) {
            return b;
        }
        if (kh7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false) || es7.b(this.currentAccount) <= 0) {
            return (kh7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false) || es7.d(this.currentAccount).isEmpty()) ? 0 : 2;
        }
        return 1;
    }

    public final HashSet O1() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof e97) {
                long B0 = e97.B0(((e97) obj).k);
                if (hashSet2.add(Long.valueOf(B0)) && es7.g(this.currentAccount, B0)) {
                    hashSet.add(Long.valueOf(B0));
                }
            }
        }
        return hashSet;
    }

    public final void P1(int i) {
        gr7 gr7Var;
        if (this.h || this.N) {
            return;
        }
        if (i == 0 || i == 1) {
            is1 is1Var = this.x;
            if (is1Var == null || is1Var.getCurrentPosition() == i) {
                hr7 hr7Var = this.b[i];
                HashSet hashSet = hr7Var.f;
                if (hashSet.isEmpty() || (gr7Var = hr7Var.g) == null || gr7Var.getChildCount() == 0) {
                    return;
                }
                gr7 gr7Var2 = hr7Var.g;
                int round = Math.round(L0(i));
                int height = gr7Var2.getHeight() - gr7Var2.getPaddingBottom();
                View m = gr7Var2.f3.m(0);
                if (m == null || m.getTop() < round - pl.M(1.0f)) {
                    int i2 = -1;
                    if (gr7Var2.canScrollVertically(-1)) {
                        for (int i3 = 0; i3 < gr7Var2.getChildCount(); i3++) {
                            View childAt = gr7Var2.getChildAt(i3);
                            int S = RecyclerView.S(childAt);
                            if (S >= 0 && childAt.getTop() >= round - pl.M(1.0f) && childAt.getBottom() <= pl.M(1.0f) + height && (i2 < 0 || S < i2)) {
                                i2 = S;
                            }
                        }
                        if (i2 >= 0) {
                            HashSet hashSet2 = new HashSet();
                            for (int i4 = 0; i4 < i2; i4++) {
                                rfc G = gr7Var2.g3.G(i4);
                                if (G != null) {
                                    Object obj = G.H;
                                    if (obj instanceof e97) {
                                        String A1 = A1(((e97) obj).k);
                                        if (hashSet.contains(A1)) {
                                            hashSet2.add(A1);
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

    @Override // q9d
    public final void Q() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        U1(false);
    }

    public final mm0 Q0(boolean z) {
        mm0 mm0Var = new mm0(this.resourceProvider);
        mm0Var.e = new m37((byte) 29);
        mm0Var.f(285212672, 117440511);
        mm0Var.e(TLObject.FLAG_29, 301989887);
        mm0Var.d(TLObject.FLAG_29, 83886079);
        float O = pl.O(z ? 1.75f : 2.667f);
        float O2 = pl.O(z ? 0.6f : 0.85f);
        mm0Var.n = O;
        mm0Var.r = O2;
        float O3 = pl.O(0.4f);
        float O4 = pl.O(0.4f);
        mm0Var.f = O3;
        mm0Var.h = O4;
        return mm0Var;
    }

    public final void R1(int i) {
        hr7 hr7Var;
        gr7 gr7Var;
        ts7 ts7Var;
        if (i != 0 || !ts7.f(this.currentAccount) || (gr7Var = (hr7Var = this.b[i]).g) == null || gr7Var.g3 == null) {
            return;
        }
        int K0 = gr7Var.f3.K0();
        int M0 = hr7Var.g.f3.M0();
        if (K0 >= 0) {
            int size = hr7Var.g.g3.E.size();
            while (true) {
                ts7Var = this.o0;
                byte b = 1;
                if (K0 > M0 || K0 >= size) {
                    break;
                }
                rfc G = hr7Var.g.g3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof e97) {
                        TLRPC.Message message = ((e97) obj).k;
                        int i2 = ts7Var.a;
                        if (ts7.d(message) && ts7.f(i2) && !ts7Var.l) {
                            rs7.b(i2).c(new os7(ts7Var, message, b));
                        }
                    }
                }
                K0++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                rfc G2 = hr7Var.g.g3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof e97) {
                        TLRPC.Message message2 = ((e97) obj2).k;
                        int i5 = ts7Var.a;
                        if (ts7.d(message2) && ts7.f(i5) && !ts7Var.l) {
                            String g = ts7.g(message2);
                            if (!ts7Var.c.containsKey(g) && !ts7Var.d.containsKey(g)) {
                                rs7.b(i5).c(new os7(ts7Var, message2, b2));
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    @Override // q9d
    public final View S() {
        return this.fragmentView;
    }

    public final void S0() {
        tb tbVar = this.C0;
        if (tbVar == null || tbVar.getVisibility() != 0) {
            return;
        }
        this.C0.setVisibility(8);
        this.C0.setBackground(null);
        J1(true);
    }

    public final boolean T0(int i) {
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return false;
        }
        hr7 hr7Var = this.b[i];
        if ((i != 2 && !hr7Var.B) || !hr7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !hr7Var.x) {
            return hr7Var.s || !hr7Var.t;
        }
        return false;
    }

    public final void T1(hr7 hr7Var) {
        gr7 gr7Var = hr7Var.g;
        if (gr7Var != null) {
            gr7Var.g3.O(true);
        }
        if (hr7Var.g == null || !ts7.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            hr7[] hr7VarArr = this.b;
            if (i >= hr7VarArr.length) {
                i = -1;
                break;
            } else if (hr7VarArr[i] == hr7Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            hr7Var.g.post(new kq7(this, i, b));
        }
    }

    public final boolean U0() {
        if (this.V.b()) {
            return true;
        }
        Iterator it = this.W.values().iterator();
        while (it.hasNext()) {
            if (((ir7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            if (((ir7) it2.next()).b()) {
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
    public final void U1(boolean z) {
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
                String M0 = ag6.M0((i2 != 2 || i2 == 3) ? 2131747943 : 2131747967, null);
                this.J.i(M0, z, true);
                this.J.c(size, z);
                this.I.setContentDescription(M0 + ", " + size);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I.getLayoutParams();
                layoutParams.bottomMargin = pl.M(72.0f) + this.H;
                this.I.setLayoutParams(layoutParams);
            }
            this.K = Boolean.valueOf(z2);
            this.I.animate().cancel();
            if (z && z3) {
                yx8 yx8Var = this.I;
                if (z2) {
                    if (yx8Var.getVisibility() != 0) {
                        this.I.setAlpha(0.0f);
                        this.I.setScaleX(0.7f);
                        this.I.setScaleY(0.7f);
                        this.I.setTranslationY(pl.M(10.0f));
                    }
                    this.I.setVisibility(0);
                    this.I.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(j63.h).withEndAction(null).start();
                } else {
                    yx8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(pl.M(10.0f)).setDuration(320L).setInterpolator(j63.h).withEndAction(new lq7(this, (byte) 18)).start();
                }
            } else {
                this.I.setAlpha(z2 ? 1.0f : 0.0f);
                this.I.setScaleX(z2 ? 1.0f : 0.7f);
                this.I.setScaleY(z2 ? 1.0f : 0.7f);
                this.I.setTranslationY(z2 ? 0.0f : pl.M(10.0f));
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
            String M02 = ag6.M0((i22 != 2 || i22 == 3) ? 2131747943 : 2131747967, null);
            this.J.i(M02, z, true);
            this.J.c(size2, z);
            this.I.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.I.getLayoutParams();
            layoutParams2.bottomMargin = pl.M(72.0f) + this.H;
            this.I.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            hr7[] hr7VarArr = this.b;
            if (i4 >= hr7VarArr.length) {
                return;
            }
            hr7 hr7Var = hr7VarArr[i4];
            if (hr7Var.g != null && hr7Var.g.getPaddingBottom() != (K0 = K0(i4))) {
                gr7 gr7Var = hr7Var.g;
                gr7Var.setPadding(0, gr7Var.getPaddingTop(), 0, K0);
                ViewGroup viewGroup = hr7Var.p;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i4++;
        }
    }

    public final void V1(boolean z) {
        usa usaVar = this.M;
        if (usaVar != null) {
            usaVar.setContentDescription(ag6.M0(this.U ? 2131747985 : 2131747982, null));
            x89 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.t0 == null) {
                u89 u89Var = new u89(R.raw.media_shrink, pl.M(24.0f), pl.M(24.0f));
                u89Var.N(iconView);
                u89Var.F(true);
                u89Var.h = true;
                u89Var.G(0);
                this.t0 = u89Var;
                u89 u89Var2 = new u89(R.raw.media_enlarge, pl.M(24.0f), pl.M(24.0f));
                u89Var2.N(iconView);
                u89Var2.F(true);
                u89Var2.h = true;
                u89Var2.G(0);
                this.u0 = u89Var2;
            }
            u89 u89Var3 = this.U ? this.u0 : this.t0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                u89Var3.stop();
                u89Var3.J(u89Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(u89Var3);
            } else {
                this.t0.I(0);
                this.u0.I(0);
                iconView.setImageDrawable(u89Var3);
                u89Var3.start();
            }
        }
    }

    public final boolean W0(int i, e97 e97Var) {
        ir7 ir7Var = (ir7) this.W.get(w1(i, e97Var));
        return (ir7Var != null ? ir7Var.b : this.V.b) > 0.5f;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W1(int i, boolean z) {
        String str;
        boolean z2;
        Boolean bool;
        int F0;
        int F02;
        if (i != 0 && i != 1) {
            return;
        }
        hr7 hr7Var = this.b[i];
        jr7 jr7Var = hr7Var.k;
        HashSet hashSet = hr7Var.f;
        if (jr7Var == null) {
            return;
        }
        if (!this.N) {
            if (i == 0) {
                if (!hashSet.isEmpty() && hr7Var.g != null && (F02 = F0(0)) > 0) {
                    int i2 = 0;
                    for (int i3 = 0; i3 < F02; i3++) {
                        rfc G = hr7Var.g.g3.G(i3);
                        if (G != null) {
                            Object obj = G.H;
                            if ((obj instanceof e97) && hashSet.contains(A1(((e97) obj).k))) {
                                i2++;
                            }
                        }
                    }
                    if (i2 > 0) {
                        str = ag6.M0(2131747974, null);
                    }
                }
            } else if (hr7Var.E) {
                str = ag6.M0(2131747974, null);
            } else if (hr7Var.g != null && (F0 = F0(1)) > 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < F0; i5++) {
                    rfc G2 = hr7Var.g.g3.G(i5);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof e97) {
                            TLRPC.Message message = ((e97) obj2).k;
                            if (hr7Var.H != null) {
                                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                                feedPosition.date = message.date;
                                feedPosition.id = message.id;
                                if (!V0(feedPosition, hr7Var.H)) {
                                }
                                i4++;
                            } else {
                                if (!hashSet.contains(A1(message))) {
                                }
                                i4++;
                            }
                        }
                    }
                }
                if (i4 > 0) {
                    str = ag6.a0(null, null, 2131747973, Integer.valueOf(i4));
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = hr7Var.n;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    hr7Var.n.setText(str);
                }
                hr7Var.k.setContentDescription(str);
            }
            bool = hr7Var.o;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            hr7Var.o = Boolean.valueOf(z2);
            hr7Var.k.animate().cancel();
            jr7 jr7Var2 = hr7Var.k;
            if (z) {
                jr7Var2.setAlpha(z2 ? 1.0f : 0.0f);
                hr7Var.k.setScaleX(z2 ? 1.0f : 0.7f);
                hr7Var.k.setScaleY(z2 ? 1.0f : 0.7f);
                hr7Var.k.setTranslationY(z2 ? 0.0f : -pl.M(10.0f));
                hr7Var.k.setVisibility(z2 ? 0 : 8);
                return;
            }
            if (!z2) {
                jr7Var2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-pl.M(10.0f)).setDuration(320L).setInterpolator(j63.h).withEndAction(new ob7(hr7Var, (byte) 10)).start();
                return;
            }
            if (jr7Var2.getVisibility() != 0) {
                hr7Var.k.setAlpha(0.0f);
                hr7Var.k.setScaleX(0.7f);
                hr7Var.k.setScaleY(0.7f);
                hr7Var.k.setTranslationY(-pl.M(10.0f));
            }
            hr7Var.k.setVisibility(0);
            hr7Var.k.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(j63.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = hr7Var.o;
        if (bool == null) {
        }
        hr7Var.o = Boolean.valueOf(z2);
        hr7Var.k.animate().cancel();
        jr7 jr7Var22 = hr7Var.k;
        if (z) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e, pn6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (!X0(z)) {
            hr7[] hr7VarArr = this.b;
            int length = hr7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    gr7 gr7Var = hr7VarArr[i].g;
                    if (xq8.A(gr7Var) && gr7Var.u3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.O) {
                        is1 is1Var = this.x;
                        if (is1Var != null && this.simpleActionBar != null && !is1Var.r()) {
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

    public final boolean X0(boolean z) {
        gr7 gr7Var;
        hr7 hr7Var;
        if (ag6.a0 != z) {
            return false;
        }
        boolean z2 = this.O;
        hr7[] hr7VarArr = this.b;
        if (z2) {
            hr7Var = hr7VarArr[2];
        } else {
            is1 is1Var = this.x;
            if (is1Var == null) {
                gr7Var = null;
                return xq8.A(gr7Var) && gr7Var.o3;
            }
            hr7Var = hr7VarArr[is1Var.getCurrentPosition()];
        }
        gr7Var = hr7Var.g;
        if (xq8.A(gr7Var)) {
            return false;
        }
    }

    public final void X1(int i) {
        FrameLayout frameLayout;
        if ((i == 0 || i == 1) && (frameLayout = this.b[i].j) != null) {
            frameLayout.setTranslationY(L0(i) - pl.M(4.0f));
        }
    }

    public final /* synthetic */ void Y0(gr7 gr7Var) {
        this.n0 = null;
        if (this.b[1].g != gr7Var) {
            return;
        }
        gr7Var.g3.O(false);
        gr7Var.z0(0);
        gr7Var.setTranslationY(pl.M(12.0f));
        gr7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(j63.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void Y1(int i) {
        hr7 hr7Var;
        String str;
        hr7 hr7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        gr7 gr7Var = hr7Var2.g;
        int i2 = 0;
        while (gr7Var != null && i2 < gr7Var.getChildCount()) {
            View childAt = gr7Var.getChildAt(i2);
            if (childAt instanceof ic4) {
                ic4 ic4Var = (ic4) childAt;
                if (ic4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    e97 message = ic4Var.getMessage();
                    float y = childAt.getY() + gr7Var.getTranslationY();
                    hd4 hd4Var = (hd4) hr7Var2.d.get(A1(message.k));
                    long B0 = e97.B0(message.k);
                    Integer num = (Integer) hr7Var2.e.get(A1(message.k));
                    int intValue = num != null ? num.intValue() : message.f1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = gr7Var.getPaddingTop();
                    hr7Var = hr7Var2;
                    float height2 = gr7Var.getHeight() - Math.max(gr7Var.getPaddingBottom(), this.P);
                    if (hd4Var == null) {
                        hd4Var = E0;
                    }
                    e97 message2 = ic4Var.getMessage();
                    if (W0(i, message2)) {
                        ir7 ir7Var = (ir7) this.X.get(w1(i, message2));
                        str = (!ic4Var.U || ic4Var.C0 <= ic4Var.D0 || (ir7Var != null && ir7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    id4 a = nte.a(B0, intValue, j, y, height, paddingTop, height2, new hd4(hd4Var.a, hd4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    hr7Var2 = hr7Var;
                }
            }
            hr7Var = hr7Var2;
            i2++;
            hr7Var2 = hr7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x038d, code lost:
    
        if (r7.booleanValue() != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x04fc, code lost:
    
        if (r29 != 2) goto L225;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(int i, hr7 hr7Var, Context context, ArrayList arrayList) {
        boolean z;
        vc4 vc4Var;
        vc4 vc4Var2;
        vc4 vc4Var3;
        vc4 vc4Var4;
        int i2;
        HashSet hashSet;
        boolean z2;
        HashSet hashSet2;
        int i3;
        boolean z3;
        vc4 vc4Var5;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return;
        }
        nr7 g0 = g0(i);
        boolean z4 = g0 != null;
        HashMap hashMap = new HashMap();
        if (g0 != null) {
            ArrayList arrayList2 = g0.d;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                mr7 mr7Var = (mr7) obj;
                if (!mr7Var.j && (str = mr7Var.i) != null) {
                    hashMap.put(str, mr7Var);
                }
            }
        }
        qb4 qb4Var = new qb4();
        qb4Var.a = z4;
        qb4Var.c = cod.c[0];
        qb4Var.d = false;
        qb4Var.b = (byte) 4;
        boolean z5 = P0(hr7Var) && !T0(i);
        if (i == 1 && z5) {
            int N1 = N1();
            if (N1 == 0) {
                z = z4;
                vc4Var = null;
            } else {
                if (N1 == 1) {
                    vc4Var = new vc4("news_sources", "archive");
                    int max = Math.max(1, es7.b(this.currentAccount));
                    vc4Var.c = ag6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    rc4 rc4Var = new rc4(new lq7(this, (byte) 15), ag6.M0(2131747941, null), true);
                    ArrayList arrayList3 = vc4Var.l;
                    arrayList3.add(rc4Var);
                    arrayList3.add(new rc4(new lq7(this, (byte) 16), ag6.M0(2131747942, null), false));
                    z = z4;
                } else {
                    vc4Var = new vc4("news_sources", "folders");
                    vc4Var.c = ag6.M0(2131747944, null);
                    ArrayList d = es7.d(this.currentAccount);
                    boolean z6 = this.m0;
                    HashSet hashSet3 = this.j0;
                    if (!z6) {
                        this.m0 = true;
                        hashSet3.clear();
                        if (kh7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(es7.e(this.currentAccount).b));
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
                        qg7 qg7Var = (qg7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        vc4Var.i.add(new tc4(qg7Var.b, String.valueOf(qg7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(qg7Var.a))) {
                            vc4Var.j.add(String.valueOf(qg7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    vc4Var.k = new mq7(this, (byte) 6);
                }
                if (this.i0 != 0) {
                    vc4Var.m = new lq7(this, (byte) 17);
                }
            }
        } else {
            z = z4;
            vc4Var = null;
        }
        if (vc4Var != null) {
            arrayList.add(uc4.i(vc4Var));
        }
        if (!z5 || i == 2 || (kh7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) && !this.w0)) {
            vc4Var2 = null;
        } else {
            boolean z8 = this.w0 ? this.x0 : this.V.b > 0.5f;
            vc4Var2 = new vc4("news_pinch", "hint");
            vc4Var2.c = ag6.M0(z8 ? 2131747970 : 2131747969, null);
            vc4Var2.g = "pinch";
            vc4Var2.f = Boolean.valueOf(!z8);
            vc4Var2.e = new wq7(this, z8);
            vc4Var2.h = new lq7(this, (byte) 9);
            if (this.w0) {
                vc4Var2.m = new lq7(this, (byte) 10);
            }
        }
        if (vc4Var2 != null && this.y0 < 0) {
            this.y0 = this.U ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(es7.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!kh7.s1(this.currentAccount).a4.getBoolean("news_tr_answered", false) || this.q0) && (this.q0 || getUserConfig().p()))) {
            vc4Var4 = new vc4("news_translate", !this.p0 ? "ask" : "languages");
            if (this.p0) {
                vc4Var3 = vc4Var2;
                vc4Var4.c = ag6.M0(2131747935, null);
                h0(vc4Var4, this.currentAccount, this.r0);
                vc4Var4.k = new mq7(this, (byte) 3);
            } else {
                String l = ts7.l(this.currentAccount);
                String G0 = dbc.G0(l);
                if (G0 != null) {
                    l = G0;
                }
                vc4Var4.c = ag6.a0(null, null, 2131747937, l);
                vc4Var3 = vc4Var2;
                rc4 rc4Var2 = new rc4(new lq7(this, (byte) 11), ag6.M0(2131747934, null), true);
                ArrayList arrayList5 = vc4Var4.l;
                arrayList5.add(rc4Var2);
                arrayList5.add(new rc4(new lq7(this, (byte) 12), ag6.M0(2131747938, null), false));
            }
            if (this.q0) {
                vc4Var4.m = new lq7(this, (byte) 13);
            }
        } else {
            vc4Var3 = vc4Var2;
            vc4Var4 = null;
        }
        ArrayList arrayList6 = hr7Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof e97) {
                e97 e97Var = (e97) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-e97.B0(e97Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (vc4Var3 != null && i7 == this.y0) {
                    arrayList.add(uc4.i(vc4Var3));
                    vc4Var3 = null;
                }
                if (vc4Var4 != null && i7 == 3) {
                    arrayList.add(uc4.i(vc4Var4));
                    vc4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.n0;
                    TLRPC.Message message = e97Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(e97.B0(message)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(e97.B0(e97Var.k));
                            hashSet2 = hashSet5;
                            z3 = z5;
                            vc4Var5 = vc4Var4;
                            Boolean valueOf2 = Boolean.valueOf(es7.g(this.currentAccount, e97.B0(e97Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            z3 = z5;
                            vc4Var5 = vc4Var4;
                        }
                    } else if (hashSet6.contains(Long.valueOf(e97.B0(message)))) {
                        hashSet2 = hashSet5;
                        z3 = z5;
                        vc4Var5 = vc4Var4;
                    }
                    vc4Var4 = vc4Var5;
                }
                hashSet2 = hashSet5;
                z3 = z5;
                vc4Var5 = vc4Var4;
                ArrayList arrayList8 = (ArrayList) hr7Var.c.get(e97Var);
                int i9 = bc4.b;
                rfc L = rfc.L(bc4.class);
                L.H = e97Var;
                L.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                L.d = e97Var.f1();
                L.C = e97.B0(e97Var.k);
                arrayList.add(L);
                i7++;
                mr7 mr7Var2 = (!z || hashMap.isEmpty()) ? null : (mr7) hashMap.get(A1(e97Var.k));
                if (mr7Var2 != null) {
                    int i10 = nb4.b;
                    rfc L2 = rfc.L(nb4.class);
                    L2.H = mr7Var2;
                    L2.I = qb4Var;
                    L2.d = (int) (-(mr7Var2.a + 1000));
                    arrayList.add(L2);
                }
                vc4Var4 = vc4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList h = es7.h(arrayList9);
                    mq7 mq7Var = new mq7(this, (byte) 2);
                    int i11 = sb4.b;
                    rfc L3 = rfc.L(sb4.class);
                    L3.H = new tb4(h, this.d, mq7Var);
                    arrayList.add(L3);
                } else if (this.r) {
                    arrayList.add(rfc.e(-2, ag6.M0(2131745723, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (T0(i)) {
            if (hr7Var.q == null) {
                vn4 vn4Var = new vn4(context, this.resourceProvider);
                hr7Var.q = vn4Var;
                vn4Var.setViewType(39);
                z2 = false;
                hr7Var.q.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(rfc.r(hr7Var.q, z2));
        } else if ((i == 2 || (!hr7Var.x && hr7Var.B)) && (hr7Var.s || !hr7Var.t)) {
            arrayList.add(rfc.q(-10, 39));
        } else if (hr7Var.v) {
            ViewGroup viewGroup = hr7Var.p;
            if (viewGroup == null) {
                viewGroup = i == 2 ? y0(context) : x0(context, hr7Var.r);
                hr7Var.p = viewGroup;
            }
            arrayList.add(rfc.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !hr7Var.s && hr7Var.t) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((rfc) obj4).H instanceof e97) {
                    }
                }
                ViewGroup viewGroup2 = hr7Var.p;
                if (viewGroup2 == null) {
                    viewGroup2 = x0(context, hr7Var.r);
                    hr7Var.p = viewGroup2;
                }
                rfc rfcVar = new rfc(-1);
                rfcVar.c = viewGroup2;
                rfcVar.A = -2;
                arrayList.add(rfcVar);
            }
            if (!hr7Var.s && hr7Var.t) {
                if (!arrayList.isEmpty()) {
                    i2 = hr7Var.u ? 2 : 2;
                }
                if (hr7Var.p == null) {
                    hr7Var.p = i == i2 ? y0(context) : x0(context, hr7Var.r);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(rfc.r(hr7Var.p, true));
                } else {
                    ((rfc) a10.g(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = hr7Var.p;
                    rfc rfcVar2 = new rfc(-1);
                    rfcVar2.c = viewGroup3;
                    rfcVar2.A = -2;
                    arrayList.add(rfcVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((rfc) a10.g(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((rfc) obj5).H;
                if (obj6 instanceof e97) {
                    hashSet7.add(ts7.g(((e97) obj6).k));
                }
            }
            ts7 ts7Var = this.o0;
            HashSet hashSet8 = ts7Var.e;
            ArrayList arrayList10 = ts7Var.g;
            int i14 = ts7Var.a;
            String l2 = ts7.l(i14);
            ArrayList arrayList11 = ts7Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                TLRPC.Message message2 = (TLRPC.Message) arrayList11.get(size6);
                if (!hashSet7.contains(ts7.g(message2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(ts7.a(message2, l2));
                    int i15 = ts7Var.k;
                    String str2 = message2.message;
                    ts7Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                ts7Var.k = 0;
                ob7 ob7Var = ts7Var.j;
                if (ob7Var != null) {
                    pl.r(ob7Var);
                    ts7Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                ps7 ps7Var = (ps7) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = ps7Var.a;
                    hashSet = ps7Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = ps7Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(ts7.g((TLRPC.Message) ps7Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    ps7Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(ps7Var.d, true);
                }
            }
        }
    }

    public final void Z1() {
        is1 is1Var;
        if (this.E == null || (is1Var = this.x) == null) {
            return;
        }
        int currentPosition = is1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float T1 = pl.T1(G1(currentPosition), G1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = pl.M(48.0f);
        float J0 = (J0() - pl.M(9.0f)) - T1;
        float M0 = M0();
        this.E.setTranslationY(pl.T1(J0, M0, this.F));
        this.x.setTranslationY((M0 - J0) * this.F);
        float T12 = pl.T1(1.0f - (T1 / M), 1.0f, this.F);
        this.E.setAlpha(T12);
        this.E.setVisibility(T12 > 0.0f ? 0 : 4);
        this.E.setBlurredBackgroundVisibility(this.F);
        this.E.setTranslationZ(this.F > 0.0f ? pl.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.F;
        yq7 yq7Var = this.y;
        if (yq7Var != null) {
            yq7Var.setAlpha(f2);
        }
        tsa tsaVar = this.T;
        if (tsaVar != null) {
            tsaVar.setAlpha(f2);
            this.T.setVisibility(f2 > 0.0f ? 0 : 4);
            nsa nsaVar = this.simpleActionBar;
            if (nsaVar != null) {
                nsaVar.setMenuPillAlpha(f2);
            }
        }
        X1(0);
        X1(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d0, code lost:
    
        if (r2 >= r5.getPaddingTop()) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(int i, hr7 hr7Var, rfc rfcVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof rb4) {
            rb4 rb4Var = (rb4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = rb4Var.Q;
            ob4 ob4Var = rb4Var.S;
            float f4 = ob4Var.i;
            ob4 ob4Var2 = rb4Var.T;
            float T1 = pl.T1(f4, ob4Var2.i, f3);
            float T12 = pl.T1(ob4Var.j, ob4Var2.j, f3);
            RectF rectF = rb4Var.y;
            rectF.set(T1 - pl.M(8.0f), T12 - pl.M(16.0f), T1 + rb4Var.b0 + pl.M(8.0f), T12 + pl.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && rb4Var.K.b != 4) {
                rb4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!rb4Var.a() || rb4Var.K.b != 3 || !rb4Var.h0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = ob4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        rb4.l(f3, rectF, ob4Var.e[i3], rectFArr[i3]);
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
                L1(rb4Var);
                return;
            }
            if (i2 == 1) {
                ai5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            mr7 ad = rb4Var.getAd();
            if (ad != null) {
                t1(ad);
                return;
            }
            return;
        }
        Object obj = rfcVar.H;
        int i4 = -1;
        if (!(obj instanceof e97)) {
            int i5 = rfcVar.d;
            if (i5 == -1) {
                n1(i, hr7Var.y);
                return;
            } else {
                if (i5 == -2) {
                    m1();
                    return;
                }
                return;
            }
        }
        e97 e97Var = (e97) obj;
        ic4 ic4Var = view instanceof ic4 ? (ic4) view : null;
        if (ic4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            yb4 yb4Var = ic4Var.K;
            if (ic4Var.d0 >= 1.0f && yb4Var.getVisibility() == 0 && floatValue4 >= yb4Var.getTop() && floatValue4 <= yb4Var.getBottom()) {
                float scrollX = (floatValue3 + yb4Var.getScrollX()) - ic4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = ic4Var.G0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + ic4Var.H0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(ic4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = gd4.f((e97) arrayList.get(i4));
            e97 message = ic4Var.getMessage();
            jd4 D0 = f5 != null ? D0(i, message, "open_media", f5) : null;
            e97 e97Var2 = (e97) arrayList.get(0);
            PhotoViewer.r0().T1(null, this, null);
            if (!PhotoViewer.r0().n1(arrayList, i4, e97.B0(e97Var2.k), 0L, 0L, new xq7(this, i, message)) || D0 == null) {
                return;
            }
            p0(D0, true, null);
            return;
        }
        if (ic4Var != null && ic4Var.d0 > 0.5f && ic4Var.U && ic4Var.C0 > ic4Var.D0 && ic4Var.e0 < 1.0f) {
            if (ic4Var.getParent() instanceof View) {
                View view2 = (View) ic4Var.getParent();
                float showMoreBottom = ic4Var.getShowMoreBottom() + ic4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String w1 = w1(i, e97Var);
            HashMap hashMap = this.X;
            ir7 ir7Var = (ir7) hashMap.get(w1);
            if (ir7Var == null || ir7Var.b < 1.0f) {
                B1(D0(i, e97Var, "expand", null));
            }
            if (ir7Var == null) {
                ir7Var = new ir7(this, 0.0f, 0.0f);
                hashMap.put(w1, ir7Var);
            }
            ir7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long B0 = e97.B0(e97Var.k);
        bundle.putLong(B0 < 0 ? "chat_id" : "user_id", Math.abs(B0));
        bundle.putInt("message_id", e97Var.f1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            t0(i, e97Var);
            bw1 bw1Var = new bw1(bundle);
            bw1Var.Ab = e97Var;
            this.b0.b();
            y1(bw1Var, i, e97Var);
            presentFragment(bw1Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0319  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean b1(final int i, rfc rfcVar, View view) {
        final e97 e97Var;
        ny5 ny5Var;
        final int i2;
        boolean z;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final lr7 lr7Var = this;
        final byte b = 1;
        final byte b2 = 0;
        if (view instanceof rb4) {
            lr7Var.L1((rb4) view);
        } else {
            Object obj = rfcVar.H;
            if (!(obj instanceof e97) || !(view instanceof ic4)) {
                return Boolean.FALSE;
            }
            ic4 ic4Var = (ic4) view;
            final e97 e97Var2 = (e97) obj;
            ArrayList arrayList = (ArrayList) rfcVar.I;
            ir7 ir7Var = (ir7) lr7Var.W.get(w1(i, e97Var2));
            if (ir7Var == null) {
                ir7Var = lr7Var.V;
            }
            if (!ir7Var.b() && lr7Var.fragmentView != null) {
                boolean z2 = i != 1;
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(e97Var2));
                }
                final ArrayList arrayList2 = arrayList;
                if (lr7Var.W0(i, e97Var2)) {
                    final ny5 K = ny5.K(lr7Var, ic4Var);
                    if (z2) {
                        final byte b3 = 0;
                        Runnable runnable = new Runnable(lr7Var) { // from class: pq7
                            public final /* synthetic */ lr7 b;

                            {
                                this.b = lr7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                e97 e97Var3 = e97Var2;
                                int i4 = i;
                                ny5 ny5Var2 = K;
                                lr7 lr7Var2 = this.b;
                                lr7Var2.getClass();
                                switch (b4) {
                                    case 0:
                                        ny5Var2.v();
                                        lr7Var2.H1(i4, e97Var3, true);
                                        break;
                                    default:
                                        ny5Var2.A = true;
                                        ny5Var2.v();
                                        lr7Var2.H1(i4, e97Var3, false);
                                        break;
                                }
                            }
                        };
                        final byte b4 = 1;
                        lr7Var = this;
                        Runnable runnable2 = new Runnable(lr7Var) { // from class: pq7
                            public final /* synthetic */ lr7 b;

                            {
                                this.b = lr7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                e97 e97Var3 = e97Var2;
                                int i4 = i;
                                ny5 ny5Var2 = K;
                                lr7 lr7Var2 = this.b;
                                lr7Var2.getClass();
                                switch (b42) {
                                    case 0:
                                        ny5Var2.v();
                                        lr7Var2.H1(i4, e97Var3, true);
                                        break;
                                    default:
                                        ny5Var2.A = true;
                                        ny5Var2.v();
                                        lr7Var2.H1(i4, e97Var3, false);
                                        break;
                                }
                            }
                        };
                        ny5Var = K;
                        i2 = i;
                        e97Var = e97Var2;
                        ny5Var.q(lr7Var.E0(22, runnable, runnable2));
                        ny5Var.k();
                    } else {
                        e97Var = e97Var2;
                        ny5Var = K;
                        i2 = i;
                    }
                    final String C0 = lr7Var.C0(i2, e97Var);
                    if (C0 != null) {
                        boolean[] zArr = new boolean[1];
                        ny5Var.b(R.drawable.msg_block2, ag6.a0(null, null, zArr[0] ? 2131751314 : 2131751313, dbc.F0(C0, zArr, null)), new Runnable(lr7Var) { // from class: qq7
                            public final /* synthetic */ lr7 b;

                            {
                                this.b = lr7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b2;
                                String str2 = C0;
                                lr7 lr7Var2 = this.b;
                                switch (b5) {
                                    case 0:
                                        lr7Var2.B0(str2);
                                        break;
                                    default:
                                        lr7Var2.B0(str2);
                                        break;
                                }
                            }
                        }, false);
                        ny5Var.H();
                    }
                    final byte b5 = 0;
                    ny5Var.b(R.drawable.msg_share, ag6.M0(2131745131, null), new Runnable(lr7Var) { // from class: rq7
                        public final /* synthetic */ lr7 b;

                        {
                            this.b = lr7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b5) {
                                case 0:
                                    this.b.I0(i2, e97Var, arrayList2);
                                    break;
                                default:
                                    this.b.I0(i2, e97Var, arrayList2);
                                    break;
                            }
                        }
                    }, false);
                    int[] iArr = new int[2];
                    lr7Var.fragmentView.getLocationInWindow(iArr);
                    int J0 = lr7Var.J0() + iArr[1];
                    int M = pl.M(72.0f) + ((lr7Var.fragmentView.getRootView().getHeight() - iArr[1]) - lr7Var.fragmentView.getHeight()) + lr7Var.H;
                    float M2 = (r2 - pl.M(16.0f)) / ic4Var.getWidth();
                    float M3 = pl.M(22.0f) / M2;
                    ny5Var.Z(new er7(M3, M2, lr7Var.getThemedColor(lvb.d6)));
                    ny5Var.B = pl.M(22.0f);
                    z = true;
                    ny5Var.x = true;
                    ny5Var.y = true;
                    ny5Var.C = 0.5f;
                    ny5Var.l = (int) M3;
                    ny5Var.k = 0;
                    ny5Var.u = true;
                    ny5Var.v = true;
                    ny5Var.R = true;
                    ny5Var.a0 = M2;
                    ny5Var.b0 = true;
                    ny5Var.Z = true;
                    ny5Var.V = J0;
                    ny5Var.W = M;
                    ny5Var.n0 = true;
                    ny5Var.f0 = true;
                    ny5Var.c0();
                } else if (lr7Var.getParentActivity() != null) {
                    Point point = pl.q;
                    if (point.x <= point.y) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", -e97.B0(e97Var2.k));
                        bundle2.putInt("message_id", e97Var2.f1());
                        if (lr7Var.getMessagesController().C(bundle2, lr7Var, null, null)) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, lr7Var.resourceProvider, lr7Var.getParentActivity());
                            if (z2) {
                                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(lr7Var.E0(12, new Runnable(lr7Var) { // from class: vq7
                                    public final /* synthetic */ lr7 b;

                                    {
                                        this.b = lr7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b2;
                                        e97 e97Var3 = e97Var2;
                                        int i4 = i;
                                        lr7 lr7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                lr7Var2.finishPreviewFragment();
                                                lr7Var2.H1(i4, e97Var3, true);
                                                break;
                                            default:
                                                lr7Var2.finishPreviewFragment();
                                                lr7Var2.H1(i4, e97Var3, false);
                                                break;
                                        }
                                    }
                                }, new Runnable(lr7Var) { // from class: vq7
                                    public final /* synthetic */ lr7 b;

                                    {
                                        this.b = lr7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b;
                                        e97 e97Var3 = e97Var2;
                                        int i4 = i;
                                        lr7 lr7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                lr7Var2.finishPreviewFragment();
                                                lr7Var2.H1(i4, e97Var3, true);
                                                break;
                                            default:
                                                lr7Var2.finishPreviewFragment();
                                                lr7Var2.H1(i4, e97Var3, false);
                                                break;
                                        }
                                    }
                                }), j0f.o(-1, 64));
                                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new k8(lr7Var.getParentActivity(), lr7Var.resourceProvider), j0f.o(-1, 8));
                            }
                            final String C02 = lr7Var.C0(i, e97Var2);
                            if (C02 != null) {
                                boolean z3 = !z2;
                                boolean[] zArr2 = new boolean[1];
                                String a0 = ag6.a0(null, null, zArr2[0] ? 2131751314 : 2131751313, dbc.F0(C02, zArr2, null));
                                Runnable runnable3 = new Runnable(lr7Var) { // from class: qq7
                                    public final /* synthetic */ lr7 b;

                                    {
                                        this.b = lr7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b;
                                        String str2 = C02;
                                        lr7 lr7Var2 = this.b;
                                        switch (b52) {
                                            case 0:
                                                lr7Var2.B0(str2);
                                                break;
                                            default:
                                                lr7Var2.B0(str2);
                                                break;
                                        }
                                    }
                                };
                                i3 = 2131745131;
                                bundle = bundle2;
                                str = null;
                                b8 z1 = z1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z3, false, R.drawable.msg_block2, a0, runnable3);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                z1.setMultiline(false);
                            } else {
                                bundle = bundle2;
                                str = null;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                i3 = 2131745131;
                            }
                            final byte b6 = 1;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            z1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z2 && C02 == null, true, R.drawable.msg_share, ag6.M0(i3, str), new Runnable(this) { // from class: rq7
                                public final /* synthetic */ lr7 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (b6) {
                                        case 0:
                                            this.b.I0(i, e97Var2, arrayList2);
                                            break;
                                        default:
                                            this.b.I0(i, e97Var2, arrayList2);
                                            break;
                                    }
                                }
                            });
                            N0();
                            View view2 = this.fragmentView;
                            if (view2 != null && view2.getWidth() != 0) {
                                if (this.C0 == null) {
                                    tb tbVar = new tb((byte) 22, getParentActivity(), this);
                                    this.C0 = tbVar;
                                    tbVar.setForeground(new ColorDrawable(mo2.o(getThemedColor(lvb.d6), 100)));
                                    this.C0.setImportantForAccessibility(2);
                                    this.C0.setOnClickListener(new jq7(this, (byte) 1));
                                    ((FrameLayout) this.fragmentView).addView(this.C0, j0f.c(-1.0f, -1));
                                }
                                int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                                int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                createBitmap.eraseColor(getThemedColor(lvb.d6));
                                Canvas canvas = new Canvas(createBitmap);
                                canvas.scale(0.11111111f, 0.11111111f);
                                this.C0.setVisibility(8);
                                this.fragmentView.draw(canvas);
                                Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / rt7.J2));
                                this.C0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                                this.C0.setAlpha(0.0f);
                                this.C0.setVisibility(0);
                                this.C0.bringToFront();
                                J1(false);
                            }
                            t0(i, e97Var2);
                            bw1 bw1Var = new bw1(bundle);
                            if (presentFragmentAsPreviewWithMenu(bw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                                bw1Var.ia = true;
                                z = true;
                            } else {
                                S0();
                                z = true;
                            }
                        }
                    }
                }
                if (view.getParent() instanceof gr7) {
                    gr7 gr7Var = (gr7) view.getParent();
                    gr7Var.C3 = z;
                    gr7Var.D3 = false;
                    gr7Var.G0();
                    if (gr7Var.getParent() != null) {
                        gr7Var.getParent().requestDisallowInterceptTouchEvent(z);
                    }
                }
                return Boolean.TRUE;
            }
        }
        z = true;
        if (view.getParent() instanceof gr7) {
        }
        return Boolean.TRUE;
    }

    public final void c1() {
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
            U1(true);
            TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
            tL_feed_setInterestCategories.category_ids.addAll(hashSet);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new cq7(this, tL_feed_setInterestCategories, b)), this.classGuid);
            return;
        }
        if (this.i0 == 0) {
            if (this.n0 == null) {
                this.n0 = O1();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = es7.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((qg7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.j0);
            hashSet3.retainAll(hashSet2);
            es7.l(this.currentAccount, hashSet2, hashSet3);
            this.i0 = (byte) 2;
            T1(this.b[1]);
            U1(true);
            es7.j(this.currentAccount, new mq7(this, b));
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 11));
        tsa D = this.simpleActionBar.D();
        this.T = D;
        byte b2 = 1;
        this.M = D.a(1, this.U ? R.drawable.news_compact : R.drawable.news_expanded);
        V1(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(ag6.M0(2131747966, null));
        k66 k66Var = new k66((byte) 5, context, this);
        iq7 iq7Var = new iq7(this);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(k66Var, iq7Var);
        int i = lvb.d6;
        jwb.h(i, getResourceProvider(), k66Var);
        this.fragmentView = k66Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        is1 is1Var = new is1((byte) 4, context, this);
        this.x = is1Var;
        is1Var.setAllowDisallowInterceptTouch(false);
        byte b3 = 3;
        this.x.setAdapter(new zn0(b3, context, this));
        k66Var.addView(this.x, j0f.e(-1, -1, rt7.D1));
        hr7[] hr7VarArr = this.b;
        hr7VarArr[2].g = z0(context, 2);
        hr7VarArr[2].g.setAlpha(0.0f);
        hr7VarArr[2].g.setVisibility(8);
        k66Var.addView(hr7VarArr[2].g, j0f.c(-1.0f, -1));
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        is1 is1Var2 = this.x;
        nsa nsaVar = this.simpleActionBar;
        hvb hvbVar = this.resourceProvider;
        baseSimpleGlass.m = k66Var;
        baseSimpleGlass.n = is1Var2;
        baseSimpleGlass.a.c(is1Var2);
        baseSimpleGlass.l(k66Var, nsaVar, hvbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Q0(false));
        getBaseSimpleGlass().o = new ch0(this, k66Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        ar7 ar7Var = new ar7(this, context);
        this.L = ar7Var;
        ar7Var.setImportantForAccessibility(2);
        k66Var.addView(this.L, k66Var.indexOfChild(this.simpleActionBar), j0f.e(-1, 0, 48));
        el3 el3Var = new el3(context, this.resourceProvider, b2);
        el3Var.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        el3Var.setPivotX(0.0f);
        el3Var.setPivotY(0.0f);
        String M0 = ag6.M0(2131745508, null);
        m7 m7Var = el3Var.r;
        m7Var.setHint(M0);
        m7Var.setContentDescription(ag6.M0(2131745508, null));
        hm0 c = getBaseSimpleGlass().c.c(el3Var, null, false);
        c.q(Q0(false));
        el3Var.setupBlurredBackground(c);
        el3Var.setBlurredBackgroundVisibility(0.0f);
        m7Var.setOnFocusChangeListener(new st0(this, (byte) 15));
        el3Var.setCloseButtonOnClickListener(new lq7(this, b));
        el3Var.setCloseButtonHideDuration(80L);
        m7Var.addTextChangedListener(new am6(this, b3));
        this.E = el3Var;
        k66Var.addView(el3Var, k66Var.indexOfChild(this.L), j0f.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        yq7 yq7Var = new yq7(context, this.resourceProvider);
        hm0 c2 = getBaseSimpleGlass().c.c(yq7Var, null, false);
        c2.q(Q0(true));
        c2.s(pl.M(18.0f));
        c2.r(pl.M(6.666f));
        yq7Var.setBlurredBackground(c2);
        yq7Var.setPadding(0, pl.M(7.0f), 0, pl.M(7.0f));
        yq7Var.setDelegate(new ap3(this));
        yq7Var.a(0, 0, ag6.M0(2131747981, null));
        yq7Var.a(1, 1, ag6.M0(2131754355, null));
        yq7Var.G.setItemAnimator(null);
        yq7Var.J.f();
        yq7Var.j(1.0f, 0);
        this.y = yq7Var;
        this.simpleActionBar.addView(yq7Var, j0f.e(-2, -2, 1));
        jm0 jm0Var = this.D0;
        if (jm0Var == null) {
            h35 h35Var = new h35();
            this.a = h35Var;
            h35Var.a(getThemedColor(i));
            jm0 jm0Var2 = new jm0(h35Var, h35Var, h35Var);
            this.D0 = jm0Var2;
            jm0Var = jm0Var2;
        }
        yx8 yx8Var = new yx8(context);
        this.I = yx8Var;
        hm0 c3 = jm0Var.c(yx8Var, new am0(i, this.resourceProvider), false);
        c3.r(pl.M(8.0f));
        c3.s(pl.M(22.0f));
        this.I.setBackground(c3);
        x6f.b(this.I, 0.02f, 1.2f);
        b61 b61Var = new b61(this.resourceProvider, context, true);
        this.J = b61Var;
        b61Var.setUseWrapContent(true);
        this.J.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(ag6.M0(2131747967, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, j0f.e(-2, -1, 17));
        this.I.setOnClickListener(new jq7(this, b));
        k66Var.addView(this.I, j0f.e(-2, 60, 81));
        this.K = null;
        U1(false);
        m1();
        setBulletinDelegate(new ty(this, (byte) 13));
        int currentPosition = this.x.getCurrentPosition();
        int i2 = this.f0;
        if (currentPosition != i2) {
            this.g0 = true;
            this.x.setPosition(i2);
            this.g0 = false;
        }
        return k66Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d6, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d1(TLObject tLObject, hr7 hr7Var, int i, String str, boolean z) {
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z2;
        gr7 gr7Var;
        zq7 zq7Var;
        gr7 gr7Var2;
        gr7 gr7Var3;
        ArrayList<TL_feed.FeedItem> arrayList;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            es7.a(this.currentAccount, es7.n((TL_feed.FeedMessages) tLObject));
        }
        hr7Var.s = false;
        ArrayList arrayList2 = hr7Var.a;
        if (hr7Var.w) {
            hr7Var.w = false;
            n1(i, true);
            return;
        }
        if (i == 2 && !str.equals(this.R)) {
            if (TextUtils.isEmpty(this.R) || this.S != null) {
                T1(hr7Var);
                return;
            } else {
                n1(i, true);
                return;
            }
        }
        boolean z3 = z || !hr7Var.t;
        hr7Var.t = true;
        hr7Var.x = false;
        if (z && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof TL_feed.TL_feedMessages))) {
            arrayList2.clear();
            hr7Var.b.clear();
            hr7Var.c.clear();
            hr7Var.d.clear();
            hr7Var.e.clear();
            hr7Var.p = null;
            hr7Var.r = Utilities.b.nextInt(3);
            hr7Var.G = null;
            hr7Var.u = false;
            hr7Var.J.clear();
            nr7 g0 = g0(i);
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
                    o0(hr7Var, Collections.singletonList(tL_feedItemMessage.message), new hd4(valueOf, i6, "preview"));
                    if (i0(hr7Var, tL_feedItemMessage.message, -1)) {
                        i3++;
                    }
                } else if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                    ArrayList<TLRPC.Message> arrayList4 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                    if (arrayList4 != null) {
                        i6++;
                        o0(hr7Var, arrayList4, new hd4(valueOf, i6, "preview"));
                    }
                    TLRPC.Message u1 = u1(arrayList4);
                    if (i0(hr7Var, u1, -1)) {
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
                            if (message2 != u1) {
                                i0(hr7Var, message2, -1);
                            }
                            arrayList3 = arrayList5;
                            arrayList4 = arrayList6;
                        }
                    }
                } else {
                    arrayList = arrayList3;
                    if ((feedItem2 instanceof TL_feed.TL_feedItemInterestCategories) && i == 0 && !this.s && !O0(hr7Var)) {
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
            if (feedPosition != null && V0(feedPosition, hr7Var.H)) {
                hr7Var.H = tL_feedMessages.read_max_position;
            }
            i2 = tL_feedMessages.messages.size();
            ArrayList<TLRPC.Message> arrayList7 = tL_feedMessages.messages;
            int size3 = arrayList7.size();
            int i8 = 0;
            i3 = 0;
            while (i8 < size3) {
                TLRPC.Message message3 = arrayList7.get(i8);
                i8++;
                if (i0(hr7Var, message3, -1)) {
                    i3++;
                }
            }
            TL_feed.FeedPosition feedPosition2 = tL_feedMessages.min_position;
            if (feedPosition2 != null) {
                hr7Var.G = feedPosition2;
            } else if (!tL_feedMessages.messages.isEmpty()) {
                TLRPC.Message message4 = (TLRPC.Message) a10.g(1, tL_feedMessages.messages);
                TL_feed.FeedPosition feedPosition3 = new TL_feed.FeedPosition();
                hr7Var.G = feedPosition3;
                feedPosition3.date = message4.date;
                feedPosition3.peer = message4.peer_id;
                feedPosition3.id = message4.id;
            }
        } else {
            if (!(tLObject instanceof TL_feed.TL_feedMessagesNotModified)) {
                hr7Var.v = true;
            }
            i2 = 0;
            i3 = 0;
        }
        if (!hr7Var.v) {
            if (i != 2) {
                if (i == 0) {
                }
                hr7Var.u = r1;
                if (i != 0 || i == 1) {
                    D1(i);
                }
            }
            boolean z4 = true;
            hr7Var.u = z4;
            if (i != 0) {
            }
            D1(i);
        }
        boolean z5 = z3 & ((hr7Var.v || hr7Var.g == null) ? false : true);
        if (z5) {
            i4 = 0;
            hr7Var.g.g3.O(false);
        } else {
            i4 = 0;
            T1(hr7Var);
        }
        if (z && !hr7Var.v && (gr7Var3 = hr7Var.g) != null) {
            gr7Var3.z0(i4);
        }
        if (z5 && (gr7Var2 = hr7Var.g) != null) {
            gr7Var2.getViewTreeObserver().addOnPreDrawListener(new gb(gr7Var2, (byte) 7));
            gr7Var2.invalidate();
        }
        if (!z || (zq7Var = hr7Var.i) == null) {
            b = 0;
        } else {
            b = 0;
            zq7Var.setRefreshing(false);
        }
        if (i == 1 && (gr7Var = hr7Var.g) != null) {
            gr7Var.post(new sq7(this, hr7Var, b));
        }
        if (i == 0) {
            if (z && !this.f && !O0(hr7Var)) {
                HashSet hashSet = this.d;
                hashSet.clear();
                hashSet.addAll(this.e);
            }
            z2 = true;
            U1(true);
        } else {
            z2 = true;
        }
        if (i == 0 || i == z2) {
            W1(i, z2);
        }
        if (z) {
            r0(i);
        }
        gr7 gr7Var4 = hr7Var.g;
        if (gr7Var4 != null) {
            gr7Var4.post(new kq7(this, i, (byte) 3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0138  */
    @Override // nt7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        gr7 gr7Var;
        gr7 gr7Var2;
        TL_feed.FeedPosition feedPosition;
        if (i == rt7.Q) {
            n1(1, true);
            return;
        }
        int i7 = rt7.R;
        hr7[] hr7VarArr = this.b;
        if (i == i7) {
            T1(hr7VarArr[0]);
            T1(hr7VarArr[1]);
            n0();
            boolean z = es7.e(this.currentAccount).c;
            if (this.h0 || this.d0 || z == this.f0) {
                return;
            }
            this.f0 = z ? 1 : 0;
            is1 is1Var = this.x;
            if (is1Var == null || is1Var.getCurrentPosition() == z) {
                return;
            }
            this.g0 = true;
            this.x.setPosition(z ? 1 : 0);
            this.g0 = false;
            return;
        }
        if (i == rt7.S) {
            TL_update.TL_updateReadFeed tL_updateReadFeed = (TL_update.TL_updateReadFeed) objArr[0];
            if (tL_updateReadFeed.filter_id != 0 || (feedPosition = tL_updateReadFeed.max_position) == null) {
                return;
            }
            hr7 hr7Var = hr7VarArr[1];
            if (V0(feedPosition, hr7Var.H)) {
                hr7Var.H = tL_updateReadFeed.max_position;
                ak7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new wh7((Object) messagesStorage, (Object) hr7Var.G, (Object) hr7Var.H, (byte) 4));
                W1(1, true);
                return;
            }
            return;
        }
        if (i == rt7.r) {
            if (kh7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b = es7.b(this.currentAccount);
            if (b != this.v0) {
                this.v0 = b;
                T1(hr7VarArr[1]);
            }
            l1();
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
        if (!ne2.V(M0) || ne2.r0(M0)) {
            return;
        }
        hr7 hr7Var2 = hr7VarArr[1];
        boolean z2 = hr7Var2.t;
        ArrayList arrayList = hr7Var2.a;
        if (!z2) {
            return;
        }
        if (hr7Var2.s && hr7Var2.x) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (gr7Var2 = hr7Var2.g) == null || gr7Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = hr7Var2.g.f3.K0();
            View m = i3 >= 0 ? hr7Var2.g.f3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - hr7Var2.g.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((e97) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && i0(hr7Var2, message, 0)) {
                        i5++;
                        if (!isEmpty && hr7Var2.H == null) {
                            hr7Var2.f.add(A1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (gr7Var = hr7Var2.g) == null) {
                        T1(hr7Var2);
                    } else {
                        gr7Var.g3.O(false);
                        if (i3 >= 0) {
                            hr7Var2.g.f3.g1(i3 + size3, i4);
                        }
                        Z1();
                        W1(1, true);
                    }
                    S1(hr7Var2);
                    D1(1);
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

    public final /* synthetic */ void e1(TLObject tLObject, hr7 hr7Var, int i) {
        int i2;
        int i3;
        boolean z;
        ArrayList arrayList;
        gr7 gr7Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            es7.a(this.currentAccount, es7.n((TL_feed.FeedMessages) tLObject));
        }
        hr7Var.C = false;
        HashSet hashSet = hr7Var.f;
        ArrayList arrayList2 = hr7Var.a;
        if (hr7Var.s && hr7Var.x) {
            return;
        }
        boolean P0 = P0(hr7Var);
        if (P0 && (gr7Var = hr7Var.g) != null) {
            if (gr7Var.getChildCount() > 0) {
                i2 = hr7Var.g.f3.K0();
                View m = i2 >= 0 ? hr7Var.g.f3.m(i2) : null;
                if (m != null) {
                    i3 = m.getTop() - hr7Var.g.getPaddingTop();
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
                if (feedPosition != null && V0(feedPosition, hr7Var.H)) {
                    hr7Var.H = tL_feedMessages.read_max_position;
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
                        if (hr7Var.b.contains(e97.B0(message2) + ":" + message2.id)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (P0 && !z && tL_feedMessages.messages.size() >= 30) {
                    hr7Var.E = true;
                    W1(1, true);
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
                    if (i0(hr7Var, message4, i5)) {
                        if (arrayList2.size() > size3) {
                            i5++;
                        }
                        arrayList4.add(A1(message4));
                    }
                }
                if (i5 <= 0) {
                    W1(1, true);
                    return;
                }
                if (P0 && hr7Var.H == null) {
                    hashSet.addAll(arrayList4);
                }
                S1(hr7Var);
                D1(1);
                gr7 gr7Var2 = hr7Var.g;
                if (gr7Var2 != null) {
                    gr7Var2.g3.O(false);
                    if (P0 && i2 >= 0) {
                        hr7Var.g.f3.g1(i2 + i5, i3);
                    }
                    hr7Var.g.post(new lq7(this, (byte) 4));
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
                    o0(hr7Var, Collections.singletonList(message5), new hd4(valueOf, i8, "preview"));
                    int size5 = arrayList.size();
                    if (i0(hr7Var, message5, i7)) {
                        if (arrayList.size() > size5) {
                            i7++;
                        }
                        arrayList6.add(A1(message5));
                    }
                } else {
                    arrayList = arrayList2;
                    if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                        ArrayList<TLRPC.Message> arrayList9 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                        if (arrayList9 != null) {
                            i8++;
                            o0(hr7Var, arrayList9, new hd4(valueOf, i8, "preview"));
                        }
                        TLRPC.Message u1 = u1(arrayList9);
                        int size6 = arrayList.size();
                        if (i0(hr7Var, u1, i7)) {
                            if (arrayList.size() > size6) {
                                i7++;
                            }
                            if (u1 != null) {
                                arrayList6.add(A1(u1));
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
                                if (message7 != u1) {
                                    i0(hr7Var, message7, i7);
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
                S1(hr7Var);
                D1(0);
                gr7 gr7Var3 = hr7Var.g;
                if (gr7Var3 != null) {
                    gr7Var3.g3.O(false);
                    if (P0 && i2 >= 0) {
                        hr7Var.g.f3.g1(i2 + i7, i3);
                    }
                    hr7Var.g.post(new lq7(this, (byte) 3));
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

    public final /* synthetic */ jc4 f1(Context context, boolean z) {
        return new jc4(this.resourceProvider, context, !z);
    }

    public final nr7 g0(int i) {
        if (i < 0) {
            return null;
        }
        nr7[] nr7VarArr = this.s0;
        if (i >= nr7VarArr.length) {
            return null;
        }
        if (nr7VarArr[i] == null) {
            nr7VarArr[i] = new nr7(this.currentAccount, i == 0);
        }
        return nr7VarArr[i];
    }

    public final void g1() {
        ai5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void h1(ny5 ny5Var, mr7 mr7Var) {
        ny5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = mr7Var.b;
            c41 b0 = c41.b0(this);
            hvb hvbVar = this.resourceProvider;
            lq7 lq7Var = new lq7(this, (byte) 8);
            uq7 uq7Var = new uq7(this, mr7Var, (byte) 3);
            int i2 = di9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new j55(parentActivity, hvbVar, 0L, bArr, uq7Var, b0, lq7Var, i));
        }
    }

    public final boolean i0(hr7 hr7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = e97.B0(message) + ":" + message.id;
            HashSet hashSet = hr7Var.b;
            ArrayList arrayList = hr7Var.a;
            if (hashSet.add(str)) {
                e97 e97Var = new e97(this.currentAccount, message, false, false);
                if (hr7Var == this.b[2]) {
                    e97Var.L5(this.R, true);
                }
                HashMap hashMap = hr7Var.e;
                String A1 = A1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(A1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(A1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = e97.B0(e97Var.k);
                    long j = e97Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = hr7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof e97) {
                            e97 e97Var2 = (e97) obj;
                            TLRPC.Message message2 = e97Var2.k;
                            if (message2.grouped_id == j && e97.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(e97Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = tg4.u(e97Var2);
                                }
                                arrayList2.add(e97Var);
                                Collections.sort(arrayList2, new nd6((byte) 29));
                                if (!TextUtils.isEmpty(e97Var2.k.message) || TextUtils.isEmpty(e97Var.k.message)) {
                                    e97Var = e97Var2;
                                } else {
                                    identityHashMap.remove(e97Var2);
                                    arrayList.set(i2, e97Var);
                                }
                                identityHashMap.put(e97Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(e97Var);
                    return true;
                }
                arrayList.add(i, e97Var);
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ void i1() {
        if (this.q0) {
            return;
        }
        this.p0 = true;
        HashSet hashSet = this.r0;
        hashSet.clear();
        HashSet f = es7.f(this.currentAccount);
        if (f == null) {
            f = es7.c(this.currentAccount);
        }
        hashSet.addAll(f);
        hashSet.remove(ts7.l(this.currentAccount));
        T1(this.b[0]);
        U1(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // pn6
    public final k35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j1(String str) {
        if (str.equals(ts7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.r0;
        if (equals) {
            z2f.b(this, xc4.P, ts7.l(this.currentAccount), new HashSet(hashSet), null, new mq7(this, (byte) 7));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        T1(this.b[0]);
        U1(true);
    }

    public final void k0(boolean z) {
        if (this.i0 != 0) {
            return;
        }
        if (this.n0 == null) {
            this.n0 = O1();
        }
        int i = this.currentAccount;
        byte b = 1;
        if (!kh7.s1(i).a4.getBoolean("news_src_archive_answered", false)) {
            kh7.s1(i).a4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        es7 e = es7.e(i);
        e.a = z;
        e.o(i);
        if (N1() != 2) {
            this.i0 = (byte) 1;
        }
        this.m0 = false;
        T1(this.b[1]);
        es7.j(this.currentAccount, new mq7(this, b));
    }

    public final /* synthetic */ void k1() {
        this.glassEngine.g();
    }

    public final void l0(boolean z) {
        if (this.q0) {
            return;
        }
        if (z) {
            es7.m(this.currentAccount, this.r0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!kh7.s1(i).a4.getBoolean("news_tr_answered", false)) {
            kh7.s1(i).a4.edit().putBoolean("news_tr_answered", true).apply();
        }
        es7 e = es7.e(i);
        e.d = z;
        e.o(i);
        this.q0 = true;
        T1(this.b[0]);
        U1(true);
        if (z) {
            es7.i(this.currentAccount, new mq7(this, b));
        } else {
            pl.f3(new lq7(this, (byte) 5), 420L);
        }
        n0();
    }

    public final void l1() {
        if (this.h || kh7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        kh7 messagesController = getMessagesController();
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

    public final void m0(int i) {
        View m;
        float R0;
        dr7 dr7Var = this.Y[i];
        gr7 gr7Var = this.b[i].g;
        if (dr7Var == null || gr7Var == null || (m = gr7Var.f3.m(dr7Var.e)) == null) {
            return;
        }
        boolean z = dr7Var.h;
        ir7 ir7Var = this.V;
        if (z) {
            float R02 = R0(m, -1.0f);
            float f = dr7Var.i - (dr7Var.j * R02);
            float f2 = dr7Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (ir7Var.a - f2) / (1.0f - f2)));
            float f3 = dr7Var.n;
            float f4 = 1.0f - max;
            R0 = f3 - (Math.max(0.0f, f3 - dr7Var.l) * f4);
            float f5 = dr7Var.o;
            float max2 = (Math.max(0.0f, dr7Var.m - f5) * f4) + f5;
            if (f + R02 > max2) {
                f = max2 - R02;
            }
            if (f >= R0) {
                R0 = f;
            }
        } else {
            if (!dr7Var.d) {
                dr7Var.b = Math.round(r2) - ((dr7Var.f + dr7Var.g) - (R0(m, ir7Var.b) / 2.0f));
                dr7Var.d = true;
            }
            R0 = ((dr7Var.f + dr7Var.g) - (R0(m, -1.0f) / 2.0f)) + dr7Var.b;
        }
        dr7Var.a = R0;
        dr7Var.c = true;
        gr7Var.f3.g1(dr7Var.e, Math.round(R0) - gr7Var.getPaddingTop());
    }

    public final void m1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new oq7(this, (byte) 0)), this.classGuid);
    }

    public final void n0() {
        for (hr7 hr7Var : this.b) {
            if (hr7Var.g != null) {
                for (int i = 0; i < hr7Var.g.getChildCount(); i++) {
                    View childAt = hr7Var.g.getChildAt(i);
                    if (childAt instanceof ic4) {
                        ((ic4) childAt).D(true);
                    }
                }
            }
        }
        R1(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n1(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        zq7 zq7Var;
        hr7 hr7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (hr7Var.s) {
            hr7Var.w |= z;
            return;
        }
        if (z || !hr7Var.u) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.R)) {
                    return;
                }
                if (!z && (this.S != null || !hr7Var.t)) {
                    return;
                }
            }
            String str = this.R;
            hr7Var.x = z;
            hr7Var.y = z;
            if (z) {
                hr7Var.f.clear();
                hr7Var.E = false;
                if (i == 0 || i == 1) {
                    hr7Var.F = System.currentTimeMillis();
                    W1(i, true);
                }
            } else if (!hr7Var.t && (i == 0 || i == 1)) {
                hr7Var.F = System.currentTimeMillis();
            }
            if (z && (zq7Var = hr7Var.i) != null) {
                zq7Var.setRefreshing(true);
            }
            hr7Var.s = true;
            hr7Var.v = false;
            T1(hr7Var);
            if (z) {
                C1(i);
            }
            if (i == 0 || i == 2) {
                TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                tL_feed_getForYou2.limit = 30;
                if (i == 2) {
                    tL_feed_getForYou2.query = str;
                }
                tL_feed_getForYou2.refresh = i == 0 && z && hr7Var.z;
                hr7Var.z = false;
                tL_feed_getForYou = tL_feed_getForYou2;
            } else {
                TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                tL_feed_getFeed.limit = 30;
                tL_feed_getFeed.offset_position = z ? null : hr7Var.G;
                tL_feed_getForYou = tL_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new ff7(this, hr7Var, i, str, z)), this.classGuid);
        }
    }

    public final void o1(hr7 hr7Var) {
        gr7 gr7Var;
        int i;
        int i2;
        if (this.h || (gr7Var = hr7Var.g) == null) {
            return;
        }
        int K0 = gr7Var.f3.K0();
        int M0 = hr7Var.g.f3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                rfc G = hr7Var.g.g3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof e97) {
                        TLRPC.Message message2 = ((e97) obj).k;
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
                if (V0(feedPosition, hr7Var.H)) {
                    hr7Var.H = feedPosition;
                    ak7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new wh7((Object) messagesStorage, (Object) hr7Var.G, (Object) hr7Var.H, (byte) 4));
                    byte b = 1;
                    W1(1, true);
                    sq7 sq7Var = hr7Var.I;
                    if (sq7Var != null) {
                        pl.r(sq7Var);
                    }
                    sq7 sq7Var2 = new sq7(this, hr7Var, b);
                    hr7Var.I = sq7Var2;
                    pl.f3(sq7Var2, 500L);
                }
            }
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
        v0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        zo5 zo5Var = this.parentLayout;
        if (zo5Var == null || !((ActionBarLayout) zo5Var).w()) {
            S0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, rt7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, rt7.R);
        getNotificationCenter().b(this, rt7.S);
        getNotificationCenter().b(this, rt7.r);
        l1();
        this.f0 = es7.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_feed.TL_feed_getSettings(), new dx0(i2, (byte) 3));
        while (true) {
            fd4[] fd4VarArr = this.Z;
            if (i >= fd4VarArr.length) {
                break;
            }
            fd4VarArr[i] = new fd4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        pl.f3(this.a0, 100L);
        String i3 = gd4.i(this.currentAccount);
        if (i3 != null) {
            gd4.e.postRunnable(new nw2(i3, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.A0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((kr7) it.next()).b);
        }
        hashMap.clear();
        S0();
        this.h = true;
        pl.r(this.a0);
        pd4 pd4Var = this.b0;
        pd4Var.e &= pd4Var.d;
        pd4Var.b();
        for (fd4 fd4Var : this.Z) {
            fd4Var.a.b(false);
            fd4Var.a();
        }
        axa axaVar = this.V.c;
        if (axaVar != null) {
            axaVar.d();
        }
        Iterator it2 = this.W.values().iterator();
        while (it2.hasNext()) {
            axa axaVar2 = ((ir7) it2.next()).c;
            if (axaVar2 != null) {
                axaVar2.d();
            }
        }
        Iterator it3 = this.X.values().iterator();
        while (it3.hasNext()) {
            axa axaVar3 = ((ir7) it3.next()).c;
            if (axaVar3 != null) {
                axaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        lq7 lq7Var = this.S;
        if (lq7Var != null) {
            pl.r(lq7Var);
        }
        getNotificationCenter().n(this, rt7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, rt7.R);
        getNotificationCenter().n(this, rt7.S);
        getNotificationCenter().n(this, rt7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (hr7 hr7Var : this.b) {
            sq7 sq7Var = hr7Var.I;
            if (sq7Var != null) {
                pl.r(sq7Var);
                hr7Var.I.run();
            }
            hr7Var.g = null;
            hr7Var.h = null;
            hr7Var.i = null;
            hr7Var.j = null;
            hr7Var.k = null;
            hr7Var.l = null;
            hr7Var.m = null;
            hr7Var.n = null;
            hr7Var.o = null;
            hr7Var.p = null;
            hr7Var.q = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        is1 is1Var;
        super.onResume();
        zo5 zo5Var = this.parentLayout;
        if (zo5Var == null || !((ActionBarLayout) zo5Var).w()) {
            S0();
        }
        u0();
        if (!this.d0 || (is1Var = this.x) == null) {
            return;
        }
        p1(is1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            h35 h35Var = this.a;
            if (h35Var != null) {
                h35Var.a(getThemedColor(lvb.d6));
            }
            el3 el3Var = this.E;
            if (el3Var != null) {
                el3Var.updateColors();
            }
            getThemedColor(lvb.n6);
            for (int i = 0; i < 2; i++) {
                hr7 hr7Var = this.b[i];
                int i2 = lvb.Ji;
                int themedColor = getThemedColor(i2);
                TextView textView = hr7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = hr7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = hr7Var.l;
                if (linearLayout != null) {
                    int M = pl.M(19.0f);
                    int themedColor2 = getThemedColor(lvb.Fi);
                    int p1 = lvb.p1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(lvb.i0(M, M, M, M, themedColor2, p1, p1));
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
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
        tb tbVar = this.C0;
        if (tbVar == null || tbVar.getVisibility() != 0) {
            return;
        }
        tb tbVar2 = this.C0;
        if (z) {
            f = 1.0f - f;
        }
        tbVar2.setAlpha(f);
    }

    @Override // q9d
    public final void p(tad tadVar) {
        int i = tadVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        U1(false);
    }

    public final void p0(jd4 jd4Var, boolean z, String str) {
        this.b0.a(jd4Var, z, PhotoViewer.C0() && PhotoViewer.r0().V0());
        gd4.c(this.currentAccount, jd4Var, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p1(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (this.h) {
            return;
        }
        if (i == 0 || i == 1) {
            hr7[] hr7VarArr = this.b;
            hr7 hr7Var = hr7VarArr[i];
            if (!hr7Var.B) {
                hr7Var.D = true;
                return;
            }
            if (!P0(hr7Var)) {
                hr7Var.D = false;
                hr7Var.F = System.currentTimeMillis();
                return;
            }
            if (hr7Var.s || hr7Var.C) {
                hr7Var.D = false;
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (i == 0) {
                long j = hr7Var.F;
                if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                    hr7Var.D = false;
                    return;
                }
            }
            hr7Var.D = false;
            hr7Var.F = currentTimeMillis;
            if (this.h) {
                return;
            }
            if (i == 0 || i == 1) {
                hr7 hr7Var2 = hr7VarArr[i];
                if (hr7Var2.C || hr7Var2.s) {
                    return;
                }
                hr7Var2.C = true;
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
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new vf7(this, hr7Var2, i)), this.classGuid);
            }
        }
    }

    public final void q0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().o1(arrayList, arrayList2, true, true);
    }

    public final void q1() {
        if (this.h) {
            return;
        }
        r1();
        ir7 ir7Var = this.V;
        if (ir7Var.b()) {
            return;
        }
        Iterator it = this.W.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            ir7 ir7Var2 = (ir7) it.next();
            if (ir7Var2.b()) {
                z = true;
            } else if (ir7Var2.b == ir7Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            z |= ((ir7) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.Y, (Object) null);
        hr7[] hr7VarArr = this.b;
        for (hr7 hr7Var : hr7VarArr) {
            gr7 gr7Var = hr7Var.g;
            if (xq8.A(gr7Var)) {
                int i = gr7.F3;
                gr7Var.R1();
            }
        }
        for (int i2 = 0; i2 < hr7VarArr.length; i2++) {
            x1(i2);
            v1(i2);
        }
    }

    public final void r0(int i) {
        this.B0[i] = -1;
        hr7 hr7Var = this.b[i];
        Iterator it = this.A0.entrySet().iterator();
        while (it.hasNext()) {
            kr7 kr7Var = (kr7) ((Map.Entry) it.next()).getValue();
            if (kr7Var.c == i) {
                ArrayList arrayList = hr7Var.a;
                e97 e97Var = kr7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == e97Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(kr7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void r1() {
        int i = 0;
        while (true) {
            hr7[] hr7VarArr = this.b;
            if (i >= hr7VarArr.length) {
                return;
            }
            gr7 gr7Var = hr7VarArr[i].g;
            if (gr7Var != null) {
                for (int i2 = 0; i2 < gr7Var.getChildCount(); i2++) {
                    View childAt = gr7Var.getChildAt(i2);
                    if (childAt instanceof ic4) {
                        ((ic4) childAt).B();
                    } else if (childAt instanceof rb4) {
                        ((rb4) childAt).p();
                    }
                }
                m0(i);
            }
            i++;
        }
    }

    public final dr7 s0(int i) {
        int S;
        gr7 gr7Var = this.b[i].g;
        if (gr7Var == null || gr7Var.getChildCount() == 0 || !gr7Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (gr7Var.getHeight() - gr7Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < gr7Var.getChildCount(); i2++) {
            View childAt = gr7Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (S = RecyclerView.S(childAt)) != -1) {
                dr7 dr7Var = new dr7();
                dr7Var.e = S;
                dr7Var.f = height;
                dr7Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return dr7Var;
            }
        }
        return null;
    }

    public final void s1(int i) {
        if (i == 0 || i == 1) {
            hr7 hr7Var = this.b[i];
            if (i == 1 && hr7Var.E) {
                hr7Var.E = false;
                W1(1, true);
                n1(1, true);
            } else {
                hr7Var.f.clear();
                W1(i, true);
                E1(i);
            }
        }
    }

    public final void t0(int i, e97 e97Var) {
        String j;
        String str;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        ts7 ts7Var = this.o0;
        if (i != 0 || e97Var == null || ts7Var.k(e97Var.k) != 2 || (j = ts7Var.j(e97Var.k)) == null || "?".equals(j)) {
            return;
        }
        ncc nccVar = getMessagesController().l4;
        String l = ts7.l(this.currentAccount);
        nccVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (e97Var == null) {
            str = null;
        } else {
            str = e97.B0(e97Var.k) + "_" + e97Var.f1();
        }
        wx6.v(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((e97Var == null || e97Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(e97Var != null ? e97Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(e97Var == null ? 0 : e97Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (e97Var == null || e97Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (tL_textWithEntities = (message = e97Var.k).translatedText) == null || TextUtils.isEmpty(tL_textWithEntities.text) || !l.equals(message.translatedToLanguage)) {
            return;
        }
        long B0 = e97.B0(e97Var.k);
        gcc gccVar = new gcc();
        gccVar.a = message.edit_date;
        gccVar.b = j;
        gccVar.c = l;
        gccVar.d = message.translatedText;
        synchronized (nccVar.w) {
            nccVar.w.put(B0 + "_" + message.id, gccVar);
        }
        Log.d("NEWSTR", "premium=" + nccVar.getUserConfig().p() + " chatTr=" + nccVar.r() + " avail=" + nccVar.v(B0) + " hasSetting=" + nccVar.a.indexOfKey(B0) + " hidden=" + nccVar.z(B0) + " restricted=" + nccVar.w(j) + " chatTo=" + nccVar.m(B0));
        if (!nccVar.getUserConfig().p() || !nccVar.r() || !nccVar.v(B0) || nccVar.a.indexOfKey(B0) >= 0 || nccVar.z(B0) || nccVar.w(j)) {
            return;
        }
        synchronized (nccVar) {
            nccVar.b.add(Long.valueOf(B0));
            nccVar.e.put(Long.valueOf(B0), j);
            if (!l.equals(nccVar.m(B0))) {
                nccVar.d.put(Long.valueOf(B0), l);
            }
            nccVar.a.put(B0, Boolean.TRUE);
        }
        nccVar.I();
        ArrayList arrayList = (ArrayList) nccVar.n.U.f(B0);
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e97 e97Var2 = (e97) obj;
                if (e97Var2 != null && nccVar.a(e97Var2.k) && e97Var2.h6(false)) {
                    rt7.f(nccVar.currentAccount).k(2, 0);
                }
            }
        }
        rt7.f(nccVar.currentAccount).k(rt7.R1, Long.valueOf(B0), Boolean.TRUE);
    }

    public final void t1(mr7 mr7Var) {
        nr7 nr7Var;
        if (TextUtils.isEmpty(mr7Var.f) || getParentActivity() == null) {
            return;
        }
        nr7[] nr7VarArr = this.s0;
        int length = nr7VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                nr7Var = null;
                break;
            }
            nr7Var = nr7VarArr[i];
            if (nr7Var != null && (nr7Var.d.contains(mr7Var) || nr7Var.c.contains(mr7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (nr7Var != null) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = mr7Var.b.random_id;
            tL_messages_clickSponsoredMessage.media = false;
            ConnectionsManager.getInstance(nr7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
        }
        l11.t(getParentActivity(), Uri.parse(mr7Var.f), true, false, false, null, null, false, getMessagesController().n4.L2.f, false, false);
    }

    public final void u0() {
        int i = this.w;
        int i2 = tla.R0;
        if (i != i2) {
            this.w = i2;
            for (hr7 hr7Var : this.b) {
                gr7 gr7Var = hr7Var.g;
                if (gr7Var != null) {
                    gr7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < hr7Var.g.getChildCount(); i3++) {
                        View childAt = hr7Var.g.getChildAt(i3);
                        if (childAt instanceof ic4) {
                            ic4 ic4Var = (ic4) childAt;
                            if (ic4Var.F0 != tla.R0) {
                                e97 e97Var = ic4Var.Q;
                                if (e97Var != null) {
                                    ic4Var.x(e97Var, ic4Var.R);
                                } else {
                                    ic4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // pn6
    public final void v() {
        int currentPosition;
        if (this.O) {
            currentPosition = 2;
        } else {
            is1 is1Var = this.x;
            currentPosition = is1Var != null ? is1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            hr7[] hr7VarArr = this.b;
            if (hr7VarArr[currentPosition].g != null) {
                if (currentPosition == 1 && hr7VarArr[1].E) {
                    s1(1);
                } else {
                    E1(currentPosition);
                }
            }
        }
    }

    public final void v0() {
        el3 el3Var = this.E;
        if (el3Var == null || !this.N) {
            return;
        }
        el3Var.post(new ob7(el3Var, (byte) 12));
        this.E.r.getText().clear();
        pl.v1(this.E.r);
        this.E.r.clearFocus();
        this.E.setCloseButtonVisible(false);
        K1(false);
    }

    public final void v1(int i) {
        gr7 gr7Var;
        int height;
        int i2;
        int i3;
        nr7 nr7Var;
        View view;
        Integer num;
        nr7 g0 = g0(i);
        hr7 hr7Var = this.b[i];
        if (g0 != null) {
            ArrayList arrayList = g0.d;
            ArrayList arrayList2 = g0.c;
            if (this.h) {
                return;
            }
            gr7 gr7Var2 = hr7Var.g;
            HashMap hashMap = hr7Var.J;
            if (gr7Var2 == null || !hr7Var.t) {
                return;
            }
            if ((hr7Var.s && hr7Var.x) || hr7Var.v || U0() || (height = (gr7Var = hr7Var.g).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < gr7Var.getChildCount(); i4++) {
                View childAt = gr7Var.getChildAt(i4);
                if (childAt instanceof ic4) {
                    ic4 ic4Var = (ic4) childAt;
                    if (ic4Var.getMessage() != null) {
                        String A1 = A1(ic4Var.getMessage().k);
                        hashMap2.put(A1, childAt);
                        hashMap.put(A1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = hr7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof e97) {
                    arrayList3.add(A1(((e97) obj).k));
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
                mr7 mr7Var = arrayList.isEmpty() ? null : (mr7) a10.g(i6, arrayList);
                int indexOf = mr7Var == null ? -1 : arrayList3.indexOf(mr7Var.i);
                if (mr7Var == null) {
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
                int size4 = (mr7Var == null || !hr7Var.u) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    nr7Var = g0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && mr7Var != null) {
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
                    if (i10 >= i9 && (mr7Var == null || f2 >= (height << 1))) {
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
                    g0 = nr7Var;
                }
                i10 = -1;
                if (i10 < 0 && mr7Var == null && hr7Var.u) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                mr7 mr7Var2 = (mr7) arrayList2.remove(0);
                mr7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(mr7Var2);
                i6 = i2;
                i8 = i6;
                g0 = nr7Var;
            }
            i2 = i6;
            if (i8 != 0) {
                T1(hr7Var);
            }
            mr7 mr7Var3 = arrayList.isEmpty() ? null : (mr7) a10.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (mr7Var3 == null || (arrayList3.indexOf(mr7Var3.i) <= i7 && !hr7Var.u)) {
                    C1(i);
                }
            }
        }
    }

    public final void w0(String str) {
        if (pl.g(str)) {
            c41.b0(this).i(ag6.M0(2131743788, null)).j();
        }
    }

    public final FrameLayout x0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(pl.M(24.0f), pl.M(24.0f), pl.M(24.0f), pl.M(24.0f));
        frameLayout.addView(linearLayout, j0f.e(-1, -2, 17));
        bf0 bf0Var = new bf0(context);
        linearLayout.addView(bf0Var, j0f.r(rt7.N1, rt7.N1, 1));
        sw6.d0(this.currentAccount).f2(bf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(ag6.M0(i == 1 ? 2131747987 : i == 2 ? 2131747988 : 2131747989, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(pl.o());
        jwb.X(textView, lvb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = xq8.m(linearLayout, textView, j0f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        m.setText(ag6.M0(i == 1 ? 2131747990 : i == 2 ? 2131747991 : 2131747992, null));
        m.setTextSize(14.0f);
        jwb.X(m, lvb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, j0f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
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
    public final void x1(int i) {
        ahc ahcVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<e97> arrayList;
        TLRPC.PhotoSize x;
        gc4 gc4Var;
        if (this.h || i < 0) {
            return;
        }
        hr7[] hr7VarArr = this.b;
        if (i < hr7VarArr.length) {
            hr7 hr7Var = hr7VarArr[i];
            gr7 gr7Var = hr7Var.g;
            ArrayList arrayList2 = hr7Var.a;
            if (gr7Var == null || (ahcVar = gr7Var.g3) == null || arrayList2.isEmpty() || (M0 = gr7Var.f3.M0()) < 0) {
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
                    rfc G = ahcVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof e97) {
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
                ze4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof e97) {
                        i4++;
                        e97 e97Var = (e97) obj2;
                        ArrayList arrayList3 = (ArrayList) hr7Var.c.get(e97Var);
                        ir7 ir7Var = (ir7) this.W.get(w1(i, e97Var));
                        if (ir7Var == null) {
                            ir7Var = this.V;
                        }
                        boolean z2 = ir7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(e97Var);
                        ?? r9 = z;
                        for (e97 e97Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = ic4.R0;
                                int Z0 = z2 ? pl.Z0(z) : pl.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo s = ic4.s(e97Var2);
                                hr7 hr7Var2 = hr7Var;
                                if (s != null) {
                                    TLRPC.PhotoSize x2 = ze4.x(s.sizes, Z0, z3, null, true);
                                    if (x2 != null && x2.location != null) {
                                        gc4Var = new gc4(lr5.i(x2, s), x2);
                                    }
                                    gc4Var = null;
                                } else {
                                    TLRPC.Document F0 = e97Var2.F0();
                                    if (F0 != null && (x = ze4.x(F0.thumbs, Z0, z3, null, true)) != null && x.location != null) {
                                        gc4Var = new gc4(lr5.c(x, F0), x);
                                    }
                                    gc4Var = null;
                                }
                                if (gc4Var == null) {
                                    hr7Var = hr7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = gc4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String s2 = ze4.s(null, photoSize);
                                    if (!TextUtils.isEmpty(s2)) {
                                        HashMap hashMap = this.A0;
                                        if (!hashMap.containsKey(s2)) {
                                            fileLoader.getClass();
                                            if (!ze4.L(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(s2, new kr7(e97Var, photoSize, i));
                                                fileLoader.X(gc4Var.a, e97Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    hr7Var = hr7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    hr7Var = hr7Var;
                    z = false;
                }
            }
        }
    }

    public final hi2 y0(Context context) {
        x89 x89Var = new x89(context);
        x89Var.f(R.raw.utyan_empty, rt7.N1, rt7.N1, null);
        x89Var.d();
        TextView textView = new TextView(context);
        textView.setText(ag6.M0(2131745472, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(pl.o());
        jwb.X(textView, lvb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(ag6.M0(2131745479, null));
        textView2.setTextSize(14.0f);
        jwb.X(textView2, lvb.y6, getResourceProvider());
        textView2.setGravity(17);
        hi2 hi2Var = new hi2(context, textView, textView2, x89Var);
        hi2Var.setOrientation(1);
        hi2Var.setGravity(17);
        hi2Var.setPadding(pl.M(24.0f), pl.M(12.0f), pl.M(24.0f), pl.M(12.0f));
        hi2Var.addView(x89Var, j0f.t(rt7.N1, rt7.N1, 1, 0, 0, 0, 16));
        hi2Var.addView(textView, j0f.o(-1, -2));
        hi2Var.addView(textView2, j0f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return hi2Var;
    }

    public final void y1(bw1 bw1Var, int i, e97 e97Var) {
        jd4 D0 = D0(i, e97Var, "open_post", null);
        hd4 hd4Var = D0.f;
        if (hd4Var != null) {
            bw1Var.Hb = new sz0(hd4Var, new int[]{D0.d}, e97Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        bw1Var.Ib = D0;
    }

    public final gr7 z0(Context context, int i) {
        hr7 hr7Var = this.b[i];
        gr7 gr7Var = new gr7(this, context, i, new f((Object) this, i, (Object) hr7Var, (Object) context, (byte) 7), new kf((Object) this, i, (Object) hr7Var, (byte) 10), new eh((Object) this, i, (byte) 16));
        gr7Var.setClipToPadding(false);
        gr7Var.setPadding(0, J0(), 0, K0(i));
        gr7Var.j(new br7(this, i, gr7Var, hr7Var));
        this.glassEngine.b(gr7Var);
        return gr7Var;
    }

    public final b8 z1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        b8 b8Var = new b8(0, this.resourceProvider, getParentActivity(), z, z2);
        b8Var.j(str, i, null);
        b8Var.setMinimumWidth(rt7.p2);
        b8Var.setOnClickListener(new cy5(this, runnable, (byte) 13));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var);
        return b8Var;
    }

    @Override // q9d
    public final void w() {
    }
}

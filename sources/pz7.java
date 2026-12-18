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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pz7 extends e implements hv6, r18, zmd {
    public static final rh4 I0 = new rh4(null, 0, null);
    public boolean A0;
    public int B0;
    public pr5 C0;
    public final HashMap D0;
    public final int[] E0;
    public wb F0;
    public final pp4[] G0;
    public oo3 H;
    public jn0 H0;
    public float I;
    public ValueAnimator J;
    public int K;
    public d79 L;
    public f71 M;
    public Boolean N;
    public fz7 O;
    public g3b P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public qy7 V;
    public f3b W;
    public boolean X;
    public final mz7 Y;
    public final HashMap Z;
    public y95 a;
    public final HashMap a0;
    public final lz7[] b;
    public final hz7[] b0;
    public final ArrayList c;
    public final ph4[] c0;
    public final HashSet d;
    public final qy7 d0;
    public final HashSet e;
    public final ai4 e0;
    public boolean f;
    public String f0;
    public boolean g0;
    public boolean h;
    public int h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public byte l0;
    public final HashSet m0;
    public boolean n;
    public final HashSet n0;
    public int o0;
    public boolean p0;
    public HashSet q0;
    public boolean r;
    public final v08 r0;
    public boolean s;
    public boolean s0;
    public boolean t0;
    public final HashSet u0;
    public final rz7[] v0;
    public int w;
    public bi9 w0;
    public jt1 x;
    public bi9 x0;
    public dz7 y;
    public int y0;
    public boolean z0;

    public pz7() {
        super(null);
        byte b = 1;
        this.b = new lz7[]{new lz7(), new lz7(), new lz7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = hwa.S0;
        this.U = "";
        boolean z = ep7.e1().getBoolean("news_expanded", false);
        this.X = z;
        float f = z ? 1.0f : 0.0f;
        this.Y = new mz7(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new hz7[3];
        this.c0 = new ph4[3];
        this.d0 = new qy7(this, (byte) 9);
        this.e0 = new ai4(new au3((byte) 27), new lf3(qh4.i(this.currentAccount), b));
        this.h0 = -1;
        this.m0 = new HashSet();
        this.n0 = new HashSet();
        this.o0 = 1;
        this.r0 = new v08(this.currentAccount, new ry7(this, (byte) 6));
        this.u0 = new HashSet();
        this.v0 = new rz7[2];
        this.y0 = -1;
        this.B0 = -1;
        this.D0 = new HashMap();
        this.E0 = new int[]{-1, -1, -1};
        this.G0 = new pp4[2];
    }

    public static TLRPC.Message I1(ArrayList arrayList) {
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

    public static String K1(int i, ug7 ug7Var) {
        return i + "_" + ug7.B0(ug7Var.k) + "_" + ug7Var.f1();
    }

    public static String O1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(ug7.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void Q0(int i, pp4 pp4Var, nr7 nr7Var, ArrayList arrayList) {
        if (nr7Var != null) {
            ArrayList arrayList2 = nr7Var.c;
            ArrayList arrayList3 = nr7Var.b;
            if (!arrayList3.isEmpty()) {
                ep7.s1(i).k4(arrayList3, true);
            }
            if (!arrayList2.isEmpty()) {
                ep7.s1(i).d4(arrayList2, true);
            }
        }
        pp4Var.b = nr7Var;
        pp4Var.c = arrayList;
        pp4Var.a = true;
        rh5 rh5Var = (rh5) pp4Var.d;
        pp4Var.d = null;
        if (rh5Var != null) {
            rh5Var.run();
        }
    }

    public static boolean Z0(lz7 lz7Var) {
        ArrayList arrayList = lz7Var.a;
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

    public static boolean a1(lz7 lz7Var) {
        ArrayList arrayList = lz7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof ug7) {
                return true;
            }
        }
        return false;
    }

    public static float c1(View view, float f) {
        int height;
        if (view instanceof tg4) {
            tg4 tg4Var = (tg4) view;
            if (f < 0.0f) {
                f = tg4Var.getProgress();
            }
            height = cm.X1(Math.max(0.0f, Math.min(1.0f, f)), tg4Var.j0, tg4Var.k0);
        } else {
            if (view instanceof cg4) {
                cg4 cg4Var = (cg4) view;
                if (f < 0.0f) {
                    f = cg4Var.getProgress();
                }
                return (1.0f - cg4Var.j0) * cm.X1(Math.max(0.0f, Math.min(1.0f, f)), cg4Var.V.p, cg4Var.W.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static void f2(lz7 lz7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = lz7Var.a;
            HashSet hashSet = lz7Var.b;
            if (i >= arrayList.size()) {
                return;
            }
            if ((arrayList.get(i) instanceof ug7) && (i2 = i2 + 1) > 300) {
                int i3 = i - 1;
                ug7 ug7Var = (ug7) arrayList.remove(i);
                ArrayList arrayList2 = (ArrayList) lz7Var.c.remove(ug7Var);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        ug7 ug7Var2 = (ug7) obj;
                        if (ug7Var2 != null && ug7Var2.k != null) {
                            hashSet.remove(ug7.B0(ug7Var2.k) + ":" + ug7Var2.k.id);
                        }
                    }
                } else if (ug7Var.k != null) {
                    hashSet.remove(ug7.B0(ug7Var.k) + ":" + ug7Var.k.id);
                }
                i = i3;
            }
            i++;
        }
    }

    public static boolean g1(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
        int i;
        int i2;
        if (feedPosition2 == null || (i = feedPosition.date) > (i2 = feedPosition2.date)) {
            return true;
        }
        return i == i2 && feedPosition.id > feedPosition2.id;
    }

    public static void o0(gh4 gh4Var, int i, HashSet hashSet) {
        ArrayList arrayList = gh4Var.i;
        String l = v08.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = v08.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = boc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = v08.i(((tnc) obj).a);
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
            String A0 = rmc.A0(rmc.F0(str3, null, null, true));
            if (A0 == null) {
                A0 = str3;
            }
            arrayList.add(new eh4(A0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                gh4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131747871, null).concat(" ￼"));
        mq2 mq2Var = new mq2(R.drawable.news_chevron_down, 2);
        mq2Var.c(cm.M(12.0f));
        spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new eh4(spannableStringBuilder, "more", null));
    }

    public static void r0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(i83.h).withEndAction(z ? null : new vf7(viewGroup, (byte) 16)).start();
    }

    public static void x0(lz7 lz7Var, List list, rh4 rh4Var) {
        HashMap hashMap = lz7Var.d;
        if (rh4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(O1(message))) {
                    hashMap.put(O1(message), rh4Var);
                }
            }
        }
    }

    public final void A0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().q1(arrayList, arrayList2, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A1(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        ez7 ez7Var;
        lz7 lz7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (lz7Var.s) {
            lz7Var.w |= z;
            return;
        }
        if (z || !lz7Var.u) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.U)) {
                    return;
                }
                if (!z && (this.V != null || !lz7Var.t)) {
                    return;
                }
            }
            String str = this.U;
            lz7Var.x = z;
            lz7Var.y = z;
            if (z) {
                lz7Var.f.clear();
                lz7Var.E = false;
                if (i == 0 || i == 1) {
                    lz7Var.F = System.currentTimeMillis();
                    j2(i, true);
                }
            } else if (!lz7Var.t && (i == 0 || i == 1)) {
                lz7Var.F = System.currentTimeMillis();
            }
            if (z && (ez7Var = lz7Var.i) != null) {
                ez7Var.setRefreshing(true);
            }
            lz7Var.s = true;
            lz7Var.v = false;
            g2(lz7Var);
            if (z) {
                Q1(i);
            }
            if (i == 0 || i == 2) {
                TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                tL_feed_getForYou2.limit = 30;
                if (i == 2) {
                    tL_feed_getForYou2.query = str;
                }
                tL_feed_getForYou2.refresh = i == 0 && z && lz7Var.z;
                lz7Var.z = false;
                tL_feed_getForYou = tL_feed_getForYou2;
            } else {
                TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                tL_feed_getFeed.limit = 30;
                tL_feed_getFeed.offset_position = z ? null : lz7Var.G;
                tL_feed_getForYou = tL_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new sm7(this, lz7Var, i, str, z)), this.classGuid);
        }
    }

    public final void B0(int i) {
        this.E0[i] = -1;
        lz7 lz7Var = this.b[i];
        Iterator it = this.D0.entrySet().iterator();
        while (it.hasNext()) {
            oz7 oz7Var = (oz7) ((Map.Entry) it.next()).getValue();
            if (oz7Var.c == i) {
                ArrayList arrayList = lz7Var.a;
                ug7 ug7Var = oz7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == ug7Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(oz7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void B1(int i) {
        if (i == 0 || i == 1) {
            lz7 lz7Var = this.b[i];
            if (lz7Var.A || lz7Var.B || this.h) {
                return;
            }
            lz7Var.A = true;
            pp4[] pp4VarArr = this.G0;
            pp4 pp4Var = pp4VarArr[i];
            pp4VarArr[i] = null;
            if (pp4Var == null) {
                int i2 = this.currentAccount;
                pp4Var = new pp4();
                sr7 a0 = sr7.a0(i2);
                a0.a.b(new rh5((Object) a0, i, (Object) new is0(i2, (Object) pp4Var, (byte) 3), (byte) 16));
            }
            if (pp4Var.a) {
                v0(i, pp4Var);
            } else {
                pp4Var.d = new rh5((Object) this, i, (Object) pp4Var, (byte) 19);
            }
        }
    }

    public final hz7 C0(int i) {
        int U;
        kz7 kz7Var = this.b[i].g;
        if (kz7Var == null || kz7Var.getChildCount() == 0 || !kz7Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (kz7Var.getHeight() - kz7Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < kz7Var.getChildCount(); i2++) {
            View childAt = kz7Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (U = RecyclerView.U(childAt)) != -1) {
                hz7 hz7Var = new hz7();
                hz7Var.e = U;
                hz7Var.f = height;
                hz7Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return hz7Var;
            }
        }
        return null;
    }

    public final void C1(lz7 lz7Var) {
        kz7 kz7Var;
        int i;
        int i2;
        if (this.h || (kz7Var = lz7Var.g) == null) {
            return;
        }
        int K0 = kz7Var.j3.K0();
        int M0 = lz7Var.g.j3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                zqc G = lz7Var.g.k3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof ug7) {
                        TLRPC.Message message2 = ((ug7) obj).k;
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
                if (g1(feedPosition, lz7Var.H)) {
                    lz7Var.H = feedPosition;
                    sr7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new ln7((Object) messagesStorage, (Object) lz7Var.G, (Object) lz7Var.H, (byte) 6));
                    byte b = 1;
                    j2(1, true);
                    xy7 xy7Var = lz7Var.I;
                    if (xy7Var != null) {
                        cm.r(xy7Var);
                    }
                    xy7 xy7Var2 = new xy7(this, lz7Var, b);
                    lz7Var.I = xy7Var2;
                    cm.g3(xy7Var2, 500L);
                }
            }
        }
    }

    public final void D0(int i, ug7 ug7Var) {
        String j;
        String str;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        v08 v08Var = this.r0;
        if (i != 0 || ug7Var == null || v08Var.k(ug7Var.k) != 2 || (j = v08Var.j(ug7Var.k)) == null || "?".equals(j)) {
            return;
        }
        boc bocVar = getMessagesController().o4;
        String l = v08.l(this.currentAccount);
        bocVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (ug7Var == null) {
            str = null;
        } else {
            str = ug7.B0(ug7Var.k) + "_" + ug7Var.f1();
        }
        ny6.v(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((ug7Var == null || ug7Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(ug7Var != null ? ug7Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(ug7Var == null ? 0 : ug7Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (ug7Var == null || ug7Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (tL_textWithEntities = (message = ug7Var.k).translatedText) == null || TextUtils.isEmpty(tL_textWithEntities.text) || !l.equals(message.translatedToLanguage)) {
            return;
        }
        long B0 = ug7.B0(ug7Var.k);
        unc uncVar = new unc();
        uncVar.a = message.edit_date;
        uncVar.b = j;
        uncVar.c = l;
        uncVar.d = message.translatedText;
        synchronized (bocVar.w) {
            bocVar.w.put(B0 + "_" + message.id, uncVar);
        }
        Log.d("NEWSTR", "premium=" + bocVar.getUserConfig().p() + " chatTr=" + bocVar.r() + " avail=" + bocVar.v(B0) + " hasSetting=" + bocVar.a.indexOfKey(B0) + " hidden=" + bocVar.z(B0) + " restricted=" + bocVar.w(j) + " chatTo=" + bocVar.m(B0));
        if (!bocVar.getUserConfig().p() || !bocVar.r() || !bocVar.v(B0) || bocVar.a.indexOfKey(B0) >= 0 || bocVar.z(B0) || bocVar.w(j)) {
            return;
        }
        synchronized (bocVar) {
            bocVar.b.add(Long.valueOf(B0));
            bocVar.e.put(Long.valueOf(B0), j);
            if (!l.equals(bocVar.m(B0))) {
                bocVar.d.put(Long.valueOf(B0), l);
            }
            bocVar.a.put(B0, Boolean.TRUE);
        }
        bocVar.I();
        ArrayList arrayList = (ArrayList) bocVar.n.X.f(B0);
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ug7 ug7Var2 = (ug7) obj;
                if (ug7Var2 != null && bocVar.a(ug7Var2.k) && ug7Var2.n6(false)) {
                    v18.f(bocVar.currentAccount).k(2, 0);
                }
            }
        }
        v18.f(bocVar.currentAccount).k(v18.R1, Long.valueOf(B0), Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D1(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (this.h) {
            return;
        }
        if (i == 0 || i == 1) {
            lz7[] lz7VarArr = this.b;
            lz7 lz7Var = lz7VarArr[i];
            if (!lz7Var.B) {
                lz7Var.D = true;
                return;
            }
            if (!a1(lz7Var)) {
                lz7Var.D = false;
                lz7Var.F = System.currentTimeMillis();
                return;
            }
            if (lz7Var.s || lz7Var.C) {
                lz7Var.D = false;
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (i == 0) {
                long j = lz7Var.F;
                if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                    lz7Var.D = false;
                    return;
                }
            }
            lz7Var.D = false;
            lz7Var.F = currentTimeMillis;
            if (this.h) {
                return;
            }
            if (i == 0 || i == 1) {
                lz7 lz7Var2 = lz7VarArr[i];
                if (lz7Var2.C || lz7Var2.s) {
                    return;
                }
                lz7Var2.C = true;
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
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new qn7(this, lz7Var2, i)), this.classGuid);
            }
        }
    }

    @Override // hv6
    public final ca5 E() {
        return getBaseSimpleGlass().f();
    }

    public final void E0() {
        int i = this.w;
        int i2 = hwa.S0;
        if (i != i2) {
            this.w = i2;
            for (lz7 lz7Var : this.b) {
                kz7 kz7Var = lz7Var.g;
                if (kz7Var != null) {
                    kz7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < lz7Var.g.getChildCount(); i3++) {
                        View childAt = lz7Var.g.getChildAt(i3);
                        if (childAt instanceof tg4) {
                            tg4 tg4Var = (tg4) childAt;
                            if (tg4Var.I0 != hwa.S0) {
                                ug7 ug7Var = tg4Var.T;
                                if (ug7Var != null) {
                                    tg4Var.x(ug7Var, tg4Var.U);
                                } else {
                                    tg4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void E1() {
        if (this.h) {
            return;
        }
        F1();
        mz7 mz7Var = this.Y;
        if (mz7Var.b()) {
            return;
        }
        Iterator it = this.Z.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            mz7 mz7Var2 = (mz7) it.next();
            if (mz7Var2.b()) {
                z = true;
            } else if (mz7Var2.b == mz7Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            z |= ((mz7) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.b0, (Object) null);
        lz7[] lz7VarArr = this.b;
        for (lz7 lz7Var : lz7VarArr) {
            kz7 kz7Var = lz7Var.g;
            if (wz8.B(kz7Var)) {
                int i = kz7.J3;
                kz7Var.S1();
            }
        }
        for (int i2 = 0; i2 < lz7VarArr.length; i2++) {
            L1(i2);
            J1(i2);
        }
    }

    public final void F0() {
        oo3 oo3Var = this.H;
        if (oo3Var == null || !this.Q) {
            return;
        }
        oo3Var.post(new vf7(oo3Var, (byte) 18));
        this.H.r.getText().clear();
        cm.w1(this.H.r);
        this.H.r.clearFocus();
        this.H.setCloseButtonVisible(false);
        Y1(false);
    }

    public final void F1() {
        int i = 0;
        while (true) {
            lz7[] lz7VarArr = this.b;
            if (i >= lz7VarArr.length) {
                return;
            }
            kz7 kz7Var = lz7VarArr[i].g;
            if (kz7Var != null) {
                for (int i2 = 0; i2 < kz7Var.getChildCount(); i2++) {
                    View childAt = kz7Var.getChildAt(i2);
                    if (childAt instanceof tg4) {
                        ((tg4) childAt).B();
                    } else if (childAt instanceof cg4) {
                        ((cg4) childAt).p();
                    }
                }
                u0(i);
            }
            i++;
        }
    }

    public final void G0(String str) {
        if (cm.g(str)) {
            d51.b0(this).i(on6.M0(2131743714, null)).j();
        }
    }

    public final void G1(int i) {
        if (i == 0 || i == 1) {
            lz7 lz7Var = this.b[i];
            if (i == 1 && lz7Var.E) {
                lz7Var.E = false;
                j2(1, true);
                A1(1, true);
            } else {
                lz7Var.f.clear();
                j2(i, true);
                S1(i);
            }
        }
    }

    public final FrameLayout H0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(cm.M(24.0f), cm.M(24.0f), cm.M(24.0f), cm.M(24.0f));
        frameLayout.addView(linearLayout, zdf.e(-1, -2, 17));
        xf0 xf0Var = new xf0(context);
        linearLayout.addView(xf0Var, zdf.r(v18.N1, v18.N1, 1));
        l47.d0(this.currentAccount).f2(xf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(on6.M0(i == 1 ? 2131747919 : i == 2 ? 2131747920 : 2131747921, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(cm.o());
        m7c.X(textView, j6c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView m = wz8.m(linearLayout, textView, zdf.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        m.setText(on6.M0(i == 1 ? 2131747922 : i == 2 ? 2131747923 : 2131747924, null));
        m.setTextSize(14.0f);
        m7c.X(m, j6c.s6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, zdf.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void H1(qz7 qz7Var) {
        rz7 rz7Var;
        if (TextUtils.isEmpty(qz7Var.f) || getParentActivity() == null) {
            return;
        }
        rz7[] rz7VarArr = this.v0;
        int length = rz7VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                rz7Var = null;
                break;
            }
            rz7Var = rz7VarArr[i];
            if (rz7Var != null && (rz7Var.d.contains(qz7Var) || rz7Var.c.contains(qz7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (rz7Var != null) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = qz7Var.b.random_id;
            tL_messages_clickSponsoredMessage.media = false;
            ConnectionsManager.getInstance(rz7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
        }
        l21.t(getParentActivity(), Uri.parse(qz7Var.f), true, false, false, null, null, false, getMessagesController().q4.K2.f, false, false);
    }

    public final fk2 I0(Context context) {
        ei9 ei9Var = new ei9(context);
        ei9Var.f(R.raw.utyan_empty, v18.N1, v18.N1, null);
        ei9Var.d();
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131745404, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(cm.o());
        m7c.X(textView, j6c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(on6.M0(2131745411, null));
        textView2.setTextSize(14.0f);
        m7c.X(textView2, j6c.s6, getResourceProvider());
        textView2.setGravity(17);
        fk2 fk2Var = new fk2(context, textView, textView2, ei9Var);
        fk2Var.setOrientation(1);
        fk2Var.setGravity(17);
        fk2Var.setPadding(cm.M(24.0f), cm.M(12.0f), cm.M(24.0f), cm.M(12.0f));
        fk2Var.addView(ei9Var, zdf.t(v18.N1, v18.N1, 1, 0, 0, 0, 16));
        fk2Var.addView(textView, zdf.o(-1, -2));
        fk2Var.addView(textView2, zdf.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return fk2Var;
    }

    @Override // hv6
    public final void J() {
        E0();
        jt1 jt1Var = this.x;
        if (jt1Var != null) {
            D1(jt1Var.getCurrentPosition());
        }
    }

    public final kz7 J0(Context context, int i) {
        lz7 lz7Var = this.b[i];
        kz7 kz7Var = new kz7(this, context, i, new e((Object) this, i, (Object) lz7Var, (Object) context, (byte) 7), new xf((Object) this, i, (Object) lz7Var, (byte) 10), new rh((Object) this, i, (byte) 18));
        kz7Var.setClipToPadding(false);
        kz7Var.setPadding(0, U0(), 0, V0(i));
        kz7Var.l(new gz7(this, i, kz7Var, lz7Var));
        this.glassEngine.b(kz7Var);
        return kz7Var;
    }

    public final void J1(int i) {
        kz7 kz7Var;
        int height;
        int i2;
        int i3;
        rz7 rz7Var;
        View view;
        Integer num;
        rz7 n0 = n0(i);
        lz7 lz7Var = this.b[i];
        if (n0 != null) {
            ArrayList arrayList = n0.d;
            ArrayList arrayList2 = n0.c;
            if (this.h) {
                return;
            }
            kz7 kz7Var2 = lz7Var.g;
            HashMap hashMap = lz7Var.J;
            if (kz7Var2 == null || !lz7Var.t) {
                return;
            }
            if ((lz7Var.s && lz7Var.x) || lz7Var.v || f1() || (height = (kz7Var = lz7Var.g).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < kz7Var.getChildCount(); i4++) {
                View childAt = kz7Var.getChildAt(i4);
                if (childAt instanceof tg4) {
                    tg4 tg4Var = (tg4) childAt;
                    if (tg4Var.getMessage() != null) {
                        String O1 = O1(tg4Var.getMessage().k);
                        hashMap2.put(O1, childAt);
                        hashMap.put(O1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = lz7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof ug7) {
                    arrayList3.add(O1(((ug7) obj).k));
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
                qz7 qz7Var = arrayList.isEmpty() ? null : (qz7) y40.g(i6, arrayList);
                int indexOf = qz7Var == null ? -1 : arrayList3.indexOf(qz7Var.i);
                if (qz7Var == null) {
                    i2 = i6;
                    i3 = n0.e;
                } else {
                    if (indexOf < 0) {
                        break;
                    }
                    i2 = i6;
                    i3 = n0.f;
                }
                int i9 = i3 + indexOf;
                int size4 = (qz7Var == null || !lz7Var.u) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    rz7Var = n0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && qz7Var != null) {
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
                    if (i10 >= i9 && (qz7Var == null || f2 >= (height << 1))) {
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
                    n0 = rz7Var;
                }
                i10 = -1;
                if (i10 < 0 && qz7Var == null && lz7Var.u) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                qz7 qz7Var2 = (qz7) arrayList2.remove(0);
                qz7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(qz7Var2);
                i6 = i2;
                i8 = i6;
                n0 = rz7Var;
            }
            i2 = i6;
            if (i8 != 0) {
                g2(lz7Var);
            }
            qz7 qz7Var3 = arrayList.isEmpty() ? null : (qz7) y40.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (qz7Var3 == null || (arrayList3.indexOf(qz7Var3.i) <= i7 && !lz7Var.u)) {
                    Q1(i);
                }
            }
        }
    }

    public final void K0(Context context, int i) {
        lz7 lz7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        nz7 nz7Var = new nz7(context);
        jn0 jn0Var = this.H0;
        jn0 jn0Var2 = jn0Var;
        if (jn0Var == null) {
            y95 y95Var = new y95();
            this.a = y95Var;
            y95Var.a(getThemedColor(j6c.X5));
            jn0 jn0Var3 = new jn0(y95Var, y95Var, y95Var);
            this.H0 = jn0Var3;
            jn0Var2 = jn0Var3;
        }
        hn0 c = jn0Var2.c(nz7Var, new an0(j6c.X5, this.resourceProvider), false);
        c.r(cm.M(8.0f));
        c.s(cm.M(22.0f));
        nz7Var.setBackground(c);
        nz7Var.setPadding(cm.M(11.0f), cm.M(11.0f), cm.M(11.0f), cm.M(11.0f));
        nkf.b(nz7Var, 0.02f, 1.2f);
        int i2 = j6c.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(cm.M(14.0f), 0, cm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = cm.M(19.0f);
        int themedColor2 = getThemedColor(j6c.xi);
        int p1 = j6c.p1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(j6c.g0(M, M, M, M, themedColor2, p1, p1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, zdf.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(cm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(on6.M0(2131747906, null));
        linearLayout.addView(textView, zdf.t(-2, -2, 16, 5, 0, 0, 0));
        nz7Var.addView(linearLayout, zdf.e(-2, -1, 17));
        nz7Var.setOnClickListener(new v0(this, i, (byte) 14));
        nz7Var.setVisibility(4);
        nz7Var.setAlpha(0.0f);
        frameLayout.addView(nz7Var, zdf.e(-2, -1, 17));
        lz7Var.j = frameLayout;
        lz7Var.k = nz7Var;
        lz7Var.l = linearLayout;
        lz7Var.m = imageView;
        lz7Var.n = textView;
        lz7Var.o = Boolean.FALSE;
    }

    public final void L0(String str) {
        HashSet g = h08.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            h08.o(this.currentAccount, g);
            h08.k(this.currentAccount, null);
        }
        w0();
        boolean[] zArr = new boolean[1];
        d51.b0(this).K(R.raw.msg_translate, rmc.y0(cm.V2(on6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, rmc.F0(str, zArr, null, true)))), on6.M0(2131745093, null), new qy7(this, (byte) 14)).j();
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
    public final void L1(int i) {
        ksc kscVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<ug7> arrayList;
        TLRPC.PhotoSize x;
        rg4 rg4Var;
        if (this.h || i < 0) {
            return;
        }
        lz7[] lz7VarArr = this.b;
        if (i < lz7VarArr.length) {
            lz7 lz7Var = lz7VarArr[i];
            kz7 kz7Var = lz7Var.g;
            ArrayList arrayList2 = lz7Var.a;
            if (kz7Var == null || (kscVar = kz7Var.k3) == null || arrayList2.isEmpty() || (M0 = kz7Var.j3.M0()) < 0) {
                return;
            }
            int[] iArr = this.E0;
            if (M0 != iArr[i]) {
                iArr[i] = M0;
                while (true) {
                    z = false;
                    if (M0 < 0) {
                        break;
                    }
                    zqc G = kscVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof ug7) {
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
                kj4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof ug7) {
                        i4++;
                        ug7 ug7Var = (ug7) obj2;
                        ArrayList arrayList3 = (ArrayList) lz7Var.c.get(ug7Var);
                        mz7 mz7Var = (mz7) this.Z.get(K1(i, ug7Var));
                        if (mz7Var == null) {
                            mz7Var = this.Y;
                        }
                        boolean z2 = mz7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(ug7Var);
                        ?? r9 = z;
                        for (ug7 ug7Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = tg4.U0;
                                int a1 = z2 ? cm.a1(z) : cm.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo s = tg4.s(ug7Var2);
                                lz7 lz7Var2 = lz7Var;
                                if (s != null) {
                                    TLRPC.PhotoSize x2 = kj4.x(s.sizes, a1, z3, null, true);
                                    if (x2 != null && x2.location != null) {
                                        rg4Var = new rg4(qy5.i(x2, s), x2);
                                    }
                                    rg4Var = null;
                                } else {
                                    TLRPC.Document F0 = ug7Var2.F0();
                                    if (F0 != null && (x = kj4.x(F0.thumbs, a1, z3, null, true)) != null && x.location != null) {
                                        rg4Var = new rg4(qy5.c(x, F0), x);
                                    }
                                    rg4Var = null;
                                }
                                if (rg4Var == null) {
                                    lz7Var = lz7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = rg4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String s2 = kj4.s(null, photoSize);
                                    if (!TextUtils.isEmpty(s2)) {
                                        HashMap hashMap = this.D0;
                                        if (!hashMap.containsKey(s2)) {
                                            fileLoader.getClass();
                                            if (!kj4.L(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(s2, new oz7(ug7Var, photoSize, i));
                                                fileLoader.X(rg4Var.a, ug7Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    lz7Var = lz7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    lz7Var = lz7Var;
                    z = false;
                }
            }
        }
    }

    public final String M0(int i, ug7 ug7Var) {
        String j;
        if (i == 0 && ug7Var != null && v08.f(this.currentAccount)) {
            TLRPC.Message message = ug7Var.k;
            v08 v08Var = this.r0;
            if (v08Var.k(message) != 0 && (j = v08Var.j(ug7Var.k)) != null && !"?".equals(j) && rmc.F0(j, null, null, false) != null) {
                return j;
            }
        }
        return null;
    }

    public final void M1(zw1 zw1Var, int i, ug7 ug7Var) {
        th4 N0 = N0(i, ug7Var, "open_post", null);
        rh4 rh4Var = N0.f;
        if (rh4Var != null) {
            zw1Var.Ob = new q01(rh4Var, new int[]{N0.d}, ug7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        zw1Var.Pb = N0;
    }

    public final th4 N0(int i, ug7 ug7Var, String str, String str2) {
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-ug7.B0(ug7Var.k)));
        long B0 = ug7.B0(ug7Var.k);
        long j = (M0 == null || M0.min) ? 0L : M0.access_hash;
        lz7[] lz7VarArr = this.b;
        Integer num = (Integer) lz7VarArr[i].e.get(O1(ug7Var.k));
        return new th4(B0, j, num != null ? num.intValue() : ug7Var.f1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (rh4) lz7VarArr[i].d.get(O1(ug7Var.k)), qh4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final c8 N1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(v18.p2);
        c8Var.setOnClickListener(new k36(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final LinearLayout O0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(cm.M(220.0f));
        linearLayout.setMinimumHeight(cm.M(64.0f));
        int themedColor = getThemedColor(j6c.z8);
        int themedColor2 = getThemedColor(j6c.y8);
        int themedColor3 = getThemedColor(j6c.C5);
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
            linearLayout2.addView(imageView, zdf.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(on6.M0(z ? 2131747911 : 2131747904, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, zdf.t(-2, -2, 1, 0, 3, 0, 0));
            float M = cm.M(i);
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
            linearLayout2.setOnClickListener(new d03(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, zdf.l(1.0f, 0, -1));
            i2++;
        }
    }

    public final int P0(int i) {
        lz7 lz7Var = this.b[i];
        kz7 kz7Var = lz7Var.g;
        int i2 = -1;
        if (kz7Var != null && kz7Var.getChildCount() != 0) {
            int round = Math.round(W0(i));
            for (int i3 = 0; i3 < lz7Var.g.getChildCount(); i3++) {
                View childAt = lz7Var.g.getChildAt(i3);
                lz7Var.g.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0 && childAt.getBottom() > cm.M(1.0f) + round && (i2 < 0 || U < i2)) {
                    i2 = U;
                }
            }
        }
        return i2;
    }

    public final void P1(th4 th4Var) {
        this.e0.b();
        String i = qh4.i(this.currentAccount);
        if (i != null) {
            qh4.e.postRunnable(new kh4(i, th4Var, (byte) 0));
        }
    }

    public final void Q1(int i) {
        rz7 n0 = n0(i);
        if (n0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        py7 py7Var = new py7(this, i, (byte) 1);
        if (n0.g || n0.h || !n0.c.isEmpty()) {
            return;
        }
        n0.g = true;
        TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
        tL_feed_getSponsoredMessages.for_you = n0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(n0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new tc((byte) 0), new tm7(n0, py7Var, (byte) 2));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final void R0() {
        if (ep7.s1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        ep7.s1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.z0 = true;
        this.A0 = this.Y.b > 0.5f;
        lz7[] lz7VarArr = this.b;
        g2(lz7VarArr[0]);
        g2(lz7VarArr[1]);
    }

    public final void R1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            lz7 lz7Var = this.b[i];
            sr7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = lz7Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof ug7) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    ug7 ug7Var = (ug7) obj;
                    ArrayList arrayList3 = (ArrayList) lz7Var.c.get(ug7Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = ug7Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            ug7 ug7Var2 = (ug7) obj2;
                            if (ug7Var2 != null && (message = ug7Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            TL_feed.FeedPosition feedPosition = lz7Var.G;
            TL_feed.FeedPosition feedPosition2 = lz7Var.H;
            messagesStorage.getClass();
            messagesStorage.a.b(new tj7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) feedPosition, (Object) feedPosition2, (byte) 23));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r0.equals(r4.e) == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int S0() {
        if (!this.Q) {
            jt1 jt1Var = this.x;
            int currentPosition = jt1Var != null ? jt1Var.getCurrentPosition() : 0;
            if (currentPosition == 0) {
                if (!this.f) {
                    if (Z0(this.b[0]) && !this.c.isEmpty()) {
                        HashSet hashSet = this.d;
                        if (!hashSet.isEmpty()) {
                        }
                    }
                    if (this.s0 && !this.t0) {
                        return 3;
                    }
                }
                return 1;
            }
            if (currentPosition == 1 && this.l0 == 0 && this.p0 && b2() == 2 && !this.m0.equals(this.n0)) {
                return 2;
            }
        }
        return 0;
    }

    public final void S1(int i) {
        lz7 lz7Var;
        kz7 kz7Var;
        if (i >= 0) {
            lz7[] lz7VarArr = this.b;
            if (i >= lz7VarArr.length || (kz7Var = (lz7Var = lz7VarArr[i]).g) == null) {
                return;
            }
            if (kz7Var.j3.K0() < 2) {
                lz7Var.g.E0(0);
                return;
            }
            this.b0[i] = null;
            f87 f87Var = lz7Var.h;
            if (f87Var == null) {
                kz7 kz7Var2 = lz7Var.g;
                f87Var = new f87(kz7Var2, kz7Var2.j3);
                lz7Var.h = f87Var;
                f87Var.h = new ny7(this);
                f87Var.i = new w14(this, (byte) 1);
            }
            f87Var.e(1);
            lz7Var.h.d(0, 0, false, false);
        }
    }

    public final void T0(int i, ug7 ug7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-ug7.B0(ug7Var.k)));
        if (TextUtils.isEmpty(dg2.K(M0, false))) {
            sb = null;
        } else {
            String K = dg2.K(getMessagesController().M0(Long.valueOf(-ug7.B0(ug7Var.k))), false);
            String k = y40.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = y40.l(k, "c/");
                l.append(-ug7.B0(ug7Var.k));
                l.append("/");
                l.append(ug7Var.f1());
                sb = l.toString();
            } else {
                StringBuilder p = wz8.p(k, K, "/");
                p.append(ug7Var.f1());
                sb = p.toString();
            }
        }
        tva tvaVar = new tva(getParentActivity(), arrayList, null, dg2.V(M0), sb, false, this.resourceProvider);
        tvaVar.m2 = new lq((Object) this, i, (Object) ug7Var, (byte) 11);
        showDialog(tvaVar);
    }

    public final void T1(String str) {
        if (str.equals(this.U)) {
            return;
        }
        this.U = str;
        lz7[] lz7VarArr = this.b;
        lz7 lz7Var = lz7VarArr[2];
        qy7 qy7Var = this.V;
        if (qy7Var != null) {
            cm.r(qy7Var);
        }
        this.V = null;
        lz7Var.a.clear();
        lz7Var.b.clear();
        lz7Var.c.clear();
        lz7Var.d.clear();
        B0(2);
        lz7Var.e.clear();
        lz7Var.p = null;
        lz7Var.t = false;
        lz7Var.v = false;
        lz7Var.u = false;
        lz7Var.w = false;
        g2(lz7Var);
        byte b = 1;
        boolean z = this.Q && !TextUtils.isEmpty(this.U);
        if (this.R != z) {
            this.R = z;
            kz7 kz7Var = lz7VarArr[2].g;
            r0(this.x, !z);
            r0(kz7Var, z);
            if (z) {
                kz7Var.B0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new sy7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        qy7 qy7Var2 = new qy7(this, b);
        this.V = qy7Var2;
        cm.g3(qy7Var2, 500L);
    }

    public final int U0() {
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (z2bVar.getOccupyStatusBar() ? cm.m : 0);
    }

    public final float U1(int i) {
        kz7 kz7Var;
        View m;
        int M = cm.M(48.0f);
        if (i < 0 || i >= 2 || (kz7Var = this.b[i].g) == null || kz7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (kz7Var.j3.K0() > 0 || (m = kz7Var.j3.m(0)) == null || (kz7Var.Z1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, kz7Var.getPaddingTop() - m.getY()));
    }

    @Override // zmd
    public final void V() {
        int i = this.T;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final int V0(int i) {
        int M = cm.M((S0() != 0 ? 60 : 0) + 72) + this.K;
        return i == 2 ? Math.max(M, this.S) : M;
    }

    public final void V1(int i, ug7 ug7Var, boolean z) {
        P1(N0(i, ug7Var, z ? "feed.likePost" : "feed.dislikePost", null));
        if (z) {
            xv2.v(null, 2131747910, d51.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        h08.m(this.currentAccount, -ug7.B0(ug7Var.k), new ry7(this, (byte) 4), true);
        lz7 lz7Var = this.b[i];
        if (lz7Var.a.remove(ug7Var)) {
            lz7Var.c.remove(ug7Var);
            g2(lz7Var);
        }
        xv2.v(null, 2131747903, d51.b0(this), R.raw.news_thumb_down, 36);
    }

    public final float W0(int i) {
        return Math.max(U0(), ((cm.M(48.0f) + (U0() - cm.M(9.0f))) - cm.M(4.0f)) - U1(i));
    }

    public final void W1(boolean z, boolean z2) {
        lz7[] lz7VarArr;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.E0, -1);
            i2(true);
            ep7.e1().edit().putBoolean("news_expanded", z).apply();
            Y0();
            int i = 0;
            while (true) {
                lz7VarArr = this.b;
                if (i >= lz7VarArr.length) {
                    break;
                }
                hz7[] hz7VarArr = this.b0;
                if (z2) {
                    hz7 hz7Var = hz7VarArr[i];
                    if (hz7Var != null) {
                        hz7Var.d = false;
                    }
                } else {
                    hz7VarArr[i] = C0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.Z.values().iterator();
            while (it.hasNext()) {
                ((mz7) it.next()).a(f);
            }
            this.Y.a(f);
            if (ep7.s1(this.currentAccount).d4.getBoolean("news_pinch_done", false) || this.z0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                g2(lz7VarArr[i2]);
            }
        }
    }

    @Override // zmd
    public final View X() {
        return this.fragmentView;
    }

    public final int X0() {
        z2b z2bVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - cm.M(48.0f)) / 2) + ((z2bVar == null || !z2bVar.getOccupyStatusBar()) ? 0 : cm.m);
    }

    public final void X1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof iv6) {
                    ((iv6) eVar).I.a(z, true);
                }
            }
        }
    }

    public final void Y0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void Y1(boolean z) {
        if (this.Q == z) {
            return;
        }
        this.Q = z;
        if (!z) {
            T1("");
        }
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, z ? 1.0f : 0.0f);
        this.J = ofFloat;
        ofFloat.addUpdateListener(new sy7(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(i83.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    public final void Z1(cg4 cg4Var) {
        final qz7 ad = cg4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final y56 L = y56.L(this, cg4Var);
                y56 M = L.M();
                c8 c8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, on6.M0(2131753742, null), new aq1(L, b), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = l21.x(parse, null, null, l21.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: yy7
                        public final /* synthetic */ pz7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            qz7 qz7Var = ad;
                            y56 y56Var = L;
                            pz7 pz7Var = this.b;
                            switch (b2) {
                                case 0:
                                    y56Var.v();
                                    pz7Var.H1(qz7Var);
                                    break;
                                default:
                                    pz7Var.u1(y56Var, qz7Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        bn textView = c8Var2.getTextView();
                        textView.setMaxWidth(cm.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new u0(this, ad, (byte) 5));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new zy7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b2 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new zy7(this, ad, b2), false);
                }
                L.b(R.drawable.msg_channel, on6.M0(2131744772, null), new t20(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, on6.M0(2131751726, null), new zy7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, on6.M0(2131754939, null), new qy7(this, (byte) 4), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, on6.M0(2131745834, null), new Runnable(this) { // from class: yy7
                        public final /* synthetic */ pz7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            qz7 qz7Var = ad;
                            y56 y56Var = L;
                            pz7 pz7Var = this.b;
                            switch (b22) {
                                case 0:
                                    y56Var.v();
                                    pz7Var.H1(qz7Var);
                                    break;
                                default:
                                    pz7Var.u1(y56Var, qz7Var);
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
                int M2 = cm.M(16.0f) + cm.M(8.0f) + (cm.M(48.0f) * (tL_sponsoredMessage.can_report ? (byte) 4 : (byte) 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int U0 = U0() + iArr[1];
                int M3 = cm.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.K;
                int height = (this.fragmentView.getRootView().getHeight() - U0) - M3;
                int width = cg4Var.getWidth();
                int height2 = cg4Var.getHeight();
                float M4 = width - cm.M(16.0f);
                float f = width;
                float x = ny6.x((height - M2) - cm.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = cm.M(22.0f) / x;
                Y0();
                L.Z(new iz7(M5, x, getThemedColor(j6c.X5)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = x;
                L.a0 = true;
                L.W = U0;
                L.X = M3;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - x) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void a2() {
        z2b z2bVar;
        View backButton;
        kz7 kz7Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (z2bVar = this.simpleActionBar) == null || (backButton = z2bVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        pr5 pr5Var = this.C0;
        if (pr5Var != null) {
            pr5Var.f(true);
        }
        pr5 pr5Var2 = new pr5(getParentActivity(), 1);
        pr5Var2.r(true);
        pr5Var2.d = 3500L;
        pr5Var2.a0 = true;
        pr5Var2.e = true;
        pr5Var2.s(12.0f);
        pr5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
        pr5Var2.w(14.0f);
        pr5Var2.j1 = cm.O(16.0f);
        pr5Var2.H = cm.O(7.0f);
        pr5Var2.I = cm.O(6.0f);
        pr5Var2.k1 = cm.O(2.5f);
        pr5Var2.l1 = cm.O(4.0f);
        this.C0 = pr5Var2;
        pr5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, cm.M(8.0f), 0);
        jt1 jt1Var = this.x;
        lz7 lz7Var = this.b[jt1Var != null ? jt1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (kz7Var = lz7Var.g) == null) {
            pr5Var2.l(getBaseSimpleGlass().c, null);
        } else {
            pr5Var2.Y0 = kz7Var;
            pr5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131747888, null));
        spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) on6.M0(2131747887, null));
        pr5Var2.v(spannableStringBuilder);
        pr5Var2.u0 = new dq7(this, pr5Var2, (byte) 19);
        ((FrameLayout) this.fragmentView).addView(pr5Var2, zdf.e(-1, v18.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        pr5Var2.q(0.0f, scaleX - pr5Var2.getPaddingLeft());
        pr5Var2.setTranslationY((height - cm.O(1.67f)) + cm.M(4.0f));
        pr5Var2.x();
    }

    public final nn0 b1(boolean z) {
        nn0 nn0Var = new nn0(this.resourceProvider);
        nn0Var.e = new tr7((byte) 5);
        nn0Var.d(285212672, 117440511);
        nn0Var.c(TLObject.FLAG_29, 301989887);
        nn0Var.b(TLObject.FLAG_29, 83886079);
        float O = cm.O(z ? 1.75f : 2.667f);
        float O2 = cm.O(z ? 0.6f : 0.85f);
        nn0Var.n = O;
        nn0Var.r = O2;
        float O3 = cm.O(0.4f);
        float O4 = cm.O(0.4f);
        nn0Var.f = O3;
        nn0Var.h = O4;
        return nn0Var;
    }

    public final int b2() {
        byte b = this.l0;
        if (b != 0) {
            return b;
        }
        if (ep7.s1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) || h08.b(this.currentAccount) <= 0) {
            return (ep7.s1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || h08.d(this.currentAccount).isEmpty()) ? 0 : 2;
        }
        return 1;
    }

    public final HashSet c2() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof ug7) {
                long B0 = ug7.B0(((ug7) obj).k);
                if (hashSet2.add(Long.valueOf(B0)) && h08.h(this.currentAccount, B0)) {
                    hashSet.add(Long.valueOf(B0));
                }
            }
        }
        return hashSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.R = false;
        this.Q = false;
        this.U = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 11));
        f3b C = this.simpleActionBar.C();
        this.W = C;
        byte b2 = 1;
        this.P = C.a(1, this.X ? R.drawable.news_compact : R.drawable.news_expanded);
        i2(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(on6.M0(2131747898, null));
        la6 la6Var = new la6((byte) 6, context, this);
        ny7 ny7Var = new ny7(this);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(la6Var, ny7Var);
        int i = j6c.X5;
        m7c.h(i, getResourceProvider(), la6Var);
        this.fragmentView = la6Var;
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        jt1 jt1Var = new jt1((byte) 4, context, this);
        this.x = jt1Var;
        jt1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new ap0((byte) 3, context, this));
        la6Var.addView(this.x, zdf.e(-1, -1, v18.D1));
        lz7[] lz7VarArr = this.b;
        lz7VarArr[2].g = J0(context, 2);
        lz7VarArr[2].g.setAlpha(0.0f);
        lz7VarArr[2].g.setVisibility(8);
        la6Var.addView(lz7VarArr[2].g, zdf.c(-1.0f, -1));
        zh0 baseSimpleGlass = getBaseSimpleGlass();
        jt1 jt1Var2 = this.x;
        z2b z2bVar = this.simpleActionBar;
        f6c f6cVar = this.resourceProvider;
        baseSimpleGlass.n = la6Var;
        baseSimpleGlass.o = jt1Var2;
        baseSimpleGlass.a.c(jt1Var2);
        baseSimpleGlass.l(la6Var, z2bVar, f6cVar);
        this.simpleActionBar.setButtonsGlassColorProvider(b1(false));
        getBaseSimpleGlass().p = new yh0(this, la6Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        fz7 fz7Var = new fz7(this, context);
        this.O = fz7Var;
        fz7Var.setImportantForAccessibility(2);
        la6Var.addView(this.O, la6Var.indexOfChild(this.simpleActionBar), zdf.e(-1, 0, 48));
        oo3 oo3Var = new oo3(context, this.resourceProvider, b2);
        oo3Var.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        oo3Var.setPivotX(0.0f);
        oo3Var.setPivotY(0.0f);
        String M0 = on6.M0(2131745440, null);
        n7 n7Var = oo3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(on6.M0(2131745440, null));
        hn0 c = getBaseSimpleGlass().c.c(oo3Var, null, false);
        c.q(b1(false));
        oo3Var.setupBlurredBackground(c);
        oo3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new qu0(this, (byte) 15));
        oo3Var.setCloseButtonOnClickListener(new qy7(this, b));
        oo3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new xr6(this, (byte) 5));
        this.H = oo3Var;
        la6Var.addView(oo3Var, la6Var.indexOfChild(this.O), zdf.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        dz7 dz7Var = new dz7(context, this.resourceProvider);
        hn0 c2 = getBaseSimpleGlass().c.c(dz7Var, null, false);
        c2.q(b1(true));
        c2.s(cm.M(18.0f));
        c2.r(cm.M(6.666f));
        dz7Var.setBlurredBackground(c2);
        dz7Var.setPadding(0, cm.M(7.0f), 0, cm.M(7.0f));
        dz7Var.setDelegate(new br4((Object) this, (byte) 21));
        dz7Var.a(0, 0, on6.M0(2131747913, null));
        dz7Var.a(1, 1, on6.M0(2131754355, null));
        dz7Var.J.setItemAnimator(null);
        dz7Var.M.f();
        dz7Var.j(1.0f, 0);
        this.y = dz7Var;
        this.simpleActionBar.addView(dz7Var, zdf.e(-2, -2, 1));
        jn0 jn0Var = this.H0;
        if (jn0Var == null) {
            y95 y95Var = new y95();
            this.a = y95Var;
            y95Var.a(getThemedColor(i));
            jn0 jn0Var2 = new jn0(y95Var, y95Var, y95Var);
            this.H0 = jn0Var2;
            jn0Var = jn0Var2;
        }
        d79 d79Var = new d79(context);
        this.L = d79Var;
        hn0 c3 = jn0Var.c(d79Var, new an0(i, this.resourceProvider), false);
        c3.r(cm.M(8.0f));
        c3.s(cm.M(22.0f));
        this.L.setBackground(c3);
        nkf.b(this.L, 0.02f, 1.2f);
        f71 f71Var = new f71(this.resourceProvider, context, true);
        this.M = f71Var;
        f71Var.setUseWrapContent(true);
        this.M.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(on6.M0(2131747899, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, zdf.e(-2, -1, 17));
        this.L.setOnClickListener(new oy7(this, b));
        la6Var.addView(this.L, zdf.e(-2, 60, 81));
        this.N = null;
        h2(false);
        z1();
        setBulletinDelegate(new iz(this, (byte) 14));
        int currentPosition = this.x.getCurrentPosition();
        int i2 = this.i0;
        if (currentPosition != i2) {
            this.j0 = true;
            this.x.setPosition(i2);
            this.j0 = false;
        }
        return la6Var;
    }

    @Override // org.telegram.ui.ActionBar.e, hv6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        if (!i1(z)) {
            lz7[] lz7VarArr = this.b;
            int length = lz7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    kz7 kz7Var = lz7VarArr[i].g;
                    if (wz8.B(kz7Var) && kz7Var.y3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        jt1 jt1Var = this.x;
                        if (jt1Var != null && this.simpleActionBar != null && !jt1Var.s()) {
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

    public final void d1() {
        wb wbVar = this.F0;
        if (wbVar == null || wbVar.getVisibility() != 0) {
            return;
        }
        this.F0.setVisibility(8);
        this.F0.setBackground(null);
        X1(true);
    }

    public final void d2(int i) {
        kz7 kz7Var;
        if (this.h || this.Q) {
            return;
        }
        if (i == 0 || i == 1) {
            jt1 jt1Var = this.x;
            if (jt1Var == null || jt1Var.getCurrentPosition() == i) {
                lz7 lz7Var = this.b[i];
                HashSet hashSet = lz7Var.f;
                if (hashSet.isEmpty() || (kz7Var = lz7Var.g) == null || kz7Var.getChildCount() == 0) {
                    return;
                }
                kz7 kz7Var2 = lz7Var.g;
                int round = Math.round(W0(i));
                int height = kz7Var2.getHeight() - kz7Var2.getPaddingBottom();
                View m = kz7Var2.j3.m(0);
                if (m == null || m.getTop() < round - cm.M(1.0f)) {
                    int i2 = -1;
                    if (kz7Var2.canScrollVertically(-1)) {
                        for (int i3 = 0; i3 < kz7Var2.getChildCount(); i3++) {
                            View childAt = kz7Var2.getChildAt(i3);
                            int U = RecyclerView.U(childAt);
                            if (U >= 0 && childAt.getTop() >= round - cm.M(1.0f) && childAt.getBottom() <= cm.M(1.0f) + height && (i2 < 0 || U < i2)) {
                                i2 = U;
                            }
                        }
                        if (i2 >= 0) {
                            HashSet hashSet2 = new HashSet();
                            for (int i4 = 0; i4 < i2; i4++) {
                                zqc G = kz7Var2.k3.G(i4);
                                if (G != null) {
                                    Object obj = G.H;
                                    if (obj instanceof ug7) {
                                        String O1 = O1(((ug7) obj).k);
                                        if (hashSet.contains(O1)) {
                                            hashSet2.add(O1);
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

    /* JADX WARN: Removed duplicated region for block: B:108:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0138  */
    @Override // r18
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        kz7 kz7Var;
        kz7 kz7Var2;
        TL_feed.FeedPosition feedPosition;
        if (i == v18.Q) {
            A1(1, true);
            return;
        }
        int i7 = v18.R;
        lz7[] lz7VarArr = this.b;
        if (i == i7) {
            g2(lz7VarArr[0]);
            g2(lz7VarArr[1]);
            w0();
            boolean z = h08.e(this.currentAccount).c;
            if (this.k0 || this.g0 || z == this.i0) {
                return;
            }
            this.i0 = z ? 1 : 0;
            jt1 jt1Var = this.x;
            if (jt1Var == null || jt1Var.getCurrentPosition() == z) {
                return;
            }
            this.j0 = true;
            this.x.setPosition(z ? 1 : 0);
            this.j0 = false;
            return;
        }
        if (i == v18.S) {
            TL_update.TL_updateReadFeed tL_updateReadFeed = (TL_update.TL_updateReadFeed) objArr[0];
            if (tL_updateReadFeed.filter_id != 0 || (feedPosition = tL_updateReadFeed.max_position) == null) {
                return;
            }
            lz7 lz7Var = lz7VarArr[1];
            if (g1(feedPosition, lz7Var.H)) {
                lz7Var.H = tL_updateReadFeed.max_position;
                sr7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new ln7((Object) messagesStorage, (Object) lz7Var.G, (Object) lz7Var.H, (byte) 6));
                j2(1, true);
                return;
            }
            return;
        }
        if (i == v18.r) {
            if (ep7.s1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b = h08.b(this.currentAccount);
            if (b != this.y0) {
                this.y0 = b;
                g2(lz7VarArr[1]);
            }
            y1();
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
        if (!dg2.V(M0) || dg2.r0(M0)) {
            return;
        }
        lz7 lz7Var2 = lz7VarArr[1];
        boolean z2 = lz7Var2.t;
        ArrayList arrayList = lz7Var2.a;
        if (!z2) {
            return;
        }
        if (lz7Var2.s && lz7Var2.x) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (kz7Var2 = lz7Var2.g) == null || kz7Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = lz7Var2.g.j3.K0();
            View m = i3 >= 0 ? lz7Var2.g.j3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - lz7Var2.g.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((ug7) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && q0(lz7Var2, message, 0)) {
                        i5++;
                        if (!isEmpty && lz7Var2.H == null) {
                            lz7Var2.f.add(O1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (kz7Var = lz7Var2.g) == null) {
                        g2(lz7Var2);
                    } else {
                        kz7Var.k3.O(false);
                        if (i3 >= 0) {
                            lz7Var2.g.j3.g1(i3 + size3, i4);
                        }
                        m2();
                        j2(1, true);
                    }
                    f2(lz7Var2);
                    R1(1);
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

    public final boolean e1(int i) {
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return false;
        }
        lz7 lz7Var = this.b[i];
        if ((i != 2 && !lz7Var.B) || !lz7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !lz7Var.x) {
            return lz7Var.s || !lz7Var.t;
        }
        return false;
    }

    public final void e2(int i) {
        lz7 lz7Var;
        kz7 kz7Var;
        v08 v08Var;
        if (i != 0 || !v08.f(this.currentAccount) || (kz7Var = (lz7Var = this.b[i]).g) == null || kz7Var.k3 == null) {
            return;
        }
        int K0 = kz7Var.j3.K0();
        int M0 = lz7Var.g.j3.M0();
        if (K0 >= 0) {
            int size = lz7Var.g.k3.H.size();
            while (true) {
                v08Var = this.r0;
                byte b = 1;
                if (K0 > M0 || K0 >= size) {
                    break;
                }
                zqc G = lz7Var.g.k3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof ug7) {
                        TLRPC.Message message = ((ug7) obj).k;
                        int i2 = v08Var.a;
                        if (v08.d(message) && v08.f(i2) && !v08Var.l) {
                            t08.b(i2).c(new q08(v08Var, message, b));
                        }
                    }
                }
                K0++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                zqc G2 = lz7Var.g.k3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof ug7) {
                        TLRPC.Message message2 = ((ug7) obj2).k;
                        int i5 = v08Var.a;
                        if (v08.d(message2) && v08.f(i5) && !v08Var.l) {
                            String g = v08.g(message2);
                            if (!v08Var.c.containsKey(g) && !v08Var.d.containsKey(g)) {
                                t08.b(i5).c(new q08(v08Var, message2, b2));
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final boolean f1() {
        if (this.Y.b()) {
            return true;
        }
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            if (((mz7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.a0.values().iterator();
        while (it2.hasNext()) {
            if (((mz7) it2.next()).b()) {
                return true;
            }
        }
        return false;
    }

    public final void g2(lz7 lz7Var) {
        kz7 kz7Var = lz7Var.g;
        if (kz7Var != null) {
            kz7Var.k3.O(true);
        }
        if (lz7Var.g == null || !v08.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            lz7[] lz7VarArr = this.b;
            if (i >= lz7VarArr.length) {
                i = -1;
                break;
            } else if (lz7VarArr[i] == lz7Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            lz7Var.g.post(new py7(this, i, b));
        }
    }

    public final boolean h1(int i, ug7 ug7Var) {
        mz7 mz7Var = (mz7) this.Z.get(K1(i, ug7Var));
        return (mz7Var != null ? mz7Var.b : this.Y.b) > 0.5f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        if (r12.L.getVisibility() != (r0 ? 0 : 8)) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h2(boolean z) {
        int V0;
        int S0;
        boolean z2 = S0() != 0;
        if (this.L != null) {
            Boolean bool = this.N;
            boolean z3 = bool == null || bool.booleanValue() != z2;
            if (!z3) {
                if (!z) {
                }
                this.L.setEnabled((z2 || this.f) ? false : true);
                this.M.setLoading(this.f);
                S0 = S0();
                if (S0 != 0) {
                    this.o0 = S0;
                }
                int i = this.o0;
                int size = (i != 2 ? this.m0 : i == 3 ? this.u0 : this.d).size();
                int i2 = this.o0;
                String M0 = on6.M0((i2 != 2 || i2 == 3) ? 2131747875 : 2131747899, null);
                this.M.i(M0, z, true);
                this.M.c(size, z);
                this.L.setContentDescription(M0 + ", " + size);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L.getLayoutParams();
                layoutParams.bottomMargin = cm.M(72.0f) + this.K;
                this.L.setLayoutParams(layoutParams);
            }
            this.N = Boolean.valueOf(z2);
            this.L.animate().cancel();
            if (z && z3) {
                d79 d79Var = this.L;
                if (z2) {
                    if (d79Var.getVisibility() != 0) {
                        this.L.setAlpha(0.0f);
                        this.L.setScaleX(0.7f);
                        this.L.setScaleY(0.7f);
                        this.L.setTranslationY(cm.M(10.0f));
                    }
                    this.L.setVisibility(0);
                    this.L.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(i83.h).withEndAction(null).start();
                } else {
                    d79Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(cm.M(10.0f)).setDuration(320L).setInterpolator(i83.h).withEndAction(new qy7(this, (byte) 18)).start();
                }
            } else {
                this.L.setAlpha(z2 ? 1.0f : 0.0f);
                this.L.setScaleX(z2 ? 1.0f : 0.7f);
                this.L.setScaleY(z2 ? 1.0f : 0.7f);
                this.L.setTranslationY(z2 ? 0.0f : cm.M(10.0f));
                this.L.setVisibility(z2 ? 0 : 8);
            }
            this.L.setEnabled((z2 || this.f) ? false : true);
            this.M.setLoading(this.f);
            S0 = S0();
            if (S0 != 0) {
            }
            int i3 = this.o0;
            int size2 = (i3 != 2 ? this.m0 : i3 == 3 ? this.u0 : this.d).size();
            int i22 = this.o0;
            String M02 = on6.M0((i22 != 2 || i22 == 3) ? 2131747875 : 2131747899, null);
            this.M.i(M02, z, true);
            this.M.c(size2, z);
            this.L.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.L.getLayoutParams();
            layoutParams2.bottomMargin = cm.M(72.0f) + this.K;
            this.L.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            lz7[] lz7VarArr = this.b;
            if (i4 >= lz7VarArr.length) {
                return;
            }
            lz7 lz7Var = lz7VarArr[i4];
            if (lz7Var.g != null && lz7Var.g.getPaddingBottom() != (V0 = V0(i4))) {
                kz7 kz7Var = lz7Var.g;
                kz7Var.setPadding(0, kz7Var.getPaddingTop(), 0, V0);
                ViewGroup viewGroup = lz7Var.p;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i4++;
        }
    }

    public final boolean i1(boolean z) {
        kz7 kz7Var;
        lz7 lz7Var;
        if (on6.a0 != z) {
            return false;
        }
        boolean z2 = this.R;
        lz7[] lz7VarArr = this.b;
        if (z2) {
            lz7Var = lz7VarArr[2];
        } else {
            jt1 jt1Var = this.x;
            if (jt1Var == null) {
                kz7Var = null;
                return wz8.B(kz7Var) && kz7Var.s3;
            }
            lz7Var = lz7VarArr[jt1Var.getCurrentPosition()];
        }
        kz7Var = lz7Var.g;
        if (wz8.B(kz7Var)) {
            return false;
        }
    }

    public final void i2(boolean z) {
        g3b g3bVar = this.P;
        if (g3bVar != null) {
            g3bVar.setContentDescription(on6.M0(this.X ? 2131747917 : 2131747914, null));
            ei9 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.w0 == null) {
                bi9 bi9Var = new bi9(R.raw.media_shrink, cm.M(24.0f), cm.M(24.0f));
                bi9Var.N(iconView);
                bi9Var.F(true);
                bi9Var.h = true;
                bi9Var.G(0);
                this.w0 = bi9Var;
                bi9 bi9Var2 = new bi9(R.raw.media_enlarge, cm.M(24.0f), cm.M(24.0f));
                bi9Var2.N(iconView);
                bi9Var2.F(true);
                bi9Var2.h = true;
                bi9Var2.G(0);
                this.x0 = bi9Var2;
            }
            bi9 bi9Var3 = this.X ? this.x0 : this.w0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                bi9Var3.stop();
                bi9Var3.J(bi9Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(bi9Var3);
            } else {
                this.w0.I(0);
                this.x0.I(0);
                iconView.setImageDrawable(bi9Var3);
                bi9Var3.start();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j1(kz7 kz7Var) {
        this.q0 = null;
        if (this.b[1].g != kz7Var) {
            return;
        }
        kz7Var.k3.O(false);
        kz7Var.B0(0);
        kz7Var.setTranslationY(cm.M(12.0f));
        kz7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(i83.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j2(int i, boolean z) {
        String str;
        boolean z2;
        Boolean bool;
        int P0;
        int P02;
        if (i != 0 && i != 1) {
            return;
        }
        lz7 lz7Var = this.b[i];
        nz7 nz7Var = lz7Var.k;
        HashSet hashSet = lz7Var.f;
        if (nz7Var == null) {
            return;
        }
        if (!this.Q) {
            if (i == 0) {
                if (!hashSet.isEmpty() && lz7Var.g != null && (P02 = P0(0)) > 0) {
                    int i2 = 0;
                    for (int i3 = 0; i3 < P02; i3++) {
                        zqc G = lz7Var.g.k3.G(i3);
                        if (G != null) {
                            Object obj = G.H;
                            if ((obj instanceof ug7) && hashSet.contains(O1(((ug7) obj).k))) {
                                i2++;
                            }
                        }
                    }
                    if (i2 > 0) {
                        str = on6.M0(2131747906, null);
                    }
                }
            } else if (lz7Var.E) {
                str = on6.M0(2131747906, null);
            } else if (lz7Var.g != null && (P0 = P0(1)) > 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < P0; i5++) {
                    zqc G2 = lz7Var.g.k3.G(i5);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof ug7) {
                            TLRPC.Message message = ((ug7) obj2).k;
                            if (lz7Var.H != null) {
                                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                                feedPosition.date = message.date;
                                feedPosition.id = message.id;
                                if (!g1(feedPosition, lz7Var.H)) {
                                }
                                i4++;
                            } else {
                                if (!hashSet.contains(O1(message))) {
                                }
                                i4++;
                            }
                        }
                    }
                }
                if (i4 > 0) {
                    str = on6.a0(null, null, 2131747905, Integer.valueOf(i4));
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = lz7Var.n;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    lz7Var.n.setText(str);
                    nz7 nz7Var2 = lz7Var.k;
                    if (nz7Var2.isInLayout()) {
                        nz7Var2.post(new vf7(nz7Var2, (byte) 15));
                    }
                }
                lz7Var.k.setContentDescription(str);
            }
            bool = lz7Var.o;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            lz7Var.o = Boolean.valueOf(z2);
            lz7Var.k.animate().cancel();
            nz7 nz7Var3 = lz7Var.k;
            if (z) {
                nz7Var3.setAlpha(z2 ? 1.0f : 0.0f);
                lz7Var.k.setScaleX(z2 ? 1.0f : 0.7f);
                lz7Var.k.setScaleY(z2 ? 1.0f : 0.7f);
                lz7Var.k.setTranslationY(z2 ? 0.0f : -cm.M(10.0f));
                lz7Var.k.setVisibility(z2 ? 0 : 4);
                return;
            }
            if (!z2) {
                nz7Var3.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-cm.M(10.0f)).setDuration(320L).setInterpolator(i83.h).withEndAction(new vf7(lz7Var, (byte) 17)).start();
                return;
            }
            if (nz7Var3.getVisibility() != 0) {
                lz7Var.k.setAlpha(0.0f);
                lz7Var.k.setScaleX(0.7f);
                lz7Var.k.setScaleY(0.7f);
                lz7Var.k.setTranslationY(-cm.M(10.0f));
            }
            lz7Var.k.setVisibility(0);
            lz7Var.k.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(i83.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = lz7Var.o;
        if (bool == null) {
        }
        lz7Var.o = Boolean.valueOf(z2);
        lz7Var.k.animate().cancel();
        nz7 nz7Var32 = lz7Var.k;
        if (z) {
        }
    }

    @Override // hv6
    public final ca5 k() {
        return getBaseSimpleGlass().e();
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
    public final void k1(int i, lz7 lz7Var, Context context, ArrayList arrayList) {
        boolean z;
        gh4 gh4Var;
        gh4 gh4Var2;
        gh4 gh4Var3;
        gh4 gh4Var4;
        int i2;
        HashSet hashSet;
        boolean z2;
        HashSet hashSet2;
        int i3;
        boolean z3;
        gh4 gh4Var5;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.U)) {
            return;
        }
        rz7 n0 = n0(i);
        boolean z4 = n0 != null;
        HashMap hashMap = new HashMap();
        if (n0 != null) {
            ArrayList arrayList2 = n0.d;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                qz7 qz7Var = (qz7) obj;
                if (!qz7Var.j && (str = qz7Var.i) != null) {
                    hashMap.put(str, qz7Var);
                }
            }
        }
        bg4 bg4Var = new bg4();
        bg4Var.a = z4;
        bg4Var.c = w1e.a[0];
        bg4Var.d = false;
        bg4Var.b = (byte) 4;
        boolean z5 = a1(lz7Var) && !e1(i);
        if (i == 1 && z5) {
            int b2 = b2();
            if (b2 == 0) {
                z = z4;
                gh4Var = null;
            } else {
                if (b2 == 1) {
                    gh4Var = new gh4("news_sources", "archive");
                    int max = Math.max(1, h08.b(this.currentAccount));
                    gh4Var.c = on6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    ch4 ch4Var = new ch4(new qy7(this, (byte) 15), on6.M0(2131747873, null), true);
                    ArrayList arrayList3 = gh4Var.l;
                    arrayList3.add(ch4Var);
                    arrayList3.add(new ch4(new qy7(this, (byte) 16), on6.M0(2131747874, null), false));
                    z = z4;
                } else {
                    gh4Var = new gh4("news_sources", "folders");
                    gh4Var.c = on6.M0(2131747876, null);
                    ArrayList d = h08.d(this.currentAccount);
                    boolean z6 = this.p0;
                    HashSet hashSet3 = this.m0;
                    if (!z6) {
                        this.p0 = true;
                        hashSet3.clear();
                        if (ep7.s1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(h08.e(this.currentAccount).b));
                        }
                        HashSet hashSet4 = this.n0;
                        hashSet4.clear();
                        hashSet4.addAll(hashSet3);
                    }
                    int size2 = d.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = d.get(i5);
                        i5++;
                        ko7 ko7Var = (ko7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        gh4Var.i.add(new eh4(ko7Var.b, String.valueOf(ko7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(ko7Var.a))) {
                            gh4Var.j.add(String.valueOf(ko7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    gh4Var.k = new ry7(this, (byte) 5);
                }
                if (this.l0 != 0) {
                    gh4Var.m = new qy7(this, (byte) 17);
                }
            }
        } else {
            z = z4;
            gh4Var = null;
        }
        if (gh4Var != null) {
            arrayList.add(fh4.i(gh4Var));
        }
        if (!z5 || i == 2 || (ep7.s1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.z0)) {
            gh4Var2 = null;
        } else {
            boolean z8 = this.z0 ? this.A0 : this.Y.b > 0.5f;
            gh4Var2 = new gh4("news_pinch", "hint");
            gh4Var2.c = on6.M0(z8 ? 2131747902 : 2131747901, null);
            gh4Var2.g = "pinch";
            gh4Var2.f = Boolean.valueOf(!z8);
            gh4Var2.e = new bz7(this, z8);
            gh4Var2.h = new qy7(this, (byte) 8);
            if (this.z0) {
                gh4Var2.m = new qy7(this, (byte) 10);
            }
        }
        if (gh4Var2 != null && this.B0 < 0) {
            this.B0 = this.X ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(h08.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!ep7.s1(this.currentAccount).d4.getBoolean("news_tr_answered", false) || this.t0) && (this.t0 || getUserConfig().p()))) {
            gh4Var4 = new gh4("news_translate", !this.s0 ? "ask" : "languages");
            if (this.s0) {
                gh4Var3 = gh4Var2;
                gh4Var4.c = on6.M0(2131747867, null);
                o0(gh4Var4, this.currentAccount, this.u0);
                gh4Var4.k = new ry7(this, (byte) 3);
            } else {
                String l = v08.l(this.currentAccount);
                String A0 = rmc.A0(rmc.F0(l, null, null, true));
                if (A0 != null) {
                    l = A0;
                }
                gh4Var4.c = on6.a0(null, null, 2131747869, l);
                gh4Var3 = gh4Var2;
                ch4 ch4Var2 = new ch4(new qy7(this, (byte) 11), on6.M0(2131747866, null), true);
                ArrayList arrayList5 = gh4Var4.l;
                arrayList5.add(ch4Var2);
                arrayList5.add(new ch4(new qy7(this, (byte) 12), on6.M0(2131747870, null), false));
            }
            if (this.t0) {
                gh4Var4.m = new qy7(this, (byte) 13);
            }
        } else {
            gh4Var3 = gh4Var2;
            gh4Var4 = null;
        }
        ArrayList arrayList6 = lz7Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof ug7) {
                ug7 ug7Var = (ug7) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-ug7.B0(ug7Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (gh4Var3 != null && i7 == this.B0) {
                    arrayList.add(fh4.i(gh4Var3));
                    gh4Var3 = null;
                }
                if (gh4Var4 != null && i7 == 3) {
                    arrayList.add(fh4.i(gh4Var4));
                    gh4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.q0;
                    TLRPC.Message message = ug7Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(ug7.B0(message)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(ug7.B0(ug7Var.k));
                            hashSet2 = hashSet5;
                            z3 = z5;
                            gh4Var5 = gh4Var4;
                            Boolean valueOf2 = Boolean.valueOf(h08.h(this.currentAccount, ug7.B0(ug7Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            z3 = z5;
                            gh4Var5 = gh4Var4;
                        }
                    } else if (hashSet6.contains(Long.valueOf(ug7.B0(message)))) {
                        hashSet2 = hashSet5;
                        z3 = z5;
                        gh4Var5 = gh4Var4;
                    }
                    gh4Var4 = gh4Var5;
                }
                hashSet2 = hashSet5;
                z3 = z5;
                gh4Var5 = gh4Var4;
                ArrayList arrayList8 = (ArrayList) lz7Var.c.get(ug7Var);
                int i9 = mg4.b;
                zqc M = zqc.M(mg4.class);
                M.H = ug7Var;
                M.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                M.d = ug7Var.f1();
                M.C = ug7.B0(ug7Var.k);
                arrayList.add(M);
                i7++;
                qz7 qz7Var2 = (!z || hashMap.isEmpty()) ? null : (qz7) hashMap.get(O1(ug7Var.k));
                if (qz7Var2 != null) {
                    int i10 = yf4.b;
                    zqc M2 = zqc.M(yf4.class);
                    M2.H = qz7Var2;
                    M2.I = bg4Var;
                    M2.d = (int) (-(qz7Var2.a + 1000));
                    arrayList.add(M2);
                }
                gh4Var4 = gh4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList j = h08.j(arrayList9);
                    ry7 ry7Var = new ry7(this, (byte) 2);
                    int i11 = dg4.b;
                    zqc M3 = zqc.M(dg4.class);
                    M3.H = new eg4(j, this.d, ry7Var);
                    arrayList.add(M3);
                } else if (this.r) {
                    arrayList.add(zqc.e(-2, on6.M0(2131745655, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (e1(i)) {
            if (lz7Var.q == null) {
                js4 js4Var = new js4(context, this.resourceProvider);
                lz7Var.q = js4Var;
                js4Var.setViewType(39);
                z2 = false;
                lz7Var.q.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(zqc.r(lz7Var.q, z2));
        } else if ((i == 2 || (!lz7Var.x && lz7Var.B)) && (lz7Var.s || !lz7Var.t)) {
            arrayList.add(zqc.q(-10, 39));
        } else if (lz7Var.v) {
            ViewGroup viewGroup = lz7Var.p;
            if (viewGroup == null) {
                viewGroup = i == 2 ? I0(context) : H0(context, lz7Var.r);
                lz7Var.p = viewGroup;
            }
            arrayList.add(zqc.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !lz7Var.s && lz7Var.t) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((zqc) obj4).H instanceof ug7) {
                    }
                }
                ViewGroup viewGroup2 = lz7Var.p;
                if (viewGroup2 == null) {
                    viewGroup2 = H0(context, lz7Var.r);
                    lz7Var.p = viewGroup2;
                }
                zqc zqcVar = new zqc(-1);
                zqcVar.c = viewGroup2;
                zqcVar.A = -2;
                arrayList.add(zqcVar);
            }
            if (!lz7Var.s && lz7Var.t) {
                if (!arrayList.isEmpty()) {
                    i2 = lz7Var.u ? 2 : 2;
                }
                if (lz7Var.p == null) {
                    lz7Var.p = i == i2 ? I0(context) : H0(context, lz7Var.r);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(zqc.r(lz7Var.p, true));
                } else {
                    ((zqc) y40.g(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = lz7Var.p;
                    zqc zqcVar2 = new zqc(-1);
                    zqcVar2.c = viewGroup3;
                    zqcVar2.A = -2;
                    arrayList.add(zqcVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((zqc) y40.g(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((zqc) obj5).H;
                if (obj6 instanceof ug7) {
                    hashSet7.add(v08.g(((ug7) obj6).k));
                }
            }
            v08 v08Var = this.r0;
            HashSet hashSet8 = v08Var.e;
            ArrayList arrayList10 = v08Var.g;
            int i14 = v08Var.a;
            String l2 = v08.l(i14);
            ArrayList arrayList11 = v08Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                TLRPC.Message message2 = (TLRPC.Message) arrayList11.get(size6);
                if (!hashSet7.contains(v08.g(message2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(v08.a(message2, l2));
                    int i15 = v08Var.k;
                    String str2 = message2.message;
                    v08Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                v08Var.k = 0;
                vf7 vf7Var = v08Var.j;
                if (vf7Var != null) {
                    cm.r(vf7Var);
                    v08Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                r08 r08Var = (r08) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = r08Var.a;
                    hashSet = r08Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = r08Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(v08.g((TLRPC.Message) r08Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    r08Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(r08Var.d, true);
                }
            }
        }
    }

    public final void k2(int i) {
        FrameLayout frameLayout;
        if ((i == 0 || i == 1) && (frameLayout = this.b[i].j) != null) {
            frameLayout.setTranslationY(W0(i) - cm.M(4.0f));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d0, code lost:
    
        if (r2 >= r5.getPaddingTop()) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l1(int i, lz7 lz7Var, zqc zqcVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof cg4) {
            cg4 cg4Var = (cg4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = cg4Var.T;
            zf4 zf4Var = cg4Var.V;
            float f4 = zf4Var.i;
            zf4 zf4Var2 = cg4Var.W;
            float U1 = cm.U1(f4, zf4Var2.i, f3);
            float U12 = cm.U1(zf4Var.j, zf4Var2.j, f3);
            RectF rectF = cg4Var.y;
            rectF.set(U1 - cm.M(8.0f), U12 - cm.M(16.0f), U1 + cg4Var.e0 + cm.M(8.0f), U12 + cm.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && cg4Var.N.b != 4) {
                cg4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!cg4Var.a() || cg4Var.N.b != 3 || !cg4Var.k0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = zf4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        cg4.l(f3, rectF, zf4Var.e[i3], rectFArr[i3]);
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
                Z1(cg4Var);
                return;
            }
            if (i2 == 1) {
                bp5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            qz7 ad = cg4Var.getAd();
            if (ad != null) {
                H1(ad);
                return;
            }
            return;
        }
        Object obj = zqcVar.H;
        int i4 = -1;
        if (!(obj instanceof ug7)) {
            int i5 = zqcVar.d;
            if (i5 == -1) {
                A1(i, lz7Var.y);
                return;
            } else {
                if (i5 == -2) {
                    z1();
                    return;
                }
                return;
            }
        }
        ug7 ug7Var = (ug7) obj;
        tg4 tg4Var = view instanceof tg4 ? (tg4) view : null;
        if (tg4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            jg4 jg4Var = tg4Var.N;
            if (tg4Var.g0 >= 1.0f && jg4Var.getVisibility() == 0 && floatValue4 >= jg4Var.getTop() && floatValue4 <= jg4Var.getBottom()) {
                float scrollX = (floatValue3 + jg4Var.getScrollX()) - tg4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = tg4Var.J0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + tg4Var.K0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(tg4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = qh4.f((ug7) arrayList.get(i4));
            ug7 message = tg4Var.getMessage();
            th4 N0 = f5 != null ? N0(i, message, "open_media", f5) : null;
            ug7 ug7Var2 = (ug7) arrayList.get(0);
            PhotoViewer.q0().T1(null, this, null);
            if (!PhotoViewer.q0().n1(arrayList, i4, ug7.B0(ug7Var2.k), 0L, 0L, new cz7(this, i, message)) || N0 == null) {
                return;
            }
            y0(N0, true, null);
            return;
        }
        if (tg4Var != null && tg4Var.g0 > 0.5f && tg4Var.a0 && tg4Var.F0 > tg4Var.G0 && tg4Var.h0 < 1.0f) {
            if (tg4Var.getParent() instanceof View) {
                View view2 = (View) tg4Var.getParent();
                float showMoreBottom = tg4Var.getShowMoreBottom() + tg4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String K1 = K1(i, ug7Var);
            HashMap hashMap = this.a0;
            mz7 mz7Var = (mz7) hashMap.get(K1);
            if (mz7Var == null || mz7Var.b < 1.0f) {
                P1(N0(i, ug7Var, "expand", null));
            }
            if (mz7Var == null) {
                mz7Var = new mz7(this, 0.0f, 0.0f);
                hashMap.put(K1, mz7Var);
            }
            mz7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long B0 = ug7.B0(ug7Var.k);
        bundle.putLong(B0 < 0 ? "chat_id" : "user_id", Math.abs(B0));
        bundle.putInt("message_id", ug7Var.f1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            D0(i, ug7Var);
            zw1 zw1Var = new zw1(bundle);
            zw1Var.Hb = ug7Var;
            this.e0.b();
            M1(zw1Var, i, ug7Var);
            presentFragment(zw1Var);
        }
    }

    public final void l2(int i) {
        lz7 lz7Var;
        String str;
        lz7 lz7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        kz7 kz7Var = lz7Var2.g;
        int i2 = 0;
        while (kz7Var != null && i2 < kz7Var.getChildCount()) {
            View childAt = kz7Var.getChildAt(i2);
            if (childAt instanceof tg4) {
                tg4 tg4Var = (tg4) childAt;
                if (tg4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    ug7 message = tg4Var.getMessage();
                    float y = childAt.getY() + kz7Var.getTranslationY();
                    rh4 rh4Var = (rh4) lz7Var2.d.get(O1(message.k));
                    long B0 = ug7.B0(message.k);
                    Integer num = (Integer) lz7Var2.e.get(O1(message.k));
                    int intValue = num != null ? num.intValue() : message.f1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = kz7Var.getPaddingTop();
                    lz7Var = lz7Var2;
                    float height2 = kz7Var.getHeight() - Math.max(kz7Var.getPaddingBottom(), this.S);
                    if (rh4Var == null) {
                        rh4Var = I0;
                    }
                    ug7 message2 = tg4Var.getMessage();
                    if (h1(i, message2)) {
                        mz7 mz7Var = (mz7) this.a0.get(K1(i, message2));
                        str = (!tg4Var.a0 || tg4Var.F0 <= tg4Var.G0 || (mz7Var != null && mz7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    sh4 a = a8f.a(B0, intValue, j, y, height, paddingTop, height2, new rh4(rh4Var.a, rh4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    lz7Var2 = lz7Var;
                }
            }
            lz7Var = lz7Var2;
            i2++;
            lz7Var2 = lz7Var;
        }
        this.c0[i].a.d(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0319  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean m1(final int i, zqc zqcVar, View view) {
        final ug7 ug7Var;
        y56 y56Var;
        final int i2;
        boolean z;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final pz7 pz7Var = this;
        final byte b = 1;
        final byte b2 = 0;
        if (view instanceof cg4) {
            pz7Var.Z1((cg4) view);
        } else {
            Object obj = zqcVar.H;
            if (!(obj instanceof ug7) || !(view instanceof tg4)) {
                return Boolean.FALSE;
            }
            tg4 tg4Var = (tg4) view;
            final ug7 ug7Var2 = (ug7) obj;
            ArrayList arrayList = (ArrayList) zqcVar.I;
            mz7 mz7Var = (mz7) pz7Var.Z.get(K1(i, ug7Var2));
            if (mz7Var == null) {
                mz7Var = pz7Var.Y;
            }
            if (!mz7Var.b() && pz7Var.fragmentView != null) {
                boolean z2 = i != 1;
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(ug7Var2));
                }
                final ArrayList arrayList2 = arrayList;
                if (pz7Var.h1(i, ug7Var2)) {
                    final y56 K = y56.K(pz7Var, tg4Var);
                    if (z2) {
                        final byte b3 = 0;
                        Runnable runnable = new Runnable(pz7Var) { // from class: uy7
                            public final /* synthetic */ pz7 b;

                            {
                                this.b = pz7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                ug7 ug7Var3 = ug7Var2;
                                int i4 = i;
                                y56 y56Var2 = K;
                                pz7 pz7Var2 = this.b;
                                pz7Var2.getClass();
                                switch (b4) {
                                    case 0:
                                        y56Var2.v();
                                        pz7Var2.V1(i4, ug7Var3, true);
                                        break;
                                    default:
                                        y56Var2.B = true;
                                        y56Var2.v();
                                        pz7Var2.V1(i4, ug7Var3, false);
                                        break;
                                }
                            }
                        };
                        final byte b4 = 1;
                        pz7Var = this;
                        Runnable runnable2 = new Runnable(pz7Var) { // from class: uy7
                            public final /* synthetic */ pz7 b;

                            {
                                this.b = pz7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                ug7 ug7Var3 = ug7Var2;
                                int i4 = i;
                                y56 y56Var2 = K;
                                pz7 pz7Var2 = this.b;
                                pz7Var2.getClass();
                                switch (b42) {
                                    case 0:
                                        y56Var2.v();
                                        pz7Var2.V1(i4, ug7Var3, true);
                                        break;
                                    default:
                                        y56Var2.B = true;
                                        y56Var2.v();
                                        pz7Var2.V1(i4, ug7Var3, false);
                                        break;
                                }
                            }
                        };
                        y56Var = K;
                        i2 = i;
                        ug7Var = ug7Var2;
                        y56Var.q(pz7Var.O0(22, runnable, runnable2));
                        y56Var.k();
                    } else {
                        ug7Var = ug7Var2;
                        y56Var = K;
                        i2 = i;
                    }
                    final String M0 = pz7Var.M0(i2, ug7Var);
                    if (M0 != null) {
                        boolean[] zArr = new boolean[1];
                        y56Var.b(R.drawable.msg_block2, on6.a0(null, null, zArr[0] ? 2131751316 : 2131751315, rmc.F0(M0, zArr, null, true)), new Runnable(pz7Var) { // from class: vy7
                            public final /* synthetic */ pz7 b;

                            {
                                this.b = pz7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b2;
                                String str2 = M0;
                                pz7 pz7Var2 = this.b;
                                switch (b5) {
                                    case 0:
                                        pz7Var2.L0(str2);
                                        break;
                                    default:
                                        pz7Var2.L0(str2);
                                        break;
                                }
                            }
                        }, false);
                        y56Var.H();
                    }
                    final byte b5 = 0;
                    y56Var.b(R.drawable.msg_share, on6.M0(2131745057, null), new Runnable(pz7Var) { // from class: wy7
                        public final /* synthetic */ pz7 b;

                        {
                            this.b = pz7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b5) {
                                case 0:
                                    this.b.T0(i2, ug7Var, arrayList2);
                                    break;
                                default:
                                    this.b.T0(i2, ug7Var, arrayList2);
                                    break;
                            }
                        }
                    }, false);
                    int[] iArr = new int[2];
                    pz7Var.fragmentView.getLocationInWindow(iArr);
                    int U0 = pz7Var.U0() + iArr[1];
                    int M = cm.M(72.0f) + ((pz7Var.fragmentView.getRootView().getHeight() - iArr[1]) - pz7Var.fragmentView.getHeight()) + pz7Var.K;
                    float M2 = (r2 - cm.M(16.0f)) / tg4Var.getWidth();
                    float M3 = cm.M(22.0f) / M2;
                    y56Var.Z(new iz7(M3, M2, pz7Var.getThemedColor(j6c.X5)));
                    y56Var.C = cm.M(22.0f);
                    z = true;
                    y56Var.y = true;
                    y56Var.z = true;
                    y56Var.D = 0.5f;
                    y56Var.l = (int) M3;
                    y56Var.k = 0;
                    y56Var.u = true;
                    y56Var.v = true;
                    y56Var.S = true;
                    y56Var.b0 = M2;
                    y56Var.c0 = true;
                    y56Var.a0 = true;
                    y56Var.W = U0;
                    y56Var.X = M;
                    y56Var.o0 = true;
                    y56Var.g0 = true;
                    y56Var.c0();
                } else if (pz7Var.getParentActivity() != null) {
                    Point point = cm.q;
                    if (point.x <= point.y) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", -ug7.B0(ug7Var2.k));
                        bundle2.putInt("message_id", ug7Var2.f1());
                        if (pz7Var.getMessagesController().C(bundle2, pz7Var, null, null)) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, pz7Var.resourceProvider, pz7Var.getParentActivity());
                            if (z2) {
                                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(pz7Var.O0(12, new Runnable(pz7Var) { // from class: az7
                                    public final /* synthetic */ pz7 b;

                                    {
                                        this.b = pz7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b2;
                                        ug7 ug7Var3 = ug7Var2;
                                        int i4 = i;
                                        pz7 pz7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                pz7Var2.finishPreviewFragment();
                                                pz7Var2.V1(i4, ug7Var3, true);
                                                break;
                                            default:
                                                pz7Var2.finishPreviewFragment();
                                                pz7Var2.V1(i4, ug7Var3, false);
                                                break;
                                        }
                                    }
                                }, new Runnable(pz7Var) { // from class: az7
                                    public final /* synthetic */ pz7 b;

                                    {
                                        this.b = pz7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b;
                                        ug7 ug7Var3 = ug7Var2;
                                        int i4 = i;
                                        pz7 pz7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                pz7Var2.finishPreviewFragment();
                                                pz7Var2.V1(i4, ug7Var3, true);
                                                break;
                                            default:
                                                pz7Var2.finishPreviewFragment();
                                                pz7Var2.V1(i4, ug7Var3, false);
                                                break;
                                        }
                                    }
                                }), zdf.o(-1, 64));
                                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(pz7Var.getParentActivity(), pz7Var.resourceProvider), zdf.o(-1, 8));
                            }
                            final String M02 = pz7Var.M0(i, ug7Var2);
                            if (M02 != null) {
                                boolean z3 = !z2;
                                boolean[] zArr2 = new boolean[1];
                                String a0 = on6.a0(null, null, zArr2[0] ? 2131751316 : 2131751315, rmc.F0(M02, zArr2, null, true));
                                Runnable runnable3 = new Runnable(pz7Var) { // from class: vy7
                                    public final /* synthetic */ pz7 b;

                                    {
                                        this.b = pz7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b;
                                        String str2 = M02;
                                        pz7 pz7Var2 = this.b;
                                        switch (b52) {
                                            case 0:
                                                pz7Var2.L0(str2);
                                                break;
                                            default:
                                                pz7Var2.L0(str2);
                                                break;
                                        }
                                    }
                                };
                                i3 = 2131745057;
                                bundle = bundle2;
                                str = null;
                                c8 N1 = N1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z3, false, R.drawable.msg_block2, a0, runnable3);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                N1.setMultiline(false);
                            } else {
                                bundle = bundle2;
                                str = null;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                i3 = 2131745057;
                            }
                            final byte b6 = 1;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            N1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z2 && M02 == null, true, R.drawable.msg_share, on6.M0(i3, str), new Runnable(this) { // from class: wy7
                                public final /* synthetic */ pz7 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (b6) {
                                        case 0:
                                            this.b.T0(i, ug7Var2, arrayList2);
                                            break;
                                        default:
                                            this.b.T0(i, ug7Var2, arrayList2);
                                            break;
                                    }
                                }
                            });
                            Y0();
                            View view2 = this.fragmentView;
                            if (view2 != null && view2.getWidth() != 0) {
                                if (this.F0 == null) {
                                    wb wbVar = new wb((byte) 22, getParentActivity(), this);
                                    this.F0 = wbVar;
                                    wbVar.setForeground(new ColorDrawable(lq2.o(getThemedColor(j6c.X5), 100)));
                                    this.F0.setImportantForAccessibility(2);
                                    this.F0.setOnClickListener(new oy7(this, (byte) 1));
                                    ((FrameLayout) this.fragmentView).addView(this.F0, zdf.c(-1.0f, -1));
                                }
                                int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                                int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                createBitmap.eraseColor(getThemedColor(j6c.X5));
                                Canvas canvas = new Canvas(createBitmap);
                                canvas.scale(0.11111111f, 0.11111111f);
                                this.F0.setVisibility(8);
                                this.fragmentView.draw(canvas);
                                Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / v18.J2));
                                this.F0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                                this.F0.setAlpha(0.0f);
                                this.F0.setVisibility(0);
                                this.F0.bringToFront();
                                X1(false);
                            }
                            D0(i, ug7Var2);
                            zw1 zw1Var = new zw1(bundle);
                            if (presentFragmentAsPreviewWithMenu(zw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                                zw1Var.pa = true;
                                z = true;
                            } else {
                                d1();
                                z = true;
                            }
                        }
                    }
                }
                if (view.getParent() instanceof kz7) {
                    kz7 kz7Var = (kz7) view.getParent();
                    kz7Var.G3 = z;
                    kz7Var.H3 = false;
                    kz7Var.I0();
                    if (kz7Var.getParent() != null) {
                        kz7Var.getParent().requestDisallowInterceptTouchEvent(z);
                    }
                }
                return Boolean.TRUE;
            }
        }
        z = true;
        if (view.getParent() instanceof kz7) {
        }
        return Boolean.TRUE;
    }

    public final void m2() {
        jt1 jt1Var;
        if (this.H == null || (jt1Var = this.x) == null) {
            return;
        }
        int currentPosition = jt1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float U1 = cm.U1(U1(currentPosition), U1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = cm.M(48.0f);
        float U0 = (U0() - cm.M(9.0f)) - U1;
        float X0 = X0();
        this.H.setTranslationY(cm.U1(U0, X0, this.I));
        this.x.setTranslationY((X0 - U0) * this.I);
        float U12 = cm.U1(1.0f - (U1 / M), 1.0f, this.I);
        this.H.setAlpha(U12);
        this.H.setVisibility(U12 > 0.0f ? 0 : 4);
        this.H.setBlurredBackgroundVisibility(this.I);
        this.H.setTranslationZ(this.I > 0.0f ? cm.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.I;
        dz7 dz7Var = this.y;
        if (dz7Var != null) {
            dz7Var.setAlpha(f2);
        }
        f3b f3bVar = this.W;
        if (f3bVar != null) {
            f3bVar.setAlpha(f2);
            this.W.setVisibility(f2 > 0.0f ? 0 : 4);
            z2b z2bVar = this.simpleActionBar;
            if (z2bVar != null) {
                z2bVar.setMenuPillAlpha(f2);
            }
        }
        z2b z2bVar2 = this.simpleActionBar;
        View backButton = z2bVar2 != null ? z2bVar2.getBackButton() : null;
        if (backButton != null) {
            backButton.setAlpha(f2);
            backButton.setVisibility(f2 > 0.0f ? 0 : 4);
            this.simpleActionBar.invalidate();
        }
        k2(0);
        k2(1);
    }

    public final rz7 n0(int i) {
        if (i < 0) {
            return null;
        }
        rz7[] rz7VarArr = this.v0;
        if (i >= rz7VarArr.length) {
            return null;
        }
        if (rz7VarArr[i] == null) {
            rz7VarArr[i] = new rz7(this.currentAccount, i == 0);
        }
        return rz7VarArr[i];
    }

    public final void n1() {
        int S0 = S0();
        byte b = 1;
        byte b2 = 2;
        if (S0 != 2) {
            if (S0 == 3) {
                t0(true);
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
            h2(true);
            TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
            tL_feed_setInterestCategories.category_ids.addAll(hashSet);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new ym7(this, tL_feed_setInterestCategories, b2)), this.classGuid);
            return;
        }
        if (this.l0 == 0) {
            if (this.q0 == null) {
                this.q0 = c2();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = h08.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((ko7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.m0);
            hashSet3.retainAll(hashSet2);
            h08.n(this.currentAccount, hashSet2, hashSet3);
            this.l0 = (byte) 2;
            g2(this.b[1]);
            h2(true);
            h08.l(this.currentAccount, new ry7(this, b));
        }
    }

    public final void o1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        lz7[] lz7VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(lz7VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        h08 e = h08.e(i);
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
        h2(false);
        g2(lz7VarArr[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.Q) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        F0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        aw5 aw5Var = this.parentLayout;
        if (aw5Var == null || !((ActionBarLayout) aw5Var).v()) {
            d1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, v18.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, v18.R);
        getNotificationCenter().b(this, v18.S);
        getNotificationCenter().b(this, v18.r);
        boolean z = h08.e(this.currentAccount).c;
        this.i0 = z ? 1 : 0;
        byte b2 = 3;
        if (!z || z) {
            pp4[] pp4VarArr = this.G0;
            if (pp4VarArr[z ? 1 : 0] == null) {
                lz7 lz7Var = this.b[z ? 1 : 0];
                if (!lz7Var.A && !lz7Var.B) {
                    int i2 = this.currentAccount;
                    pp4 pp4Var = new pp4();
                    sr7 a0 = sr7.a0(i2);
                    a0.a.b(new rh5((Object) a0, z ? 1 : 0, (Object) new is0(i2, pp4Var, b2), (byte) 16));
                    pp4VarArr[z ? 1 : 0] = pp4Var;
                }
            }
        }
        if (v08.f(this.currentAccount)) {
            Utilities.e.b(new ur3((byte) 20));
        }
        y1();
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new by0(i3, b2));
        while (true) {
            ph4[] ph4VarArr = this.c0;
            if (i >= ph4VarArr.length) {
                break;
            }
            ph4VarArr[i] = new ph4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        cm.g3(this.d0, 100L);
        String i4 = qh4.i(this.currentAccount);
        if (i4 != null) {
            qh4.e.postRunnable(new my2(i4, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.D0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((oz7) it.next()).b);
        }
        hashMap.clear();
        d1();
        this.h = true;
        cm.r(this.d0);
        ai4 ai4Var = this.e0;
        ai4Var.e &= ai4Var.d;
        ai4Var.b();
        for (ph4 ph4Var : this.c0) {
            ph4Var.a.b(false);
            ph4Var.a();
        }
        j7b j7bVar = this.Y.c;
        if (j7bVar != null) {
            j7bVar.d();
        }
        Iterator it2 = this.Z.values().iterator();
        while (it2.hasNext()) {
            j7b j7bVar2 = ((mz7) it2.next()).c;
            if (j7bVar2 != null) {
                j7bVar2.d();
            }
        }
        Iterator it3 = this.a0.values().iterator();
        while (it3.hasNext()) {
            j7b j7bVar3 = ((mz7) it3.next()).c;
            if (j7bVar3 != null) {
                j7bVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        qy7 qy7Var = this.V;
        if (qy7Var != null) {
            cm.r(qy7Var);
        }
        getNotificationCenter().n(this, v18.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, v18.R);
        getNotificationCenter().n(this, v18.S);
        getNotificationCenter().n(this, v18.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (lz7 lz7Var : this.b) {
            xy7 xy7Var = lz7Var.I;
            if (xy7Var != null) {
                cm.r(xy7Var);
                lz7Var.I.run();
            }
            lz7Var.g = null;
            lz7Var.h = null;
            lz7Var.i = null;
            lz7Var.j = null;
            lz7Var.k = null;
            lz7Var.l = null;
            lz7Var.m = null;
            lz7Var.n = null;
            lz7Var.o = null;
            lz7Var.p = null;
            lz7Var.q = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        jt1 jt1Var;
        super.onResume();
        aw5 aw5Var = this.parentLayout;
        if (aw5Var == null || !((ActionBarLayout) aw5Var).v()) {
            d1();
        }
        E0();
        if (!this.g0 || (jt1Var = this.x) == null) {
            return;
        }
        D1(jt1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            y95 y95Var = this.a;
            if (y95Var != null) {
                y95Var.a(getThemedColor(j6c.X5));
            }
            oo3 oo3Var = this.H;
            if (oo3Var != null) {
                oo3Var.updateColors();
            }
            getThemedColor(j6c.h6);
            for (int i = 0; i < 2; i++) {
                lz7 lz7Var = this.b[i];
                int i2 = j6c.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = lz7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = lz7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = lz7Var.l;
                if (linearLayout != null) {
                    int M = cm.M(19.0f);
                    int themedColor2 = getThemedColor(j6c.xi);
                    int p1 = j6c.p1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(j6c.g0(M, M, M, M, themedColor2, p1, p1));
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            d1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        wb wbVar = this.F0;
        if (wbVar == null || wbVar.getVisibility() != 0) {
            return;
        }
        wb wbVar2 = this.F0;
        if (z) {
            f = 1.0f - f;
        }
        wbVar2.setAlpha(f);
    }

    public final boolean p0(lz7 lz7Var, ug7 ug7Var, int i) {
        TLRPC.Message message = ug7Var.k;
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = ug7.B0(message) + ":" + message.id;
            HashSet hashSet = lz7Var.b;
            ArrayList arrayList = lz7Var.a;
            if (hashSet.add(str)) {
                byte b = 1;
                if (lz7Var == this.b[2]) {
                    ug7Var.R5(this.U, true);
                }
                HashMap hashMap = lz7Var.e;
                String O1 = O1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(O1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(O1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = ug7.B0(ug7Var.k);
                    long j = ug7Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = lz7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof ug7) {
                            ug7 ug7Var2 = (ug7) obj;
                            TLRPC.Message message2 = ug7Var2.k;
                            if (message2.grouped_id == j && ug7.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(ug7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = ny6.r(ug7Var2);
                                }
                                arrayList2.add(ug7Var);
                                Collections.sort(arrayList2, new ku7(b));
                                if (!TextUtils.isEmpty(ug7Var2.k.message) || TextUtils.isEmpty(ug7Var.k.message)) {
                                    ug7Var = ug7Var2;
                                } else {
                                    identityHashMap.remove(ug7Var2);
                                    arrayList.set(i2, ug7Var);
                                }
                                identityHashMap.put(ug7Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(ug7Var);
                    return true;
                }
                arrayList.add(i, ug7Var);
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
    public final void p1(TLObject tLObject, lz7 lz7Var, int i, String str, boolean z) {
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z2;
        kz7 kz7Var;
        ez7 ez7Var;
        kz7 kz7Var2;
        kz7 kz7Var3;
        ArrayList<TL_feed.FeedItem> arrayList;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            h08.a(this.currentAccount, h08.p((TL_feed.FeedMessages) tLObject));
        }
        lz7Var.s = false;
        ArrayList arrayList2 = lz7Var.a;
        if (lz7Var.w) {
            lz7Var.w = false;
            A1(i, true);
            return;
        }
        if (i == 2 && !str.equals(this.U)) {
            if (TextUtils.isEmpty(this.U) || this.V != null) {
                g2(lz7Var);
                return;
            } else {
                A1(i, true);
                return;
            }
        }
        boolean z3 = z || !lz7Var.t;
        lz7Var.t = true;
        lz7Var.x = false;
        if (z && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof TL_feed.TL_feedMessages))) {
            arrayList2.clear();
            lz7Var.b.clear();
            lz7Var.c.clear();
            lz7Var.d.clear();
            lz7Var.e.clear();
            lz7Var.p = null;
            lz7Var.r = Utilities.b.nextInt(3);
            lz7Var.G = null;
            lz7Var.u = false;
            lz7Var.J.clear();
            rz7 n0 = n0(i);
            if (n0 != null) {
                n0.d.clear();
            }
        }
        if (tLObject instanceof TL_feed.ForYouFeed) {
            TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
            Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
            A0(forYouFeed.users, forYouFeed.chats);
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
                    x0(lz7Var, Collections.singletonList(tL_feedItemMessage.message), new rh4(valueOf, i6, "preview"));
                    if (q0(lz7Var, tL_feedItemMessage.message, -1)) {
                        i3++;
                    }
                } else if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                    ArrayList<TLRPC.Message> arrayList4 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                    if (arrayList4 != null) {
                        i6++;
                        x0(lz7Var, arrayList4, new rh4(valueOf, i6, "preview"));
                    }
                    TLRPC.Message I1 = I1(arrayList4);
                    if (q0(lz7Var, I1, -1)) {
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
                            if (message2 != I1) {
                                q0(lz7Var, message2, -1);
                            }
                            arrayList3 = arrayList5;
                            arrayList4 = arrayList6;
                        }
                    }
                } else {
                    arrayList = arrayList3;
                    if ((feedItem2 instanceof TL_feed.TL_feedItemInterestCategories) && i == 0 && !this.s && !Z0(lz7Var)) {
                        arrayList2.add(feedItem2);
                    }
                    arrayList3 = arrayList;
                }
                arrayList = arrayList3;
                arrayList3 = arrayList;
            }
        } else if (tLObject instanceof TL_feed.TL_feedMessages) {
            TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
            A0(tL_feedMessages.users, tL_feedMessages.chats);
            TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
            if (feedPosition != null && g1(feedPosition, lz7Var.H)) {
                lz7Var.H = tL_feedMessages.read_max_position;
            }
            i2 = tL_feedMessages.messages.size();
            ArrayList<TLRPC.Message> arrayList7 = tL_feedMessages.messages;
            int size3 = arrayList7.size();
            int i8 = 0;
            i3 = 0;
            while (i8 < size3) {
                TLRPC.Message message3 = arrayList7.get(i8);
                i8++;
                if (q0(lz7Var, message3, -1)) {
                    i3++;
                }
            }
            TL_feed.FeedPosition feedPosition2 = tL_feedMessages.min_position;
            if (feedPosition2 != null) {
                lz7Var.G = feedPosition2;
            } else if (!tL_feedMessages.messages.isEmpty()) {
                TLRPC.Message message4 = (TLRPC.Message) y40.g(1, tL_feedMessages.messages);
                TL_feed.FeedPosition feedPosition3 = new TL_feed.FeedPosition();
                lz7Var.G = feedPosition3;
                feedPosition3.date = message4.date;
                feedPosition3.peer = message4.peer_id;
                feedPosition3.id = message4.id;
            }
        } else {
            if (!(tLObject instanceof TL_feed.TL_feedMessagesNotModified)) {
                lz7Var.v = true;
            }
            i2 = 0;
            i3 = 0;
        }
        if (!lz7Var.v) {
            if (i != 2) {
                if (i == 0) {
                }
                lz7Var.u = r1;
                if (i != 0 || i == 1) {
                    R1(i);
                }
            }
            boolean z4 = true;
            lz7Var.u = z4;
            if (i != 0) {
            }
            R1(i);
        }
        boolean z5 = z3 & ((lz7Var.v || lz7Var.g == null) ? false : true);
        if (z5) {
            i4 = 0;
            lz7Var.g.k3.O(false);
        } else {
            i4 = 0;
            g2(lz7Var);
        }
        if (z && !lz7Var.v && (kz7Var3 = lz7Var.g) != null) {
            kz7Var3.B0(i4);
        }
        if (z5 && (kz7Var2 = lz7Var.g) != null) {
            kz7Var2.getViewTreeObserver().addOnPreDrawListener(new jb(kz7Var2, (byte) 6));
            kz7Var2.invalidate();
        }
        if (!z || (ez7Var = lz7Var.i) == null) {
            b = 0;
        } else {
            b = 0;
            ez7Var.setRefreshing(false);
        }
        if (i == 1 && (kz7Var = lz7Var.g) != null) {
            kz7Var.post(new xy7(this, lz7Var, b));
        }
        if (i == 0) {
            if (z && !this.f && !Z0(lz7Var)) {
                HashSet hashSet = this.d;
                hashSet.clear();
                hashSet.addAll(this.e);
            }
            z2 = true;
            h2(true);
        } else {
            z2 = true;
        }
        if (i == 0 || i == z2) {
            j2(i, z2);
        }
        if (z) {
            B0(i);
        }
        kz7 kz7Var4 = lz7Var.g;
        if (kz7Var4 != null) {
            kz7Var4.post(new py7(this, i, (byte) 3));
        }
    }

    @Override // zmd
    public final void q(cod codVar) {
        int i = codVar.a.f(8).d;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final boolean q0(lz7 lz7Var, TLRPC.Message message, int i) {
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            if (!lz7Var.b.contains(ug7.B0(message) + ":" + message.id)) {
                return p0(lz7Var, new ug7(this.currentAccount, message, false, false), i);
            }
        }
        return false;
    }

    public final /* synthetic */ void q1(TLObject tLObject, lz7 lz7Var, int i) {
        int i2;
        int i3;
        boolean z;
        ArrayList arrayList;
        kz7 kz7Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            h08.a(this.currentAccount, h08.p((TL_feed.FeedMessages) tLObject));
        }
        lz7Var.C = false;
        HashSet hashSet = lz7Var.f;
        ArrayList arrayList2 = lz7Var.a;
        if (lz7Var.s && lz7Var.x) {
            return;
        }
        boolean a1 = a1(lz7Var);
        if (a1 && (kz7Var = lz7Var.g) != null) {
            if (kz7Var.getChildCount() > 0) {
                i2 = lz7Var.g.j3.K0();
                View m = i2 >= 0 ? lz7Var.g.j3.m(i2) : null;
                if (m != null) {
                    i3 = m.getTop() - lz7Var.g.getPaddingTop();
                }
            } else {
                i2 = 0;
                i3 = 0;
            }
            if (i == 0 || !(tLObject instanceof TL_feed.ForYouFeed)) {
                if (i == 1 || !(tLObject instanceof TL_feed.TL_feedMessages)) {
                }
                TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
                A0(tL_feedMessages.users, tL_feedMessages.chats);
                TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                if (feedPosition != null && g1(feedPosition, lz7Var.H)) {
                    lz7Var.H = tL_feedMessages.read_max_position;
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
                        if (lz7Var.b.contains(ug7.B0(message2) + ":" + message2.id)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (a1 && !z && tL_feedMessages.messages.size() >= 30) {
                    lz7Var.E = true;
                    j2(1, true);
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
                    if (q0(lz7Var, message4, i5)) {
                        if (arrayList2.size() > size3) {
                            i5++;
                        }
                        arrayList4.add(O1(message4));
                    }
                }
                if (i5 <= 0) {
                    j2(1, true);
                    return;
                }
                if (a1 && lz7Var.H == null) {
                    hashSet.addAll(arrayList4);
                }
                f2(lz7Var);
                R1(1);
                kz7 kz7Var2 = lz7Var.g;
                if (kz7Var2 != null) {
                    kz7Var2.k3.O(false);
                    if (a1 && i2 >= 0) {
                        lz7Var.g.j3.g1(i2 + i5, i3);
                    }
                    lz7Var.g.post(new qy7(this, (byte) 6));
                    return;
                }
                return;
            }
            TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
            Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
            A0(forYouFeed.users, forYouFeed.chats);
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
                    x0(lz7Var, Collections.singletonList(message5), new rh4(valueOf, i8, "preview"));
                    int size5 = arrayList.size();
                    if (q0(lz7Var, message5, i7)) {
                        if (arrayList.size() > size5) {
                            i7++;
                        }
                        arrayList6.add(O1(message5));
                    }
                } else {
                    arrayList = arrayList2;
                    if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                        ArrayList<TLRPC.Message> arrayList9 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                        if (arrayList9 != null) {
                            i8++;
                            x0(lz7Var, arrayList9, new rh4(valueOf, i8, "preview"));
                        }
                        TLRPC.Message I1 = I1(arrayList9);
                        int size6 = arrayList.size();
                        if (q0(lz7Var, I1, i7)) {
                            if (arrayList.size() > size6) {
                                i7++;
                            }
                            if (I1 != null) {
                                arrayList6.add(O1(I1));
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
                                if (message7 != I1) {
                                    q0(lz7Var, message7, i7);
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
                if (a1) {
                    hashSet.addAll(arrayList6);
                }
                f2(lz7Var);
                R1(0);
                kz7 kz7Var3 = lz7Var.g;
                if (kz7Var3 != null) {
                    kz7Var3.k3.O(false);
                    if (a1 && i2 >= 0) {
                        lz7Var.g.j3.g1(i2 + i7, i3);
                    }
                    lz7Var.g.post(new qy7(this, (byte) 5));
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

    public final /* synthetic */ ug4 r1(Context context, boolean z) {
        return new ug4(this.resourceProvider, context, !z);
    }

    public final void s0(boolean z) {
        if (this.l0 != 0) {
            return;
        }
        if (this.q0 == null) {
            this.q0 = c2();
        }
        int i = this.currentAccount;
        byte b = 1;
        if (!ep7.s1(i).d4.getBoolean("news_src_archive_answered", false)) {
            ep7.s1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        h08 e = h08.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.l0 = (byte) 1;
        }
        this.p0 = false;
        g2(this.b[1]);
        h08.l(this.currentAccount, new ry7(this, b));
    }

    public final void s1(TLObject tLObject, TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories) {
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
            TL_feed.TL_interestCategories f = h08.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                h08.e(i).r(i);
            }
            this.s = true;
            lz7[] lz7VarArr = this.b;
            for (int size = lz7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (lz7VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    lz7VarArr[0].a.remove(size);
                }
            }
            g2(lz7VarArr[0]);
            w41 Q = d51.b0(this).Q(R.raw.contact_check, 36, on6.M0(2131747907, null));
            a41 a41Var = Q.e;
            Q.l = true;
            a41Var.pillStyle = true;
            a41Var.f();
            if (a41Var instanceof d41) {
                int themedColor = getThemedColor(j6c.qj);
                ((d41) a41Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            cyb.v(null, 2131747908, d51.b0(this), null);
        }
        h2(true);
    }

    public final void t0(boolean z) {
        if (this.t0) {
            return;
        }
        if (z) {
            h08.o(this.currentAccount, this.u0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!ep7.s1(i).d4.getBoolean("news_tr_answered", false)) {
            ep7.s1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        h08 e = h08.e(i);
        e.d = z;
        e.q(i);
        this.t0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            h08.k(this.currentAccount, new ry7(this, b));
        } else {
            cm.g3(new qy7(this, (byte) 3), 420L);
        }
        w0();
    }

    public final void t1() {
        bp5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void u0(int i) {
        View m;
        float c1;
        hz7 hz7Var = this.b0[i];
        kz7 kz7Var = this.b[i].g;
        if (hz7Var == null || kz7Var == null || (m = kz7Var.j3.m(hz7Var.e)) == null) {
            return;
        }
        boolean z = hz7Var.h;
        mz7 mz7Var = this.Y;
        if (z) {
            float c12 = c1(m, -1.0f);
            float f = hz7Var.i - (hz7Var.j * c12);
            float f2 = hz7Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (mz7Var.a - f2) / (1.0f - f2)));
            float f3 = hz7Var.n;
            float f4 = 1.0f - max;
            c1 = f3 - (Math.max(0.0f, f3 - hz7Var.l) * f4);
            float f5 = hz7Var.o;
            float max2 = (Math.max(0.0f, hz7Var.m - f5) * f4) + f5;
            if (f + c12 > max2) {
                f = max2 - c12;
            }
            if (f >= c1) {
                c1 = f;
            }
        } else {
            if (!hz7Var.d) {
                hz7Var.b = Math.round(r2) - ((hz7Var.f + hz7Var.g) - (c1(m, mz7Var.b) / 2.0f));
                hz7Var.d = true;
            }
            c1 = ((hz7Var.f + hz7Var.g) - (c1(m, -1.0f) / 2.0f)) + hz7Var.b;
        }
        hz7Var.a = c1;
        hz7Var.c = true;
        kz7Var.j3.g1(hz7Var.e, Math.round(c1) - kz7Var.getPaddingTop());
    }

    public final void u1(y56 y56Var, qz7 qz7Var) {
        y56Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = qz7Var.b;
            d51 b0 = d51.b0(this);
            f6c f6cVar = this.resourceProvider;
            qy7 qy7Var = new qy7(this, (byte) 7);
            zy7 zy7Var = new zy7(this, qz7Var, (byte) 3);
            int i2 = or9.u1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new cc5(parentActivity, f6cVar, 0L, bArr, zy7Var, b0, qy7Var, i));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, pp4 pp4Var) {
        if (this.h) {
            return;
        }
        lz7 lz7Var = this.b[i];
        lz7Var.A = false;
        lz7Var.B = true;
        nr7 nr7Var = (nr7) pp4Var.b;
        if (nr7Var == null || ((ArrayList) pp4Var.c) == null || !lz7Var.a.isEmpty() || ((ArrayList) pp4Var.c).isEmpty()) {
            if (!lz7Var.t) {
                A1(i, false);
                return;
            } else {
                if (lz7Var.D) {
                    D1(i);
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = (ArrayList) pp4Var.c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            p0(lz7Var, (ug7) obj, -1);
        }
        lz7Var.G = nr7Var.d;
        lz7Var.H = nr7Var.e;
        lz7Var.t = true;
        kz7 kz7Var = lz7Var.g;
        if (kz7Var != null) {
            kz7Var.k3.O(false);
            lz7Var.g.post(new py7(this, i, (byte) 4));
        }
        D1(i);
    }

    public final /* synthetic */ void v1() {
        if (this.t0) {
            return;
        }
        this.s0 = true;
        HashSet hashSet = this.u0;
        hashSet.clear();
        HashSet g = h08.g(this.currentAccount);
        if (g == null) {
            g = h08.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(v08.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void w0() {
        for (lz7 lz7Var : this.b) {
            if (lz7Var.g != null) {
                for (int i = 0; i < lz7Var.g.getChildCount(); i++) {
                    View childAt = lz7Var.g.getChildAt(i);
                    if (childAt instanceof tg4) {
                        ((tg4) childAt).D(true);
                    }
                }
            }
        }
        e2(0);
    }

    public final void w1(String str) {
        if (str.equals(v08.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.u0;
        if (equals) {
            rgf.b(this, ih4.S, v08.l(this.currentAccount), new HashSet(hashSet), null, new ry7(this, (byte) 7));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        g2(this.b[0]);
        h2(true);
    }

    @Override // hv6
    public final void x() {
        int currentPosition;
        if (this.R) {
            currentPosition = 2;
        } else {
            jt1 jt1Var = this.x;
            currentPosition = jt1Var != null ? jt1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            lz7[] lz7VarArr = this.b;
            if (lz7VarArr[currentPosition].g != null) {
                if (currentPosition == 1 && lz7VarArr[1].E) {
                    G1(1);
                } else {
                    S1(currentPosition);
                }
            }
        }
    }

    public final /* synthetic */ void x1() {
        this.glassEngine.g();
    }

    public final void y0(th4 th4Var, boolean z, String str) {
        this.e0.a(th4Var, z, PhotoViewer.C0() && PhotoViewer.q0().V0());
        qh4.c(this.currentAccount, th4Var, str);
    }

    public final void y1() {
        if (this.h || ep7.s1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        ep7 messagesController = getMessagesController();
        if (messagesController.Y1.get(1) || messagesController.W0(1).size() >= 1000) {
            return;
        }
        boolean z = messagesController.Z1.get(1);
        boolean z2 = !z;
        if (z && messagesController.a2.get(1)) {
            return;
        }
        messagesController.d3(1, -1, 100, z2, null);
    }

    public final void z1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new ty7(this, (byte) 0)), this.classGuid);
    }

    @Override // zmd
    public final void y() {
    }
}

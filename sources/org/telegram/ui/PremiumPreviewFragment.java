package org.telegram.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements ss7 {
    public final ts3 A0;
    public final en0 B0;
    public final en0 C0;
    public xc0 D0;
    public final ArrayList E0;
    public final RectF F0;
    public Drawable G0;
    public int H;
    public int H0;
    public int I;
    public int J;
    public int K;
    public int L;
    public Drawable M;
    public FrameLayout N;
    public FrameLayout O;
    public hq8 P;
    public lr8 Q;
    public int R;
    public int S;
    public jg4 T;
    public final Paint U;
    public LinearGradient V;
    public final Matrix W;
    public final Paint X;
    public zq8 Y;
    public gya Z;
    public rb9 a;
    public boolean a0;
    public final ArrayList b;
    public int b0;
    public final ArrayList c;
    public int c0;
    public final ArrayList d;
    public boolean d0;
    public int e;
    public boolean e0;
    public br8 f;
    public float f0;
    public int g0;
    public int h;
    public uq8 h0;
    public xp8 i0;
    public float j0;
    public final boolean k0;
    public final boolean l0;
    public final String m0;
    public boolean n;
    public boolean n0;
    public final Bitmap o0;
    public final Canvas p0;
    public final jq8 q0;
    public int r;
    public final jq8 r0;
    public int s;
    public ut5 s0;
    int showAdsRow;
    public boolean t0;
    public float u0;
    public ya4 v0;
    public int w;
    public int w0;
    public int x;
    public int x0;
    public int y;
    public wq8 y0;
    public ln0 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public PremiumPreviewFragment(int i, String str) {
        super(null);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        boolean z = false;
        this.e = 0;
        this.U = new Paint(1);
        this.W = new Matrix();
        this.X = new Paint(1);
        Bitmap createBitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);
        this.o0 = createBitmap;
        this.p0 = new Canvas(createBitmap);
        this.q0 = new jq8(ave.yk, ave.zk, ave.Ak, ave.Bk, null);
        this.s0 = ut5.e;
        jq8 jq8Var = new jq8(ave.uk, ave.vk, -1, -1, null);
        this.r0 = jq8Var;
        jq8Var.m = true;
        jq8Var.o = 0.0f;
        jq8Var.p = 0.0f;
        jq8Var.q = 1.0f;
        jq8Var.b = 0.0f;
        jq8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.E0 = arrayList;
        RectF rectF = new RectF();
        this.F0 = rectF;
        arrayList.add(rectF);
        this.k0 = i;
        if (!ave.I.o() && i == 1) {
            z = true;
        }
        this.l0 = z;
        this.m0 = str;
        nw3 nw3Var = new nw3(this);
        if (Build.VERSION.SDK_INT >= 31) {
            ts3 ts3Var = new ts3(true);
            this.A0 = ts3Var;
            k45 k45Var = new k45(null);
            k45Var.d = ts3Var;
            k45Var.e = -3;
            k45Var.f = nw3Var;
            this.B0 = new en0(k45Var, k45Var, k45Var);
        } else {
            this.A0 = null;
            this.B0 = new en0(nw3Var, nw3Var, nw3Var);
        }
        this.C0 = new en0(nw3Var, nw3Var, nw3Var);
    }

    public static void B0() {
        b7e b7eVar = new b7e();
        qzb qzbVar = new qzb();
        qzbVar.time = ConnectionsManager.getInstance(zhf.w0).getCurrentTime();
        qzbVar.type = "premium.promo_screen_accept";
        qzbVar.data = new x8c();
        b7eVar.events.add(qzbVar);
        ConnectionsManager.getInstance(zhf.w0).sendRequest(b7eVar, new mf1((byte) 2));
    }

    public static void C0(int i, int i2) {
        b7e b7eVar = new b7e();
        qzb qzbVar = new qzb();
        qzbVar.time = ConnectionsManager.getInstance(i).getCurrentTime();
        qzbVar.type = "premium.promo_screen_tap";
        z8c z8cVar = new z8c();
        qzbVar.data = z8cVar;
        t8c t8cVar = new t8c();
        String w0 = w0(i2);
        if (w0 != null) {
            a9c a9cVar = new a9c();
            a9cVar.value = w0;
            t8cVar.value = a9cVar;
        } else {
            t8cVar.value = new x8c();
        }
        t8cVar.key = "item";
        z8cVar.value.add(t8cVar);
        b7eVar.events.add(qzbVar);
        ConnectionsManager.getInstance(i).sendRequest(b7eVar, new mf1((byte) 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void D0(String str) {
        x8c x8cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zhf.w0);
        b7e b7eVar = new b7e();
        qzb qzbVar = new qzb();
        qzbVar.time = connectionsManager.getCurrentTime();
        qzbVar.type = "premium.promo_screen_show";
        z8c z8cVar = new z8c();
        qzbVar.data = z8cVar;
        t8c t8cVar = new t8c();
        if (str != null) {
            a9c a9cVar = new a9c();
            a9cVar.value = str;
            x8cVar = a9cVar;
        } else {
            x8cVar = new x8c();
        }
        t8cVar.key = "source";
        t8cVar.value = x8cVar;
        z8cVar.value.add(t8cVar);
        b7eVar.events.add(qzbVar);
        connectionsManager.sendRequest(b7eVar, new mf1((byte) 2));
    }

    public static void v0(org.telegram.ui.ActionBar.e eVar, br8 br8Var, String str, ctg ctgVar) {
        rpc rpcVar;
        String str2;
        gkd gkdVar;
        boolean z = n21.a;
        int currentAccount = eVar == null ? zhf.w0 : eVar.getCurrentAccount();
        if (gg7.w1(currentAccount).B2()) {
            rzg.b(currentAccount);
            return;
        }
        if (br8Var == null && (gkdVar = cw6.e0(currentAccount).H) != null) {
            ArrayList<rpc> arrayList = gkdVar.period_options;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                rpc rpcVar2 = arrayList.get(i);
                i++;
                rpc rpcVar3 = rpcVar2;
                int i2 = rpcVar3.months;
                if (i2 == 1) {
                    br8Var = new br8(rpcVar3);
                } else if (i2 == 12) {
                    br8Var = new br8(rpcVar3);
                    break;
                }
            }
        }
        br8 br8Var2 = br8Var;
        B0();
        if (!n21.b()) {
            zt8 zt8Var = wj0.l;
            if (zt8Var == null || zt8Var.h.isEmpty()) {
                return;
            }
            if (br8Var2.f == null) {
                br8Var2.f = wj0.l;
            }
            br8Var2.a();
            if (br8Var2.g == null) {
                return;
            }
            wj0.h().p("subs", new po((Object) eVar, currentAccount, (Object) ctgVar, (Object) br8Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.N1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (br8Var2 != null && (rpcVar = br8Var2.a) != null && (str2 = rpcVar.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.a1 = true;
                }
                j4h.u(launchActivity, br8Var2.a.bot_url);
                return;
            }
            gg7 w1 = gg7.w1(currentAccount);
            if (TextUtils.isEmpty((String) w1.r4.W0.g)) {
                if (TextUtils.isEmpty((String) w1.r4.Y0.g)) {
                    return;
                }
                launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + ((String) w1.r4.Y0.g))), null);
                return;
            }
            launchActivity.a1 = true;
            launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + ((String) w1.r4.W0.g) + "?start=" + str)), null);
        }
    }

    public static String w0(int i) {
        switch (i) {
            case 0:
                return "double_limits";
            case 1:
                return "more_upload";
            case 2:
                return "faster_download";
            case 3:
                return "no_ads";
            case 4:
                return "infinite_reactions";
            case 5:
                return "premium_stickers";
            case 6:
                return "profile_badge";
            case 7:
                return "animated_userpics";
            case 8:
                return "voice_to_text";
            case 9:
                return "advanced_chat_management";
            case 10:
                return "app_icons";
            case 11:
                return "animated_emoji";
            case 12:
                return "emoji_status";
            case 13:
                return "translations";
            case 14:
                return "stories";
            case 15:
                return "stories__stealth_mode";
            case 16:
                return "stories__permanent_views_history";
            case 17:
                return "stories__expiration_durations";
            case 18:
                return "stories__save_stories_to_gallery";
            case 19:
                return "stories__links_and_formatting";
            case 20:
                return "stories__priority_order";
            case 21:
                return "stories__caption";
            case 22:
                return "wallpapers";
            case 23:
                return "peer_colors";
            case 24:
                return "saved_tags";
            case 25:
                return "stories__quality";
            case 26:
                return "last_seen";
            case 27:
                return "message_privacy";
            case 28:
                return "business";
            case 29:
                return "business_location";
            case ws7.S /* 30 */:
                return "business_hours";
            case 31:
                return "quick_replies";
            case 32:
                return "greeting_message";
            case 33:
                return "away_message";
            case 34:
                return "business_bots";
            case 35:
                return "folder_tags";
            case 36:
                return "business_intro";
            case 37:
                return "business_links";
            case 38:
                return "effects";
            case 39:
                return "todo";
            case 40:
                return "gifts";
            case 41:
                return "pm_noforwards";
            case 42:
                return "ai_compose";
            case 43:
                return "rich_formatting";
            default:
                return null;
        }
    }

    public static void x0(int i, ArrayList arrayList, boolean z) {
        gg7 w1 = gg7.w1(i);
        SparseIntArray sparseIntArray = w1.K0;
        if (z) {
            arrayList.add(new ar8(12, R.drawable.filled_premium_status2, rf6.M0(2131746549, null), rf6.M0(2131746548, null)));
            arrayList.add(new ar8(35, R.drawable.premium_tags, rf6.M0(2131746535, null), rf6.M0(2131746534, null)));
            arrayList.add(new ar8(14, R.drawable.filled_premium_camera, rf6.M0(2131746547, null), rf6.M0(2131746546, null)));
        } else {
            arrayList.add(new ar8(29, R.drawable.filled_location, rf6.M0(2131746586, null), rf6.M0(2131746585, null)));
            arrayList.add(new ar8(30, R.drawable.filled_premium_hours, rf6.M0(2131746584, null), rf6.M0(2131746583, null)));
            arrayList.add(new ar8(31, R.drawable.filled_open_message, rf6.M0(2131746582, null), rf6.M0(2131746581, null)));
            arrayList.add(new ar8(32, R.drawable.premium_status, rf6.M0(2131746590, null), rf6.M0(2131746589, null)));
            arrayList.add(new ar8(33, R.drawable.filled_premium_away, rf6.M0(2131746597, null), rf6.M0(2131746596, null)));
            arrayList.add(new ar8(34, R.drawable.filled_premium_bots, rf6.M0(2131746592, null), rf6.M0(2131746591, null)));
            arrayList.add(new ar8(37, R.drawable.filled_premium_chatlink, rf6.M0(2131746595, null), rf6.M0(2131746594, null)));
            arrayList.add(new ar8(36, R.drawable.filled_premium_intro, rf6.M0(2131746588, null), rf6.M0(2131746587, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((ar8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = n21.a;
                }
            }
        }
        Collections.sort(arrayList, new ac7(w1, (byte) 3));
    }

    public static void y0(int i, ArrayList arrayList) {
        gg7 w1 = gg7.w1(i);
        String M0 = rf6.M0(2131746531, null);
        us usVar = w1.r4;
        byte b = 4;
        arrayList.add(new ar8(0, R.drawable.msg_premium_limits, M0, rf6.a0(null, null, 2131746530, Integer.valueOf(usVar.E3.f()), Integer.valueOf(usVar.s1.f()), Integer.valueOf(usVar.w1.f()), Integer.valueOf(usVar.x1.f()), 4)));
        arrayList.add(new ar8(14, R.drawable.msg_filled_stories, rf6.M0(2131746507, null), rf6.a0(null, null, 2131746506, new Object[0])));
        arrayList.add(new ar8(1, R.drawable.msg_premium_uploads, rf6.M0(2131746497, null), rf6.M0(2131746496, null)));
        arrayList.add(new ar8(2, R.drawable.msg_premium_speed, rf6.M0(2131746545, null), rf6.M0(2131746544, null)));
        arrayList.add(new ar8(8, R.drawable.msg_premium_voice, rf6.M0(2131746495, null), rf6.M0(2131746494, null)));
        arrayList.add(new ar8(3, R.drawable.msg_premium_ads, rf6.M0(2131746525, null), rf6.M0(2131746524, null)));
        arrayList.add(new ar8(4, R.drawable.msg_premium_reactions, rf6.M0(2131746515, null), rf6.M0(2131746514, null)));
        arrayList.add(new ar8(5, R.drawable.msg_premium_stickers, rf6.M0(2131746509, null), rf6.M0(2131746508, null)));
        arrayList.add(new ar8(11, R.drawable.msg_premium_emoji, rf6.M0(2131746540, null), rf6.M0(2131746539, null)));
        arrayList.add(new ar8(9, R.drawable.menu_premium_tools, rf6.M0(2131746558, null), rf6.M0(2131746557, null)));
        arrayList.add(new ar8(6, R.drawable.msg_premium_badge, rf6.M0(2131746520, null), rf6.M0(2131746519, null)));
        arrayList.add(new ar8(27, R.drawable.filled_messages_paid, rf6.M0(2131746522, null), rf6.M0(2131746521, null)));
        arrayList.add(new ar8(7, R.drawable.msg_premium_avatar, rf6.M0(2131746555, null), rf6.M0(2131746554, null)));
        arrayList.add(new ar8(24, R.drawable.premium_tags, rf6.M0(2131746504, null), rf6.M0(2131746502, null)));
        arrayList.add(new ar8(10, R.drawable.msg_premium_icons, rf6.M0(2131746553, null), rf6.M0(2131746552, null)));
        arrayList.add(new ar8(12, R.drawable.premium_status, rf6.M0(2131746537, null), rf6.M0(2131746536, null)));
        arrayList.add(new ar8(13, R.drawable.msg_premium_translate, rf6.M0(2131746499, null), rf6.M0(2131746498, null)));
        arrayList.add(new ar8(22, R.drawable.premium_wallpaper, rf6.M0(2131746492, null), rf6.M0(2131746491, null)));
        arrayList.add(new ar8(23, R.drawable.premium_colors, rf6.M0(2131746518, null), rf6.M0(2131746517, null)));
        arrayList.add(new ar8(26, R.drawable.menu_premium_seen, rf6.M0(2131746533, null), rf6.M0(2131746532, null)));
        arrayList.add(new ar8(28, R.drawable.filled_premium_business, rf6.M0(2131743665, null), rf6.M0(2131746550, null)));
        arrayList.add(new ar8(38, R.drawable.menu_premium_effects, rf6.M0(2131746542, null), rf6.M0(2131746541, null)));
        arrayList.add(new ar8(39, R.drawable.msg_premium_icons, rf6.M0(2131746501, null), rf6.M0(2131746500, null)));
        arrayList.add(new ar8(41, R.drawable.filled_sharing_off2_24, rf6.M0(2131746511, null), rf6.M0(2131746510, null)));
        arrayList.add(new ar8(42, R.drawable.premium_ai_editor, rf6.M0(2131746560, null), rf6.M0(2131746559, null)));
        arrayList.add(new ar8(43, R.drawable.premium_rich_editor, rf6.M0(2131746513, null), rf6.M0(2131746512, null)));
        SparseIntArray sparseIntArray = w1.J0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((ar8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = n21.a;
                }
            }
        }
        Collections.sort(arrayList, new ac7(w1, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String z0(int i, br8 br8Var) {
        String str;
        String e;
        boolean z = n21.a;
        int i2 = 2131743842;
        if (br8Var != null) {
            if (!n21.b()) {
                br8Var.a();
                if (br8Var.g == null) {
                    return rf6.M0(2131748415, null);
                }
            }
            boolean p = zhf.h(i).p();
            int i3 = br8Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? br8Var.f() : br8Var.e();
            if (p) {
                i2 = z3 ? 2131743220 : 2131743221;
            } else {
                if (z3) {
                    if (gg7.w1(i).r4.m3.f) {
                        f = br8Var.e();
                    } else {
                        f = br8Var.d();
                    }
                } else if (!z2) {
                    f = br8Var.e();
                } else {
                    if (!gg7.w1(i).r4.m3.f) {
                        return rf6.a0(null, null, 2131743843, br8Var.d(), rf6.G(br8Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = br8Var.e();
                }
                i2 = 2131743848;
            }
            return rf6.a0(null, null, i2, f);
        }
        if (n21.b()) {
            gkd gkdVar = cw6.e0(i).H;
            if (gkdVar == null) {
                return rf6.M0(2131743847, null);
            }
            ArrayList<rpc> arrayList = gkdVar.period_options;
            int size = arrayList.size();
            int i4 = 0;
            rpc rpcVar = null;
            while (true) {
                if (i4 >= size) {
                    break;
                }
                rpc rpcVar2 = arrayList.get(i4);
                i4++;
                rpc rpcVar3 = rpcVar2;
                int i5 = rpcVar3.months;
                if (i5 == 12) {
                    rpcVar = rpcVar3;
                    break;
                }
                if (rpcVar == null && i5 == 1) {
                    rpcVar = rpcVar3;
                }
            }
            if (rpcVar == null) {
                return rf6.M0(2131743847, null);
            }
            if (rpcVar.months != 12) {
                e = wj0.h().e(rpcVar.amount, rpcVar.currency);
            } else {
                if (!gg7.w1(i).r4.m3.f) {
                    e = wj0.h().e(rpcVar.amount, rpcVar.currency);
                    return rf6.a0(null, null, i2, e);
                }
                e = wj0.h().e(rpcVar.amount / 12, rpcVar.currency);
            }
            i2 = 2131743848;
            return rf6.a0(null, null, i2, e);
        }
        zt8 zt8Var = wj0.l;
        if (zt8Var != null) {
            ArrayList arrayList2 = zt8Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((yt8) arrayList2.get(0)).b.a;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    xt8 xt8Var = (xt8) obj;
                    if (xt8Var.d.equals("P1M")) {
                        str = xt8Var.a;
                    } else if (xt8Var.d.equals("P1Y")) {
                        if (gg7.w1(i).r4.m3.f) {
                            wj0.h();
                            str = wj0.f(xt8Var.c, 6, xt8Var.b / 12, false);
                        } else {
                            wj0.h();
                            str = wj0.f(xt8Var.c, 6, xt8Var.b, false);
                        }
                    }
                }
                i2 = 2131743848;
                return str != null ? rf6.M0(2131748415, null) : rf6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131743848;
        if (str != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(int i, View view) {
        br8 br8Var;
        cn cnVar;
        hq8 hq8Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                t8d c2 = getMessagesController().c2(getUserConfig().e());
                if (c2 != null) {
                    rre rreVar = (rre) view;
                    rreVar.setChecked(!rreVar.d());
                    c2.sponsored_enabled = rreVar.d();
                    ryd rydVar = new ryd();
                    rydVar.enabled = c2.sponsored_enabled;
                    getConnectionsManager().sendRequest(rydVar, new zg5(this, (byte) 17));
                    getMessagesStorage().r2(c2, false);
                    return;
                }
                return;
            }
            if (view instanceof hq8) {
                hq8 hq8Var2 = (hq8) view;
                boolean z = this.k0;
                if (!z || !getUserConfig().p()) {
                    C0(this.currentAccount, hq8Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            br8Var = (br8) arrayList.get(this.e);
                            showDialog(new gq8(this, getParentActivity(), this.currentAccount, z ? (byte) 1 : (byte) 0, hq8Var2.f.a, false, br8Var));
                            return;
                        }
                    }
                    br8Var = null;
                    showDialog(new gq8(this, getParentActivity(), this.currentAccount, z ? (byte) 1 : (byte) 0, hq8Var2.f.a, false, br8Var));
                    return;
                }
                byte b = hq8Var2.f.a;
                if (b == 29) {
                    presentFragment(new ug6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new sa5());
                    return;
                }
                if (b == 33) {
                    xe0 xe0Var = new xe0(null);
                    xe0Var.f = -4;
                    presentFragment(xe0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new xz7());
                    return;
                }
                if (b == 34) {
                    presentFragment(new vg2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new y59());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", zhf.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new jq6(bundle, null));
                    return;
                }
                if (b != 12) {
                    if (b == 35) {
                        FiltersSetupActivity filtersSetupActivity = new FiltersSetupActivity();
                        filtersSetupActivity.f = true;
                        presentFragment(filtersSetupActivity);
                        return;
                    } else if (b == 36) {
                        presentFragment(new m51());
                        return;
                    } else {
                        if (b == 37) {
                            presentFragment(new t51(r10));
                            return;
                        }
                        return;
                    }
                }
                Long i5 = iif.i(getUserConfig().f());
                cd7 cd7Var = new cd7(this, hq8Var2, (byte) 10);
                if (this.y0 == null) {
                    h5a[] h5aVarArr = new h5a[1];
                    boolean z2 = ((float) (hq8Var2.getHeight() + hq8Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = pm.M(330.0f);
                    Point point = pm.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(pm.M(324.0f), point.x * 0.95f);
                    cn cnVar2 = hq8Var2.h;
                    if (cnVar2 != null) {
                        Drawable[] drawableArr = cnVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof en) {
                                ((en) drawable).n(cnVar2);
                            }
                            drawableArr[1] = null;
                        }
                        cn cnVar3 = hq8Var2.h;
                        if (cnVar3 != null) {
                            cnVar3.f();
                            hq8Var2.c();
                            Rect rect = pm.Q;
                            rect.set(hq8Var2.h.getBounds());
                            int M2 = z2 ? (pm.M(12.0f) + (-rect.centerY())) - min : (-(hq8Var2.getHeight() - rect.centerY())) - pm.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            cnVar = cnVar3;
                            i2 = M2;
                        } else {
                            cnVar = cnVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        hq8Var = hq8Var2;
                    } else {
                        cnVar = null;
                        hq8Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i6 = i2;
                    vq8 vq8Var = new vq8(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, cd7Var, h5aVarArr);
                    vq8Var.k1 = true;
                    vq8Var.setSelected(i5);
                    vq8Var.setSaveState(3);
                    vq8Var.x(cnVar, hq8Var);
                    wq8 wq8Var = new wq8(this, vq8Var);
                    this.y0 = wq8Var;
                    h5aVarArr[0] = wq8Var;
                    wq8Var.showAsDropDown(hq8Var2, 0, i6, 53);
                    h5aVarArr[0].a();
                }
            }
        }
    }

    public final void E0() {
        zq8 zq8Var;
        if (this.h0.getMeasuredWidth() == 0 || this.h0.getMeasuredHeight() == 0 || (zq8Var = this.Y) == null || zq8Var.d == null) {
            return;
        }
        if (!this.l0) {
            int measuredWidth = this.h0.getMeasuredWidth();
            int measuredHeight = this.h0.getMeasuredHeight();
            jq8 jq8Var = this.q0;
            jq8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.p0;
            canvas.save();
            canvas.scale(100.0f / this.h0.getMeasuredWidth(), 100.0f / this.h0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.h0.getMeasuredWidth(), this.h0.getMeasuredHeight(), jq8Var.f);
            canvas.restore();
            this.Y.d.setBackgroundBitmap(this.o0);
            return;
        }
        int f = en2.f(0.5f, getThemedColor(ave.vk), getThemedColor(ave.b5));
        ya4 ya4Var = this.v0;
        ya4 ya4Var2 = this.Y.d;
        if (ya4Var == ya4Var2 && this.w0 == f) {
            return;
        }
        this.v0 = ya4Var2;
        this.w0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.Y.d.setBackgroundBitmap(createBitmap);
    }

    public final void F0(boolean z) {
        if (this.i0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((br8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (rf6.a0) {
                    z = false;
                }
                if (!n21.b() && (!wj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((br8) arrayList.get(this.e)).f == null)) {
                    this.i0.b(rf6.M0(2131748415, null), null, z);
                    this.O.setOnClickListener(new u20((byte) 1));
                    this.i0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.i0.b(z0(this.currentAccount, (br8) arrayList.get(this.e)), null, z);
                    this.O.setOnClickListener(new bo8(this, (byte) 2));
                    this.i0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void H0() {
        lv4 lv4Var;
        if (this.Y == null || this.actionBar == null) {
            return;
        }
        boolean z = this.l0;
        int v0 = ave.v0(null, z ? ave.A6 : ave.Ck, false);
        if (v0 != this.x0) {
            this.x0 = v0;
            this.actionBar.L(v0, true);
            this.actionBar.L(v0, false);
        }
        int i = ave.Ck;
        int p = en2.p(ave.v0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.t0 != p) {
            aVar.K(p, false);
        }
        this.Z.a.g();
        zq8 zq8Var = this.Y;
        if (zq8Var != null) {
            zq8Var.a.setTextColor(ave.v0(null, z ? ave.A6 : i, false));
            TextView textView = this.Y.b;
            if (z) {
                i = ave.A6;
            }
            textView.setTextColor(ave.v0(null, i, false));
            ya4 ya4Var = this.Y.d;
            if (ya4Var != null && (lv4Var = ya4Var.b) != null) {
                if (z) {
                    lv4Var.z = ave.Gk;
                    lv4Var.A = ave.Hk;
                }
                lv4Var.b();
            }
        }
        E0();
    }

    public final void I0(boolean z) {
        ya4 ya4Var;
        if (z != this.d0) {
            this.d0 = z;
            zq8 zq8Var = this.Y;
            if (zq8Var != null && (ya4Var = zq8Var.d) != null) {
                ya4Var.setDialogVisible(z);
            }
            this.Z.setPaused(z);
            this.h0.invalidate();
        }
    }

    public final void J0() {
        br8 br8Var;
        this.y = -1;
        this.I = -1;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.K = -1;
        this.showAdsRow = -1;
        this.L = -1;
        this.h = 1;
        this.n = true;
        int size = this.b.size() + 1;
        this.h = size;
        this.r = size;
        boolean z = this.k0;
        if (z && getUserConfig().p()) {
            int i = this.h;
            int i2 = i + 1;
            this.y = i;
            int i3 = i + 2;
            this.h = i3;
            this.s = i2;
            this.w = i3;
            int size2 = this.c.size() + i3;
            this.h = size2;
            this.x = size2;
        }
        int i4 = this.h;
        this.H = i4;
        this.h = i4 + 2;
        this.J = i4 + 1;
        if (z && getUserConfig().p()) {
            int i5 = this.h;
            this.K = i5;
            this.showAdsRow = i5 + 1;
            this.h = i5 + 3;
            this.L = i5 + 2;
        }
        pm.Y3(this.N, (getUserConfig().p() && ((br8Var = this.f) == null || br8Var.a.months >= ((br8) this.d.get(this.e)).a.months || this.t0)) ? false : true, 1.0f, true, false);
        int M = this.N.getVisibility() == 0 ? pm.M(64.0f) : 0;
        jg4 jg4Var = this.T;
        jg4Var.M = (this.b0 + M) - pm.M(16.0f);
        jg4Var.o1();
        this.T.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        ya4 ya4Var;
        zq8 zq8Var = this.Y;
        return zq8Var == null || (ya4Var = zq8Var.d) == null || !ya4Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.D0 = new xc0(this, (byte) 7);
        byte b = 1;
        this.hasOwnBackground = true;
        byte b2 = 0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.U;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int v0 = ave.v0(null, ave.xk, false);
        int v02 = ave.v0(null, ave.wk, false);
        int i = ave.vk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{v0, v02, ave.v0(null, i, false), ave.v0(null, ave.uk, false), ave.v0(null, ave.tk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.V = linearGradient2;
        linearGradient2.setLocalMatrix(this.W);
        this.X.setShader(this.V);
        this.P = new hq8(context, null);
        this.Q = new lr8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.k0;
        if (z) {
            x0(i2, arrayList, false);
            x0(this.currentAccount, arrayList2, true);
            c69.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                c7c c7cVar = new c7c();
                c7cVar.short_name = "RestrictedEmoji";
                cw6.e0(this.currentAccount).o0(c7cVar, false);
                e51.a(this.currentAccount).c(null);
                if (getMessagesController().R0.isEmpty()) {
                    getMessagesController().o3();
                }
                x51 d = x51.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        } else {
            y0(i2, arrayList);
        }
        Rect rect = new Rect();
        Drawable e = c50.e(context, R.drawable.sheet_shadow_round);
        this.M = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(ave.b5), PorterDuff.Mode.MULTIPLY));
        this.M.getPadding(rect);
        this.b0 = pm.m;
        this.h0 = new uq8(this, context);
        xrf xrfVar = new xrf(this.h0);
        uq8 uq8Var = this.h0;
        en0 en0Var = this.B0;
        en0Var.h = xrfVar;
        en0Var.i = uq8Var;
        xrf xrfVar2 = new xrf(this.h0);
        uq8 uq8Var2 = this.h0;
        en0 en0Var2 = this.C0;
        en0Var2.h = xrfVar2;
        en0Var2.i = uq8Var2;
        rb9 rb9Var = new rb9(context, null);
        this.a = rb9Var;
        rb9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new wm0(this, (byte) 8));
        this.a.J0(new tq8(this, b2));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        rb9 rb9Var2 = this.a;
        jg4 jg4Var = new jg4((pm.M(68.0f) + this.b0) - pm.M(16.0f), this.a);
        this.T = jg4Var;
        rb9Var2.setLayoutManager(jg4Var);
        this.T.R = true;
        this.a.setAdapter(new y(this));
        this.a.l(new q87(this, (byte) 9));
        this.Y = new zq8(this, context);
        gya gyaVar = new gya(context);
        this.Z = gyaVar;
        gyaVar.c();
        if (z) {
            gya gyaVar2 = this.Z;
            if (this.l0) {
                fya fyaVar = gyaVar2.a;
                fyaVar.q = true;
                fyaVar.J = false;
                fyaVar.H = true;
                fyaVar.I = true;
                fyaVar.k = pm.M(-14.0f);
                fya fyaVar2 = this.Z.a;
                fyaVar2.x = (short) 2000;
                fyaVar2.y = (short) 3000;
                fyaVar2.r = (byte) 16;
                fyaVar2.G = false;
                fyaVar2.N = 28;
                fyaVar2.P = i;
            } else {
                fya fyaVar3 = gyaVar2.a;
                fyaVar3.I = true;
                fyaVar3.k = pm.M(28.0f);
                fya fyaVar4 = this.Z.a;
                fyaVar4.x = (short) 2000;
                fyaVar4.y = (short) 3000;
                fyaVar4.r = (byte) 16;
                fyaVar4.G = false;
                fyaVar4.N = 28;
            }
        }
        this.Y.d.setStarParticlesView(this.Z);
        this.h0.addView(this.Z, g2i.c(-2.0f, -1));
        this.h0.addView(this.Y, g2i.c(-2.0f, -1));
        this.a.setOnItemClickListener(new si4(this, (byte) 23));
        this.h0.addView(this.a, g2i.d(-1, -1.0f, ws7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.O = new FrameLayout(context);
        xp8 xp8Var = new xp8(getResourceProvider(), context, false);
        this.i0 = xp8Var;
        xp8Var.Q = true;
        xp8Var.setClickable(false);
        xp8Var.y.setClickable(false);
        xp8Var.setStateListAnimator(null);
        F0(false);
        this.N = new FrameLayout(context);
        this.O.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.O.addView(this.i0, g2i.c(-1.0f, -1));
        FrameLayout frameLayout = this.O;
        cn0 c = en0Var.c(frameLayout, null, false);
        c.q(u3h.j(this.resourceProvider));
        c.s(pm.M(28.0f));
        c.r(pm.M(5.0f));
        frameLayout.setBackground(c);
        u8i.b(this.O, 0.02f, 1.5f);
        this.N.addView(this.O, g2i.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        ln0 ln0Var = new ln0(en0Var.c(this.N, null, false));
        ln0Var.b(pm.M(40.0f), false);
        this.z0 = new ln0(en0Var.c(this.h0, null, false));
        this.N.setBackground(ln0Var);
        if (getUserConfig().o()) {
            this.h0.addView(this.N, g2i.e(-1, -2, 80));
        }
        this.fragmentView = this.h0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        fo5 fo5Var = this.parentLayout;
        if (fo5Var == null || !((ActionBarLayout) fo5Var).X0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 2));
        this.actionBar.setForceSkipTouches(true);
        this.h0.addView(this.actionBar, g2i.e(-1, -2, 48));
        H0();
        J0();
        this.Y.d.m(200L);
        if (this.t0) {
            pm.i3(new tq8(this, b), 400L);
        }
        cw6.e0(this.currentAccount).r1();
        D0(this.m0);
        View view = this.fragmentView;
        kv7 kv7Var = new kv7(this, (byte) 24);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(view, kv7Var);
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.s5;
        int i4 = ws7.p5;
        if (i == i3 || i == i4) {
            F0(false);
            this.Y.a();
        }
        if (i == ws7.o5 || i == i4) {
            this.Y.b();
            this.Y.a();
            J0();
            this.a.getAdapter().f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final jv3 getEdgeToEdgeSupportMode() {
        return jv3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return eai.a(new q20(this, (byte) 14), ave.uk, ave.vk, ave.wk, ave.xk, ave.yk, ave.zk, ave.Ak, ave.Bk, ave.Ck, ave.Ek, ave.Fk, ave.Dk, ave.Ik);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return this.l0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        I0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (getMessagesController().R3()) {
            return false;
        }
        ws7.e().b(this, ws7.s5);
        ws7.e().b(this, ws7.o5);
        getNotificationCenter().b(this, ws7.p5);
        if (getMediaDataController().H != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().H.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                le4.I(this.currentAccount).a0(document, getMediaDataController().H, 3, 0);
            }
        }
        if (this.k0) {
            zze.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.e().n(this, ws7.s5);
        ws7.e().n(this, ws7.o5);
        getNotificationCenter().n(this, ws7.p5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        ya4 ya4Var;
        super.onPause();
        zq8 zq8Var = this.Y;
        if (zq8Var != null && (ya4Var = zq8Var.d) != null) {
            ya4Var.setDialogVisible(true);
        }
        gya gyaVar = this.Z;
        if (gyaVar != null) {
            gyaVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        ya4 ya4Var;
        super.onResume();
        zq8 zq8Var = this.Y;
        if (zq8Var != null && (ya4Var = zq8Var.d) != null) {
            ya4Var.setPaused(false);
            this.Y.d.setDialogVisible(false);
        }
        this.Z.setPaused(false);
        setBulletinDelegate(new pz(this, (byte) 18));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(ave.b5);
        Drawable drawable = this.M;
        if (drawable != null && (drawable != this.G0 || themedColor != this.H0)) {
            this.G0 = drawable;
            this.H0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            gya gyaVar = this.Z;
            if (gyaVar == null || gyaVar.a == null || this.h0 == null) {
                return;
            }
            H0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        Dialog showDialog = super.showDialog(dialog);
        I0(showDialog != null);
        return showDialog;
    }

    public final void u0() {
        ts3 ts3Var;
        if (Build.VERSION.SDK_INT < 31 || (ts3Var = this.A0) == null) {
            return;
        }
        this.F0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.s0.d) - pm.M(132.0f), this.fragmentView.getMeasuredWidth(), pm.M(48.0f) + this.fragmentView.getMeasuredHeight());
        ts3Var.g(1, this.E0);
        ts3Var.e(this.D0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}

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
import org.telegram.tlgen.TLMethod_account_toggleSponsoredMessages;
import org.telegram.tlgen.TLMethod_help_saveAppLog;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements tw7 {
    public jc0 A0;
    public final ArrayList B0;
    public final RectF C0;
    public Drawable D0;
    public int E;
    public int E0;
    public int F;
    public int G;
    public int H;
    public int I;
    public Drawable J;
    public FrameLayout K;
    public FrameLayout L;
    public mv8 M;
    public uw8 N;
    public int O;
    public int P;
    public qh4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public hw8 V;
    public v6b W;
    public boolean X;
    public int Y;
    public int Z;
    public bi9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public bw8 e0;
    public jw8 f;
    public cv8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final ov8 n0;
    public final ov8 o0;
    public hx5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public dc4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public dw8 v0;
    public int w;
    public ym0 w0;
    public int x;
    public final wt3 x0;
    public int y;
    public final sm0 y0;
    public final sm0 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public PremiumPreviewFragment(int i, String str) {
        super(null);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        boolean z = false;
        this.e = 0;
        this.R = new Paint(1);
        this.T = new Matrix();
        this.U = new Paint(1);
        Bitmap createBitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);
        this.l0 = createBitmap;
        this.m0 = new Canvas(createBitmap);
        this.n0 = new ov8(p0c.yk, p0c.zk, p0c.Ak, p0c.Bk, null);
        this.p0 = hx5.e;
        ov8 ov8Var = new ov8(p0c.uk, p0c.vk, -1, -1, null);
        this.o0 = ov8Var;
        ov8Var.m = true;
        ov8Var.o = 0.0f;
        ov8Var.p = 0.0f;
        ov8Var.q = 1.0f;
        ov8Var.b = 0.0f;
        ov8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!p0c.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        fn4 fn4Var = new fn4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            wt3 wt3Var = new wt3(true);
            this.x0 = wt3Var;
            y55 y55Var = new y55(null);
            y55Var.d = wt3Var;
            y55Var.e = -3;
            y55Var.f = fn4Var;
            this.y0 = new sm0(y55Var, y55Var, y55Var);
        } else {
            this.x0 = null;
            this.y0 = new sm0(fn4Var, fn4Var, fn4Var);
        }
        this.z0 = new sm0(fn4Var, fn4Var, fn4Var);
    }

    public static void p0(org.telegram.ui.ActionBar.e eVar, jw8 jw8Var, String str, syd sydVar) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = l21.a;
        int currentAccount = eVar == null ? znc.t0 : eVar.getCurrentAccount();
        if (pk7.u1(currentAccount).y2()) {
            i5.b(currentAccount);
            return;
        }
        if (jw8Var == null && (tL_help_premiumPromo = uz6.e0(currentAccount).E) != null) {
            ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList = tL_help_premiumPromo.period_options;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption2 = arrayList.get(i);
                i++;
                TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption3 = tL_premiumSubscriptionOption2;
                int i2 = tL_premiumSubscriptionOption3.months;
                if (i2 == 1) {
                    jw8Var = new jw8(tL_premiumSubscriptionOption3);
                } else if (i2 == 12) {
                    jw8Var = new jw8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        jw8 jw8Var2 = jw8Var;
        v0();
        if (!l21.b()) {
            jz8 jz8Var = mj0.l;
            if (jz8Var == null || jz8Var.h.isEmpty()) {
                return;
            }
            if (jw8Var2.f == null) {
                jw8Var2.f = mj0.l;
            }
            jw8Var2.a();
            if (jw8Var2.g == null) {
                return;
            }
            mj0.h().p("subs", new ao((Object) eVar, currentAccount, (Object) sydVar, (Object) jw8Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.L1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (jw8Var2 != null && (tL_premiumSubscriptionOption = jw8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.X0 = true;
                }
                s11.u(launchActivity, jw8Var2.a.bot_url);
                return;
            }
            pk7 u1 = pk7.u1(currentAccount);
            if (TextUtils.isEmpty(u1.n4.T0.f)) {
                if (TextUtils.isEmpty(u1.n4.V0.f)) {
                    return;
                }
                launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + u1.n4.V0.f)), null);
                return;
            }
            launchActivity.X0 = true;
            launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + u1.n4.T0.f + "?start=" + str)), null);
        }
    }

    public static String q0(int i) {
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
            case xw7.S /* 30 */:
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

    public static void r0(int i, ArrayList arrayList, boolean z) {
        pk7 u1 = pk7.u1(i);
        SparseIntArray sparseIntArray = u1.H0;
        if (z) {
            arrayList.add(new iw8(12, R.drawable.filled_premium_status2, wi6.M0(2131746610, null), wi6.M0(2131746609, null)));
            arrayList.add(new iw8(35, R.drawable.premium_tags, wi6.M0(2131746596, null), wi6.M0(2131746595, null)));
            arrayList.add(new iw8(14, R.drawable.filled_premium_camera, wi6.M0(2131746608, null), wi6.M0(2131746607, null)));
        } else {
            arrayList.add(new iw8(29, R.drawable.filled_location, wi6.M0(2131746647, null), wi6.M0(2131746646, null)));
            arrayList.add(new iw8(30, R.drawable.filled_premium_hours, wi6.M0(2131746645, null), wi6.M0(2131746644, null)));
            arrayList.add(new iw8(31, R.drawable.filled_open_message, wi6.M0(2131746643, null), wi6.M0(2131746642, null)));
            arrayList.add(new iw8(32, R.drawable.premium_status, wi6.M0(2131746651, null), wi6.M0(2131746650, null)));
            arrayList.add(new iw8(33, R.drawable.filled_premium_away, wi6.M0(2131746658, null), wi6.M0(2131746657, null)));
            arrayList.add(new iw8(34, R.drawable.filled_premium_bots, wi6.M0(2131746653, null), wi6.M0(2131746652, null)));
            arrayList.add(new iw8(37, R.drawable.filled_premium_chatlink, wi6.M0(2131746656, null), wi6.M0(2131746655, null)));
            arrayList.add(new iw8(36, R.drawable.filled_premium_intro, wi6.M0(2131746649, null), wi6.M0(2131746648, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((iw8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = l21.a;
                }
            }
        }
        Collections.sort(arrayList, new eh7(u1, (byte) 3));
    }

    public static void s0(int i, ArrayList arrayList) {
        pk7 u1 = pk7.u1(i);
        String M0 = wi6.M0(2131746592, null);
        gs gsVar = u1.n4;
        byte b = 4;
        arrayList.add(new iw8(0, R.drawable.msg_premium_limits, M0, wi6.a0(null, null, 2131746591, Integer.valueOf(gsVar.B3.f()), Integer.valueOf(gsVar.p1.f()), Integer.valueOf(gsVar.t1.f()), Integer.valueOf(gsVar.u1.f()), 4)));
        arrayList.add(new iw8(14, R.drawable.msg_filled_stories, wi6.M0(2131746568, null), wi6.a0(null, null, 2131746567, new Object[0])));
        arrayList.add(new iw8(1, R.drawable.msg_premium_uploads, wi6.M0(2131746558, null), wi6.M0(2131746557, null)));
        arrayList.add(new iw8(2, R.drawable.msg_premium_speed, wi6.M0(2131746606, null), wi6.M0(2131746605, null)));
        arrayList.add(new iw8(8, R.drawable.msg_premium_voice, wi6.M0(2131746556, null), wi6.M0(2131746555, null)));
        arrayList.add(new iw8(3, R.drawable.msg_premium_ads, wi6.M0(2131746586, null), wi6.M0(2131746585, null)));
        arrayList.add(new iw8(4, R.drawable.msg_premium_reactions, wi6.M0(2131746576, null), wi6.M0(2131746575, null)));
        arrayList.add(new iw8(5, R.drawable.msg_premium_stickers, wi6.M0(2131746570, null), wi6.M0(2131746569, null)));
        arrayList.add(new iw8(11, R.drawable.msg_premium_emoji, wi6.M0(2131746601, null), wi6.M0(2131746600, null)));
        arrayList.add(new iw8(9, R.drawable.menu_premium_tools, wi6.M0(2131746619, null), wi6.M0(2131746618, null)));
        arrayList.add(new iw8(6, R.drawable.msg_premium_badge, wi6.M0(2131746581, null), wi6.M0(2131746580, null)));
        arrayList.add(new iw8(27, R.drawable.filled_messages_paid, wi6.M0(2131746583, null), wi6.M0(2131746582, null)));
        arrayList.add(new iw8(7, R.drawable.msg_premium_avatar, wi6.M0(2131746616, null), wi6.M0(2131746615, null)));
        arrayList.add(new iw8(24, R.drawable.premium_tags, wi6.M0(2131746565, null), wi6.M0(2131746563, null)));
        arrayList.add(new iw8(10, R.drawable.msg_premium_icons, wi6.M0(2131746614, null), wi6.M0(2131746613, null)));
        arrayList.add(new iw8(12, R.drawable.premium_status, wi6.M0(2131746598, null), wi6.M0(2131746597, null)));
        arrayList.add(new iw8(13, R.drawable.msg_premium_translate, wi6.M0(2131746560, null), wi6.M0(2131746559, null)));
        arrayList.add(new iw8(22, R.drawable.premium_wallpaper, wi6.M0(2131746553, null), wi6.M0(2131746552, null)));
        arrayList.add(new iw8(23, R.drawable.premium_colors, wi6.M0(2131746579, null), wi6.M0(2131746578, null)));
        arrayList.add(new iw8(26, R.drawable.menu_premium_seen, wi6.M0(2131746594, null), wi6.M0(2131746593, null)));
        arrayList.add(new iw8(28, R.drawable.filled_premium_business, wi6.M0(2131743729, null), wi6.M0(2131746611, null)));
        arrayList.add(new iw8(38, R.drawable.menu_premium_effects, wi6.M0(2131746603, null), wi6.M0(2131746602, null)));
        arrayList.add(new iw8(39, R.drawable.msg_premium_icons, wi6.M0(2131746562, null), wi6.M0(2131746561, null)));
        arrayList.add(new iw8(41, R.drawable.filled_sharing_off2_24, wi6.M0(2131746572, null), wi6.M0(2131746571, null)));
        arrayList.add(new iw8(42, R.drawable.premium_ai_editor, wi6.M0(2131746621, null), wi6.M0(2131746620, null)));
        arrayList.add(new iw8(43, R.drawable.premium_rich_editor, wi6.M0(2131746574, null), wi6.M0(2131746573, null)));
        SparseIntArray sparseIntArray = u1.G0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((iw8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = l21.a;
                }
            }
        }
        Collections.sort(arrayList, new eh7(u1, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String t0(int i, jw8 jw8Var) {
        String str;
        String e;
        boolean z = l21.a;
        int i2 = 2131743906;
        if (jw8Var != null) {
            if (!l21.b()) {
                jw8Var.a();
                if (jw8Var.g == null) {
                    return wi6.M0(2131748448, null);
                }
            }
            boolean p = znc.h(i).p();
            int i3 = jw8Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? jw8Var.f() : jw8Var.e();
            if (p) {
                i2 = z3 ? 2131743284 : 2131743285;
            } else {
                if (z3) {
                    if (pk7.u1(i).n4.j3.f) {
                        f = jw8Var.e();
                    } else {
                        f = jw8Var.d();
                    }
                } else if (!z2) {
                    f = jw8Var.e();
                } else {
                    if (!pk7.u1(i).n4.j3.f) {
                        return wi6.a0(null, null, 2131743907, jw8Var.d(), wi6.G(jw8Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = jw8Var.e();
                }
                i2 = 2131743912;
            }
            return wi6.a0(null, null, i2, f);
        }
        if (l21.b()) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = uz6.e0(i).E;
            if (tL_help_premiumPromo == null) {
                return wi6.M0(2131743911, null);
            }
            ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList = tL_help_premiumPromo.period_options;
            int size = arrayList.size();
            int i4 = 0;
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = null;
            while (true) {
                if (i4 >= size) {
                    break;
                }
                TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption2 = arrayList.get(i4);
                i4++;
                TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption3 = tL_premiumSubscriptionOption2;
                int i5 = tL_premiumSubscriptionOption3.months;
                if (i5 == 12) {
                    tL_premiumSubscriptionOption = tL_premiumSubscriptionOption3;
                    break;
                }
                if (tL_premiumSubscriptionOption == null && i5 == 1) {
                    tL_premiumSubscriptionOption = tL_premiumSubscriptionOption3;
                }
            }
            if (tL_premiumSubscriptionOption == null) {
                return wi6.M0(2131743911, null);
            }
            if (tL_premiumSubscriptionOption.months != 12) {
                e = mj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
            } else {
                if (!pk7.u1(i).n4.j3.f) {
                    e = mj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
                    return wi6.a0(null, null, i2, e);
                }
                e = mj0.h().e(tL_premiumSubscriptionOption.amount / 12, tL_premiumSubscriptionOption.currency);
            }
            i2 = 2131743912;
            return wi6.a0(null, null, i2, e);
        }
        jz8 jz8Var = mj0.l;
        if (jz8Var != null) {
            ArrayList arrayList2 = jz8Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((iz8) arrayList2.get(0)).b.a;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    hz8 hz8Var = (hz8) obj;
                    if (hz8Var.d.equals("P1M")) {
                        str = hz8Var.a;
                    } else if (hz8Var.d.equals("P1Y")) {
                        if (pk7.u1(i).n4.j3.f) {
                            mj0.h();
                            str = mj0.f(hz8Var.c, 6, hz8Var.b / 12, false);
                        } else {
                            mj0.h();
                            str = mj0.f(hz8Var.c, 6, hz8Var.b, false);
                        }
                    }
                }
                i2 = 2131743912;
                return str != null ? wi6.M0(2131748448, null) : wi6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131743912;
        if (str != null) {
        }
    }

    public static void v0() {
        TLMethod_help_saveAppLog tLMethod_help_saveAppLog = new TLMethod_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(znc.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tLMethod_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(znc.t0).sendRequest(tLMethod_help_saveAppLog, new eh2((byte) 0));
    }

    public static void w0(int i, int i2) {
        TLMethod_help_saveAppLog tLMethod_help_saveAppLog = new TLMethod_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_tap";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        tL_inputAppEvent.data = tL_jsonObject;
        TLRPC.TL_jsonObjectValue tL_jsonObjectValue = new TLRPC.TL_jsonObjectValue();
        String q0 = q0(i2);
        if (q0 != null) {
            TLRPC.TL_jsonString tL_jsonString = new TLRPC.TL_jsonString();
            tL_jsonString.value = q0;
            tL_jsonObjectValue.value = tL_jsonString;
        } else {
            tL_jsonObjectValue.value = new TLRPC.TL_jsonNull();
        }
        tL_jsonObjectValue.key = "item";
        tL_jsonObject.value.add(tL_jsonObjectValue);
        tLMethod_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_help_saveAppLog, new eh2((byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void x0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(znc.t0);
        TLMethod_help_saveAppLog tLMethod_help_saveAppLog = new TLMethod_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = connectionsManager.getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_show";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        tL_inputAppEvent.data = tL_jsonObject;
        TLRPC.TL_jsonObjectValue tL_jsonObjectValue = new TLRPC.TL_jsonObjectValue();
        if (str != null) {
            TLRPC.TL_jsonString tL_jsonString = new TLRPC.TL_jsonString();
            tL_jsonString.value = str;
            tL_jsonNull = tL_jsonString;
        } else {
            tL_jsonNull = new TLRPC.TL_jsonNull();
        }
        tL_jsonObjectValue.key = "source";
        tL_jsonObjectValue.value = tL_jsonNull;
        tL_jsonObject.value.add(tL_jsonObjectValue);
        tLMethod_help_saveAppLog.events.add(tL_inputAppEvent);
        connectionsManager.sendRequest(tLMethod_help_saveAppLog, new eh2((byte) 0));
    }

    public final void A0() {
        ex4 ex4Var;
        if (this.V == null || this.actionBar == null) {
            return;
        }
        boolean z = this.i0;
        int v0 = p0c.v0(null, z ? p0c.A6 : p0c.Ck, false);
        if (v0 != this.u0) {
            this.u0 = v0;
            this.actionBar.K(v0, true);
            this.actionBar.K(v0, false);
        }
        int i = p0c.Ck;
        int p = fp2.p(p0c.v0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.q0 != p) {
            aVar.J(p, false);
        }
        this.W.a.g();
        hw8 hw8Var = this.V;
        if (hw8Var != null) {
            hw8Var.a.setTextColor(p0c.v0(null, z ? p0c.A6 : i, false));
            TextView textView = this.V.b;
            if (z) {
                i = p0c.A6;
            }
            textView.setTextColor(p0c.v0(null, i, false));
            dc4 dc4Var = this.V.d;
            if (dc4Var != null && (ex4Var = dc4Var.b) != null) {
                if (z) {
                    ex4Var.z = p0c.Gk;
                    ex4Var.A = p0c.Hk;
                }
                ex4Var.b();
            }
        }
        y0();
    }

    public final void B0(boolean z) {
        dc4 dc4Var;
        if (z != this.a0) {
            this.a0 = z;
            hw8 hw8Var = this.V;
            if (hw8Var != null && (dc4Var = hw8Var.d) != null) {
                dc4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public final void C0() {
        jw8 jw8Var;
        this.y = -1;
        this.F = -1;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.H = -1;
        this.showAdsRow = -1;
        this.I = -1;
        this.h = 1;
        this.n = true;
        int size = this.b.size() + 1;
        this.h = size;
        this.r = size;
        boolean z = this.h0;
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
        this.E = i4;
        this.h = i4 + 2;
        this.G = i4 + 1;
        if (z && getUserConfig().p()) {
            int i5 = this.h;
            this.H = i5;
            this.showAdsRow = i5 + 1;
            this.h = i5 + 3;
            this.I = i5 + 2;
        }
        bm.X3(this.K, (getUserConfig().p() && ((jw8Var = this.f) == null || jw8Var.a.months >= ((jw8) this.d.get(this.e)).a.months || this.q0)) ? false : true, 1.0f, true, false);
        int M = this.K.getVisibility() == 0 ? bm.M(64.0f) : 0;
        qh4 qh4Var = this.Q;
        qh4Var.M = (this.Y + M) - bm.M(16.0f);
        qh4Var.o1();
        this.Q.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        dc4 dc4Var;
        hw8 hw8Var = this.V;
        return hw8Var == null || (dc4Var = hw8Var.d) == null || !dc4Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 7;
        this.A0 = new jc0(this, b);
        byte b2 = 1;
        this.hasOwnBackground = true;
        byte b3 = 0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int v0 = p0c.v0(null, p0c.xk, false);
        int v02 = p0c.v0(null, p0c.wk, false);
        int i = p0c.vk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{v0, v02, p0c.v0(null, i, false), p0c.v0(null, p0c.uk, false), p0c.v0(null, p0c.tk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new mv8(context, null);
        this.N = new uw8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.h0;
        if (z) {
            r0(i2, arrayList, false);
            r0(this.currentAccount, arrayList2, true);
            bc9.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                uz6.e0(this.currentAccount).o0(tL_inputStickerSetShortName, false);
                e51.a(this.currentAccount).c(null);
                if (getMessagesController().O0.isEmpty()) {
                    getMessagesController().n3();
                }
                x51 d = x51.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        } else {
            s0(i2, arrayList);
        }
        Rect rect = new Rect();
        Drawable e = o40.e(context, R.drawable.sheet_shadow_round);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(p0c.b5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = bm.m;
        this.e0 = new bw8(this, context);
        rwc rwcVar = new rwc(this.e0);
        bw8 bw8Var = this.e0;
        sm0 sm0Var = this.y0;
        sm0Var.h = rwcVar;
        sm0Var.i = bw8Var;
        rwc rwcVar2 = new rwc(this.e0);
        bw8 bw8Var2 = this.e0;
        sm0 sm0Var2 = this.z0;
        sm0Var2.h = rwcVar2;
        sm0Var2.i = bw8Var2;
        bi9 bi9Var = new bi9(context, null);
        this.a = bi9Var;
        bi9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new km0(this, b));
        this.a.J0(new zv8(this, b3));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        bi9 bi9Var2 = this.a;
        qh4 qh4Var = new qh4((bm.M(68.0f) + this.Y) - bm.M(16.0f), this.a);
        this.Q = qh4Var;
        bi9Var2.setLayoutManager(qh4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.l(new eq7(this, (byte) 6));
        this.V = new hw8(this, context);
        v6b v6bVar = new v6b(context);
        this.W = v6bVar;
        v6bVar.c();
        byte b4 = 28;
        if (z) {
            v6b v6bVar2 = this.W;
            if (this.i0) {
                u6b u6bVar = v6bVar2.a;
                u6bVar.q = true;
                u6bVar.J = false;
                u6bVar.H = true;
                u6bVar.I = true;
                u6bVar.k = bm.M(-14.0f);
                u6b u6bVar2 = this.W.a;
                u6bVar2.x = (short) 2000;
                u6bVar2.y = (short) 3000;
                u6bVar2.r = (byte) 16;
                u6bVar2.G = false;
                u6bVar2.N = 28;
                u6bVar2.P = i;
            } else {
                u6b u6bVar3 = v6bVar2.a;
                u6bVar3.I = true;
                u6bVar3.k = bm.M(28.0f);
                u6b u6bVar4 = this.W.a;
                u6bVar4.x = (short) 2000;
                u6bVar4.y = (short) 3000;
                u6bVar4.r = (byte) 16;
                u6bVar4.G = false;
                u6bVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, n6f.c(-2.0f, -1));
        this.e0.addView(this.V, n6f.c(-2.0f, -1));
        this.a.setOnItemClickListener(new wk4(this, (byte) 22));
        this.e0.addView(this.a, n6f.d(-1, -1.0f, xw7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        cv8 cv8Var = new cv8(getResourceProvider(), context, false);
        this.f0 = cv8Var;
        cv8Var.N = true;
        cv8Var.setClickable(false);
        cv8Var.y.setClickable(false);
        cv8Var.setStateListAnimator(null);
        z0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.L.addView(this.f0, n6f.c(-1.0f, -1));
        FrameLayout frameLayout = this.L;
        qm0 c = sm0Var.c(frameLayout, null, false);
        c.q(v7e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        frameLayout.setBackground(c);
        bdf.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, n6f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        ym0 ym0Var = new ym0(sm0Var.c(this.K, null, false));
        ym0Var.b(bm.M(40.0f), false);
        this.w0 = new ym0(sm0Var.c(this.e0, null, false));
        this.K.setBackground(ym0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, n6f.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        tr5 tr5Var = this.parentLayout;
        if (tr5Var == null || !((ActionBarLayout) tr5Var).U0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new bz5(this, b4));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, n6f.e(-1, -2, 48));
        A0();
        C0();
        this.V.d.m(200L);
        if (this.q0) {
            bm.h3(new zv8(this, b2), 400L);
        }
        uz6.e0(this.currentAccount).r1();
        x0(this.j0);
        View view = this.fragmentView;
        e78 e78Var = new e78(this, (byte) 17);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(view, e78Var);
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.r5;
        int i4 = xw7.o5;
        if (i == i3 || i == i4) {
            z0(false);
            this.V.a();
        }
        if (i == xw7.n5 || i == i4) {
            this.V.b();
            this.V.a();
            C0();
            this.a.getAdapter().f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lw3 getEdgeToEdgeSupportMode() {
        return lw3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return rdf.a(new b20(this, (byte) 14), p0c.uk, p0c.vk, p0c.wk, p0c.xk, p0c.yk, p0c.zk, p0c.Ak, p0c.Bk, p0c.Ck, p0c.Ek, p0c.Fk, p0c.Dk, p0c.Ik);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return this.i0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    public final void n0() {
        wt3 wt3Var;
        if (Build.VERSION.SDK_INT < 31 || (wt3Var = this.x0) == null) {
            return;
        }
        this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - bm.M(132.0f), this.fragmentView.getMeasuredWidth(), bm.M(48.0f) + this.fragmentView.getMeasuredHeight());
        wt3Var.g(1, this.B0);
        wt3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        B0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (getMessagesController().P3()) {
            return false;
        }
        xw7.e().b(this, xw7.r5);
        xw7.e().b(this, xw7.n5);
        getNotificationCenter().b(this, xw7.o5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                uf4.I(this.currentAccount).a0(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            y5c.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.e().n(this, xw7.r5);
        xw7.e().n(this, xw7.n5);
        getNotificationCenter().n(this, xw7.o5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        dc4 dc4Var;
        super.onPause();
        hw8 hw8Var = this.V;
        if (hw8Var != null && (dc4Var = hw8Var.d) != null) {
            dc4Var.setDialogVisible(true);
        }
        v6b v6bVar = this.W;
        if (v6bVar != null) {
            v6bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        dc4 dc4Var;
        super.onResume();
        hw8 hw8Var = this.V;
        if (hw8Var != null && (dc4Var = hw8Var.d) != null) {
            dc4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new dz(this, (byte) 18));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(p0c.b5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            v6b v6bVar = this.W;
            if (v6bVar == null || v6bVar.a == null || this.e0 == null) {
                return;
            }
            A0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        Dialog showDialog = super.showDialog(dialog);
        B0(showDialog != null);
        return showDialog;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u0(int i, View view) {
        jw8 jw8Var;
        om omVar;
        mv8 mv8Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
                if (a2 != null) {
                    gxb gxbVar = (gxb) view;
                    gxbVar.setChecked(!gxbVar.d());
                    a2.sponsored_enabled = gxbVar.d();
                    TLMethod_account_toggleSponsoredMessages tLMethod_account_toggleSponsoredMessages = new TLMethod_account_toggleSponsoredMessages();
                    tLMethod_account_toggleSponsoredMessages.enabled = a2.sponsored_enabled;
                    getConnectionsManager().sendRequest(tLMethod_account_toggleSponsoredMessages, new ef5(this, (byte) 18));
                    getMessagesStorage().p2(a2, false);
                    return;
                }
                return;
            }
            if (view instanceof mv8) {
                mv8 mv8Var2 = (mv8) view;
                boolean z = this.h0;
                if (!z || !getUserConfig().p()) {
                    w0(this.currentAccount, mv8Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            jw8Var = (jw8) arrayList.get(this.e);
                            showDialog(new lv8(this, getParentActivity(), this.currentAccount, z, mv8Var2.f.a, false, jw8Var));
                            return;
                        }
                    }
                    jw8Var = null;
                    showDialog(new lv8(this, getParentActivity(), this.currentAccount, z, mv8Var2.f.a, false, jw8Var));
                    return;
                }
                byte b = mv8Var2.f.a;
                if (b == 29) {
                    presentFragment(new bk6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new gc5());
                    return;
                }
                if (b == 33) {
                    me0 me0Var = new me0(null);
                    me0Var.f = -4;
                    presentFragment(me0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new y38());
                    return;
                }
                if (b == 34) {
                    presentFragment(new wi2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new xb9());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", znc.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new bu6(bundle, null));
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
                            presentFragment(new t51());
                            return;
                        }
                        return;
                    }
                }
                Long i5 = moc.i(getUserConfig().f());
                ji7 ji7Var = new ji7(this, mv8Var2, (byte) 8);
                if (this.v0 == null) {
                    zba[] zbaVarArr = new zba[1];
                    boolean z2 = ((float) (mv8Var2.getHeight() + mv8Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = bm.M(330.0f);
                    Point point = bm.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                    om omVar2 = mv8Var2.h;
                    if (omVar2 != null) {
                        Drawable[] drawableArr = omVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof qm) {
                                ((qm) drawable).n(omVar2);
                            }
                            drawableArr[1] = null;
                        }
                        om omVar3 = mv8Var2.h;
                        if (omVar3 != null) {
                            omVar3.f();
                            mv8Var2.c();
                            Rect rect = bm.Q;
                            rect.set(mv8Var2.h.getBounds());
                            int M2 = z2 ? (bm.M(12.0f) + (-rect.centerY())) - min : (-(mv8Var2.getHeight() - rect.centerY())) - bm.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            omVar = omVar3;
                            i2 = M2;
                        } else {
                            omVar = omVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        mv8Var = mv8Var2;
                    } else {
                        omVar = null;
                        mv8Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i6 = i2;
                    cw8 cw8Var = new cw8(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, ji7Var, zbaVarArr);
                    cw8Var.h1 = true;
                    cw8Var.setSelected(i5);
                    cw8Var.setSaveState(3);
                    cw8Var.x(omVar, mv8Var);
                    dw8 dw8Var = new dw8(this, cw8Var);
                    this.v0 = dw8Var;
                    zbaVarArr[0] = dw8Var;
                    dw8Var.showAsDropDown(mv8Var2, 0, i6, 53);
                    zbaVarArr[0].a();
                }
            }
        }
    }

    public final void y0() {
        hw8 hw8Var;
        if (this.e0.getMeasuredWidth() == 0 || this.e0.getMeasuredHeight() == 0 || (hw8Var = this.V) == null || hw8Var.d == null) {
            return;
        }
        if (!this.i0) {
            int measuredWidth = this.e0.getMeasuredWidth();
            int measuredHeight = this.e0.getMeasuredHeight();
            ov8 ov8Var = this.n0;
            ov8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), ov8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
            return;
        }
        int f = fp2.f(0.5f, getThemedColor(p0c.vk), getThemedColor(p0c.b5));
        dc4 dc4Var = this.s0;
        dc4 dc4Var2 = this.V.d;
        if (dc4Var == dc4Var2 && this.t0 == f) {
            return;
        }
        this.s0 = dc4Var2;
        this.t0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.V.d.setBackgroundBitmap(createBitmap);
    }

    public final void z0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((jw8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                byte b = 0;
                if (wi6.a0) {
                    z = false;
                }
                if (!l21.b() && (!mj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((jw8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(wi6.M0(2131748448, null), null, z);
                    this.L.setOnClickListener(new f20((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.f0.b(t0(this.currentAccount, (jw8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new aw8(this, b));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}

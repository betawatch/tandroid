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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements nt7 {
    public ks0 A0;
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
    public nr8 M;
    public us8 N;
    public int O;
    public int P;
    public wg4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public hs8 V;
    public k2b W;
    public boolean X;
    public int Y;
    public int Z;
    public td9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public bs8 e0;
    public js8 f;
    public dr8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final pr8 n0;
    public final pr8 o0;
    public nu5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public ib4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public ds8 v0;
    public int w;
    public pm0 w0;
    public int x;
    public final ws3 x0;
    public int y;
    public final jm0 y0;
    public final jm0 z0;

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
        this.n0 = new pr8(lvb.Gk, lvb.Hk, lvb.Ik, lvb.Jk, null);
        this.p0 = nu5.e;
        pr8 pr8Var = new pr8(lvb.Ck, lvb.Dk, -1, -1, null);
        this.o0 = pr8Var;
        pr8Var.m = true;
        pr8Var.o = 0.0f;
        pr8Var.p = 0.0f;
        pr8Var.q = 1.0f;
        pr8Var.b = 0.0f;
        pr8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!lvb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        nm4 nm4Var = new nm4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            ws3 ws3Var = new ws3(true);
            this.x0 = ws3Var;
            k35 k35Var = new k35(null);
            k35Var.d = ws3Var;
            k35Var.e = -3;
            k35Var.f = nm4Var;
            this.y0 = new jm0(k35Var, k35Var, k35Var);
        } else {
            this.x0 = null;
            this.y0 = new jm0(nm4Var, nm4Var, nm4Var);
        }
        this.z0 = new jm0(nm4Var, nm4Var, nm4Var);
    }

    public static void o0(org.telegram.ui.ActionBar.e eVar, js8 js8Var, String str, dj0 dj0Var) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = e21.a;
        int currentAccount = eVar == null ? nic.t0 : eVar.getCurrentAccount();
        if (kh7.s1(currentAccount).x2()) {
            i5.b(currentAccount);
            return;
        }
        if (js8Var == null && (tL_help_premiumPromo = sw6.d0(currentAccount).E) != null) {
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
                    js8Var = new js8(tL_premiumSubscriptionOption3);
                } else if (i2 == 12) {
                    js8Var = new js8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        js8 js8Var2 = js8Var;
        u0();
        if (!e21.b()) {
            nv8 nv8Var = bj0.l;
            if (nv8Var == null || nv8Var.h.isEmpty()) {
                return;
            }
            if (js8Var2.f == null) {
                js8Var2.f = bj0.l;
            }
            js8Var2.a();
            if (js8Var2.g == null) {
                return;
            }
            bj0.h().p("subs", new nn((Object) eVar, currentAccount, (Object) dj0Var, (Object) js8Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.H1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (js8Var2 != null && (tL_premiumSubscriptionOption = js8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.X0 = true;
                }
                l11.u(launchActivity, js8Var2.a.bot_url);
                return;
            }
            kh7 s1 = kh7.s1(currentAccount);
            if (TextUtils.isEmpty(s1.n4.P0.f)) {
                if (TextUtils.isEmpty(s1.n4.R0.f)) {
                    return;
                }
                launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + s1.n4.R0.f)), null);
                return;
            }
            launchActivity.X0 = true;
            launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + s1.n4.P0.f + "?start=" + str)), null);
        }
    }

    public static String p0(int i) {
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
            case rt7.S /* 30 */:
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

    public static void q0(int i, ArrayList arrayList, boolean z) {
        kh7 s1 = kh7.s1(i);
        SparseIntArray sparseIntArray = s1.H0;
        if (z) {
            arrayList.add(new is8(12, R.drawable.filled_premium_status2, ag6.M0(2131746692, null), ag6.M0(2131746691, null)));
            arrayList.add(new is8(35, R.drawable.premium_tags, ag6.M0(2131746678, null), ag6.M0(2131746677, null)));
            arrayList.add(new is8(14, R.drawable.filled_premium_camera, ag6.M0(2131746690, null), ag6.M0(2131746689, null)));
        } else {
            arrayList.add(new is8(29, R.drawable.filled_location, ag6.M0(2131746729, null), ag6.M0(2131746728, null)));
            arrayList.add(new is8(30, R.drawable.filled_premium_hours, ag6.M0(2131746727, null), ag6.M0(2131746726, null)));
            arrayList.add(new is8(31, R.drawable.filled_open_message, ag6.M0(2131746725, null), ag6.M0(2131746724, null)));
            arrayList.add(new is8(32, R.drawable.premium_status, ag6.M0(2131746733, null), ag6.M0(2131746732, null)));
            arrayList.add(new is8(33, R.drawable.filled_premium_away, ag6.M0(2131746740, null), ag6.M0(2131746739, null)));
            arrayList.add(new is8(34, R.drawable.filled_premium_bots, ag6.M0(2131746735, null), ag6.M0(2131746734, null)));
            arrayList.add(new is8(37, R.drawable.filled_premium_chatlink, ag6.M0(2131746738, null), ag6.M0(2131746737, null)));
            arrayList.add(new is8(36, R.drawable.filled_premium_intro, ag6.M0(2131746731, null), ag6.M0(2131746730, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((is8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = e21.a;
                }
            }
        }
        Collections.sort(arrayList, new yd7(s1, (byte) 3));
    }

    public static void r0(int i, ArrayList arrayList) {
        kh7 s1 = kh7.s1(i);
        String M0 = ag6.M0(2131746674, null);
        tr trVar = s1.n4;
        byte b = 4;
        arrayList.add(new is8(0, R.drawable.msg_premium_limits, M0, ag6.a0(null, null, 2131746673, Integer.valueOf(trVar.x3.f()), Integer.valueOf(trVar.l1.f()), Integer.valueOf(trVar.p1.f()), Integer.valueOf(trVar.q1.f()), 4)));
        arrayList.add(new is8(14, R.drawable.msg_filled_stories, ag6.M0(2131746650, null), ag6.a0(null, null, 2131746649, new Object[0])));
        arrayList.add(new is8(1, R.drawable.msg_premium_uploads, ag6.M0(2131746640, null), ag6.M0(2131746639, null)));
        arrayList.add(new is8(2, R.drawable.msg_premium_speed, ag6.M0(2131746688, null), ag6.M0(2131746687, null)));
        arrayList.add(new is8(8, R.drawable.msg_premium_voice, ag6.M0(2131746638, null), ag6.M0(2131746637, null)));
        arrayList.add(new is8(3, R.drawable.msg_premium_ads, ag6.M0(2131746668, null), ag6.M0(2131746667, null)));
        arrayList.add(new is8(4, R.drawable.msg_premium_reactions, ag6.M0(2131746658, null), ag6.M0(2131746657, null)));
        arrayList.add(new is8(5, R.drawable.msg_premium_stickers, ag6.M0(2131746652, null), ag6.M0(2131746651, null)));
        arrayList.add(new is8(11, R.drawable.msg_premium_emoji, ag6.M0(2131746683, null), ag6.M0(2131746682, null)));
        arrayList.add(new is8(9, R.drawable.menu_premium_tools, ag6.M0(2131746701, null), ag6.M0(2131746700, null)));
        arrayList.add(new is8(6, R.drawable.msg_premium_badge, ag6.M0(2131746663, null), ag6.M0(2131746662, null)));
        arrayList.add(new is8(27, R.drawable.filled_messages_paid, ag6.M0(2131746665, null), ag6.M0(2131746664, null)));
        arrayList.add(new is8(7, R.drawable.msg_premium_avatar, ag6.M0(2131746698, null), ag6.M0(2131746697, null)));
        arrayList.add(new is8(24, R.drawable.premium_tags, ag6.M0(2131746647, null), ag6.M0(2131746645, null)));
        arrayList.add(new is8(10, R.drawable.msg_premium_icons, ag6.M0(2131746696, null), ag6.M0(2131746695, null)));
        arrayList.add(new is8(12, R.drawable.premium_status, ag6.M0(2131746680, null), ag6.M0(2131746679, null)));
        arrayList.add(new is8(13, R.drawable.msg_premium_translate, ag6.M0(2131746642, null), ag6.M0(2131746641, null)));
        arrayList.add(new is8(22, R.drawable.premium_wallpaper, ag6.M0(2131746635, null), ag6.M0(2131746634, null)));
        arrayList.add(new is8(23, R.drawable.premium_colors, ag6.M0(2131746661, null), ag6.M0(2131746660, null)));
        arrayList.add(new is8(26, R.drawable.menu_premium_seen, ag6.M0(2131746676, null), ag6.M0(2131746675, null)));
        arrayList.add(new is8(28, R.drawable.filled_premium_business, ag6.M0(2131743846, null), ag6.M0(2131746693, null)));
        arrayList.add(new is8(38, R.drawable.menu_premium_effects, ag6.M0(2131746685, null), ag6.M0(2131746684, null)));
        arrayList.add(new is8(39, R.drawable.msg_premium_icons, ag6.M0(2131746644, null), ag6.M0(2131746643, null)));
        arrayList.add(new is8(41, R.drawable.filled_sharing_off2_24, ag6.M0(2131746654, null), ag6.M0(2131746653, null)));
        arrayList.add(new is8(42, R.drawable.premium_ai_editor, ag6.M0(2131746703, null), ag6.M0(2131746702, null)));
        arrayList.add(new is8(43, R.drawable.premium_rich_editor, ag6.M0(2131746656, null), ag6.M0(2131746655, null)));
        SparseIntArray sparseIntArray = s1.G0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((is8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = e21.a;
                }
            }
        }
        Collections.sort(arrayList, new yd7(s1, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String s0(int i, js8 js8Var) {
        String str;
        String e;
        boolean z = e21.a;
        int i2 = 2131744023;
        if (js8Var != null) {
            if (!e21.b()) {
                js8Var.a();
                if (js8Var.g == null) {
                    return ag6.M0(2131748522, null);
                }
            }
            boolean p = nic.h(i).p();
            int i3 = js8Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? js8Var.f() : js8Var.e();
            if (p) {
                i2 = z3 ? 2131743403 : 2131743404;
            } else {
                if (z3) {
                    if (kh7.s1(i).n4.f3.f) {
                        f = js8Var.e();
                    } else {
                        f = js8Var.d();
                    }
                } else if (!z2) {
                    f = js8Var.e();
                } else {
                    if (!kh7.s1(i).n4.f3.f) {
                        return ag6.a0(null, null, 2131744024, js8Var.d(), ag6.G(js8Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = js8Var.e();
                }
                i2 = 2131744029;
            }
            return ag6.a0(null, null, i2, f);
        }
        if (e21.b()) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = sw6.d0(i).E;
            if (tL_help_premiumPromo == null) {
                return ag6.M0(2131744028, null);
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
                return ag6.M0(2131744028, null);
            }
            if (tL_premiumSubscriptionOption.months != 12) {
                e = bj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
            } else {
                if (!kh7.s1(i).n4.f3.f) {
                    e = bj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
                    return ag6.a0(null, null, i2, e);
                }
                e = bj0.h().e(tL_premiumSubscriptionOption.amount / 12, tL_premiumSubscriptionOption.currency);
            }
            i2 = 2131744029;
            return ag6.a0(null, null, i2, e);
        }
        nv8 nv8Var = bj0.l;
        if (nv8Var != null) {
            ArrayList arrayList2 = nv8Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((mv8) arrayList2.get(0)).b.a;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    lv8 lv8Var = (lv8) obj;
                    if (lv8Var.d.equals("P1M")) {
                        str = lv8Var.a;
                    } else if (lv8Var.d.equals("P1Y")) {
                        if (kh7.s1(i).n4.f3.f) {
                            bj0.h();
                            str = bj0.f(lv8Var.c, 6, lv8Var.b / 12, false);
                        } else {
                            bj0.h();
                            str = bj0.f(lv8Var.c, 6, lv8Var.b, false);
                        }
                    }
                }
                i2 = 2131744029;
                return str != null ? ag6.M0(2131748522, null) : ag6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131744029;
        if (str != null) {
        }
    }

    public static void u0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(nic.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(nic.t0).sendRequest(tL_help_saveAppLog, new ng2((byte) 0));
    }

    public static void v0(int i, int i2) {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_tap";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        tL_inputAppEvent.data = tL_jsonObject;
        TLRPC.TL_jsonObjectValue tL_jsonObjectValue = new TLRPC.TL_jsonObjectValue();
        String p0 = p0(i2);
        if (p0 != null) {
            TLRPC.TL_jsonString tL_jsonString = new TLRPC.TL_jsonString();
            tL_jsonString.value = p0;
            tL_jsonObjectValue.value = tL_jsonString;
        } else {
            tL_jsonObjectValue.value = new TLRPC.TL_jsonNull();
        }
        tL_jsonObjectValue.key = "item";
        tL_jsonObject.value.add(tL_jsonObjectValue);
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(i).sendRequest(tL_help_saveAppLog, new ng2((byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void w0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(nic.t0);
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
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
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        connectionsManager.sendRequest(tL_help_saveAppLog, new ng2((byte) 0));
    }

    public final void A0(boolean z) {
        ib4 ib4Var;
        if (z != this.a0) {
            this.a0 = z;
            hs8 hs8Var = this.V;
            if (hs8Var != null && (ib4Var = hs8Var.d) != null) {
                ib4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public final void B0() {
        js8 js8Var;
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
        pl.V3(this.K, (getUserConfig().p() && ((js8Var = this.f) == null || js8Var.a.months >= ((js8) this.d.get(this.e)).a.months || this.q0)) ? false : true, 1.0f, true, false);
        int M = this.K.getVisibility() == 0 ? pl.M(64.0f) : 0;
        wg4 wg4Var = this.Q;
        wg4Var.M = (this.Y + M) - pl.M(16.0f);
        wg4Var.o1();
        this.Q.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        ib4 ib4Var;
        hs8 hs8Var = this.V;
        return hs8Var == null || (ib4Var = hs8Var.d) == null || !ib4Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.A0 = new ks0(this, (byte) 6);
        byte b = 1;
        this.hasOwnBackground = true;
        byte b2 = 0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int w0 = lvb.w0(null, lvb.Fk, false);
        int w02 = lvb.w0(null, lvb.Ek, false);
        int i = lvb.Dk;
        int[] iArr = {w0, w02, lvb.w0(null, i, false), lvb.w0(null, lvb.Ck, false), lvb.w0(null, lvb.Bk, false)};
        byte b3 = 5;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, iArr, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new nr8(context, null);
        this.N = new us8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.h0;
        if (z) {
            q0(i2, arrayList, false);
            q0(this.currentAccount, arrayList2, true);
            u79.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                sw6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
                x41.a(this.currentAccount).c(null);
                if (getMessagesController().O0.isEmpty()) {
                    getMessagesController().l3();
                }
                q51 d = q51.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        } else {
            r0(i2, arrayList);
        }
        Rect rect = new Rect();
        Drawable e = a10.e(context, R.drawable.sheet_shadow_round);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(lvb.h5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = pl.m;
        this.e0 = new bs8(this, context);
        pqc pqcVar = new pqc(this.e0);
        bs8 bs8Var = this.e0;
        jm0 jm0Var = this.y0;
        jm0Var.h = pqcVar;
        jm0Var.i = bs8Var;
        pqc pqcVar2 = new pqc(this.e0);
        bs8 bs8Var2 = this.e0;
        jm0 jm0Var2 = this.z0;
        jm0Var2.h = pqcVar2;
        jm0Var2.i = bs8Var2;
        td9 td9Var = new td9(context, null);
        this.a = td9Var;
        td9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new bm0(this, (byte) 7));
        this.a.H0(new as8(this, b2));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        td9 td9Var2 = this.a;
        wg4 wg4Var = new wg4((pl.M(68.0f) + this.Y) - pl.M(16.0f), this.a);
        this.Q = wg4Var;
        td9Var2.setLayoutManager(wg4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.j(new qr7(this, b3));
        this.V = new hs8(this, context);
        k2b k2bVar = new k2b(context);
        this.W = k2bVar;
        k2bVar.c();
        if (z) {
            k2b k2bVar2 = this.W;
            if (this.i0) {
                j2b j2bVar = k2bVar2.a;
                j2bVar.q = true;
                j2bVar.J = false;
                j2bVar.H = true;
                j2bVar.I = true;
                j2bVar.k = pl.M(-14.0f);
                j2b j2bVar2 = this.W.a;
                j2bVar2.x = (short) 2000;
                j2bVar2.y = (short) 3000;
                j2bVar2.r = (byte) 16;
                j2bVar2.G = false;
                j2bVar2.N = 28;
                j2bVar2.P = i;
            } else {
                j2b j2bVar3 = k2bVar2.a;
                j2bVar3.I = true;
                j2bVar3.k = pl.M(28.0f);
                j2b j2bVar4 = this.W.a;
                j2bVar4.x = (short) 2000;
                j2bVar4.y = (short) 3000;
                j2bVar4.r = (byte) 16;
                j2bVar4.G = false;
                j2bVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, j0f.c(-2.0f, -1));
        this.e0.addView(this.V, j0f.c(-2.0f, -1));
        this.a.setOnItemClickListener(new fk4(this, (byte) 21));
        this.e0.addView(this.a, j0f.d(-1, -1.0f, rt7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        dr8 dr8Var = new dr8(getResourceProvider(), context, false);
        this.f0 = dr8Var;
        dr8Var.L = true;
        dr8Var.setClickable(false);
        dr8Var.w.setClickable(false);
        dr8Var.setStateListAnimator(null);
        y0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        this.L.addView(this.f0, j0f.c(-1.0f, -1));
        FrameLayout frameLayout = this.L;
        hm0 c = jm0Var.c(frameLayout, null, false);
        c.q(x1e.j(this.resourceProvider));
        c.s(pl.M(28.0f));
        c.r(pl.M(5.0f));
        frameLayout.setBackground(c);
        x6f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, j0f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        pm0 pm0Var = new pm0(jm0Var.c(this.K, null, false));
        pm0Var.b(pl.M(40.0f), false);
        this.w0 = new pm0(jm0Var.c(this.e0, null, false));
        this.K.setBackground(pm0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, j0f.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        zo5 zo5Var = this.parentLayout;
        if (zo5Var == null || !((ActionBarLayout) zo5Var).U0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, j0f.e(-1, -2, 48));
        z0();
        B0();
        this.V.d.m(200L);
        if (this.q0) {
            pl.f3(new as8(this, b), 400L);
        }
        sw6.d0(this.currentAccount).q1();
        w0(this.j0);
        View view = this.fragmentView;
        r58 r58Var = new r58((Object) this, (byte) 14);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(view, r58Var);
        return this.fragmentView;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.o5;
        int i4 = rt7.l5;
        if (i == i3 || i == i4) {
            y0(false);
            this.V.a();
        }
        if (i == rt7.k5 || i == i4) {
            this.V.b();
            this.V.a();
            B0();
            this.a.getAdapter().f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final nv3 getEdgeToEdgeSupportMode() {
        return nv3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return m7f.a(new s10(this, (byte) 14), lvb.Ck, lvb.Dk, lvb.Ek, lvb.Fk, lvb.Gk, lvb.Hk, lvb.Ik, lvb.Jk, lvb.Kk, lvb.Mk, lvb.Nk, lvb.Lk, lvb.Qk);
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
        ws3 ws3Var;
        if (Build.VERSION.SDK_INT < 31 || (ws3Var = this.x0) == null) {
            return;
        }
        this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - pl.M(132.0f), this.fragmentView.getMeasuredWidth(), pl.M(48.0f) + this.fragmentView.getMeasuredHeight());
        ws3Var.g(1, this.B0);
        ws3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        A0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (getMessagesController().N3()) {
            return false;
        }
        rt7.e().b(this, rt7.o5);
        rt7.e().b(this, rt7.k5);
        getNotificationCenter().b(this, rt7.l5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                ze4.H(this.currentAccount).Z(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            j0c.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.e().n(this, rt7.o5);
        rt7.e().n(this, rt7.k5);
        getNotificationCenter().n(this, rt7.l5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        ib4 ib4Var;
        super.onPause();
        hs8 hs8Var = this.V;
        if (hs8Var != null && (ib4Var = hs8Var.d) != null) {
            ib4Var.setDialogVisible(true);
        }
        k2b k2bVar = this.W;
        if (k2bVar != null) {
            k2bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        ib4 ib4Var;
        super.onResume();
        hs8 hs8Var = this.V;
        if (hs8Var != null && (ib4Var = hs8Var.d) != null) {
            ib4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new ty(this, (byte) 16));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(lvb.h5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            k2b k2bVar = this.W;
            if (k2bVar == null || k2bVar.a == null || this.e0 == null) {
                return;
            }
            z0();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        Dialog showDialog = super.showDialog(dialog);
        A0(showDialog != null);
        return showDialog;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t0(int i, View view) {
        js8 js8Var;
        cm cmVar;
        nr8 nr8Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
                if (Y1 != null) {
                    dsb dsbVar = (dsb) view;
                    dsbVar.setChecked(!dsbVar.d());
                    Y1.sponsored_enabled = dsbVar.d();
                    TL_account.toggleSponsoredMessages togglesponsoredmessages = new TL_account.toggleSponsoredMessages();
                    togglesponsoredmessages.enabled = Y1.sponsored_enabled;
                    getConnectionsManager().sendRequest(togglesponsoredmessages, new p55(this, (byte) 21));
                    getMessagesStorage().m2(Y1, false);
                    return;
                }
                return;
            }
            if (view instanceof nr8) {
                nr8 nr8Var2 = (nr8) view;
                boolean z = this.h0;
                if (!z || !getUserConfig().p()) {
                    v0(this.currentAccount, nr8Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            js8Var = (js8) arrayList.get(this.e);
                            showDialog(new mr8(this, getParentActivity(), this.currentAccount, z, nr8Var2.f.a, false, js8Var));
                            return;
                        }
                    }
                    js8Var = null;
                    showDialog(new mr8(this, getParentActivity(), this.currentAccount, z, nr8Var2.f.a, false, js8Var));
                    return;
                }
                byte b = nr8Var2.f.a;
                if (b == 29) {
                    presentFragment(new fh6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new s95());
                    return;
                }
                if (b == 33) {
                    be0 be0Var = new be0(null);
                    be0Var.f = -4;
                    presentFragment(be0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new b08());
                    return;
                }
                if (b == 34) {
                    presentFragment(new bi2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new q79());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", nic.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new pq6(bundle, null));
                    return;
                }
                if (b != 12) {
                    if (b == 35) {
                        FiltersSetupActivity filtersSetupActivity = new FiltersSetupActivity();
                        filtersSetupActivity.f = true;
                        presentFragment(filtersSetupActivity);
                        return;
                    } else if (b == 36) {
                        presentFragment(new f51());
                        return;
                    } else {
                        if (b == 37) {
                            presentFragment(new m51());
                            return;
                        }
                        return;
                    }
                }
                Long i5 = bjc.i(getUserConfig().f());
                xe7 xe7Var = new xe7(this, nr8Var2, (byte) 8);
                if (this.v0 == null) {
                    w7a[] w7aVarArr = new w7a[1];
                    boolean z2 = ((float) (nr8Var2.getHeight() + nr8Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = pl.M(330.0f);
                    Point point = pl.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(pl.M(324.0f), point.x * 0.95f);
                    cm cmVar2 = nr8Var2.h;
                    if (cmVar2 != null) {
                        Drawable[] drawableArr = cmVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof em) {
                                ((em) drawable).n(cmVar2);
                            }
                            drawableArr[1] = null;
                        }
                        cm cmVar3 = nr8Var2.h;
                        if (cmVar3 != null) {
                            cmVar3.f();
                            nr8Var2.c();
                            Rect rect = pl.Q;
                            rect.set(nr8Var2.h.getBounds());
                            int M2 = z2 ? (pl.M(12.0f) + (-rect.centerY())) - min : (-(nr8Var2.getHeight() - rect.centerY())) - pl.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            cmVar = cmVar3;
                            i2 = M2;
                        } else {
                            cmVar = cmVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        nr8Var = nr8Var2;
                    } else {
                        cmVar = null;
                        nr8Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i6 = i2;
                    cs8 cs8Var = new cs8(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, xe7Var, w7aVarArr);
                    cs8Var.h1 = true;
                    cs8Var.setSelected(i5);
                    cs8Var.setSaveState(3);
                    cs8Var.y(cmVar, nr8Var);
                    ds8 ds8Var = new ds8(this, cs8Var);
                    this.v0 = ds8Var;
                    w7aVarArr[0] = ds8Var;
                    ds8Var.showAsDropDown(nr8Var2, 0, i6, 53);
                    w7aVarArr[0].a();
                }
            }
        }
    }

    public final void x0() {
        hs8 hs8Var;
        if (this.e0.getMeasuredWidth() == 0 || this.e0.getMeasuredHeight() == 0 || (hs8Var = this.V) == null || hs8Var.d == null) {
            return;
        }
        if (!this.i0) {
            int measuredWidth = this.e0.getMeasuredWidth();
            int measuredHeight = this.e0.getMeasuredHeight();
            pr8 pr8Var = this.n0;
            pr8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), pr8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
            return;
        }
        int f = mo2.f(0.5f, getThemedColor(lvb.Dk), getThemedColor(lvb.h5));
        ib4 ib4Var = this.s0;
        ib4 ib4Var2 = this.V.d;
        if (ib4Var == ib4Var2 && this.t0 == f) {
            return;
        }
        this.s0 = ib4Var2;
        this.t0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.V.d.setBackgroundBitmap(createBitmap);
    }

    public final void y0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((js8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (ag6.a0) {
                    z = false;
                }
                if (!e21.b() && (!bj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((js8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(ag6.M0(2131748522, null), null, z);
                    this.L.setOnClickListener(new w10((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.f0.b(s0(this.currentAccount, (js8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new is7(this, (byte) 26));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void z0() {
        zv4 zv4Var;
        if (this.V == null || this.actionBar == null) {
            return;
        }
        boolean z = this.i0;
        int w0 = lvb.w0(null, z ? lvb.G6 : lvb.Kk, false);
        if (w0 != this.u0) {
            this.u0 = w0;
            this.actionBar.L(w0, true);
            this.actionBar.L(w0, false);
        }
        int i = lvb.Kk;
        int o = mo2.o(lvb.w0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.q0 != o) {
            aVar.K(o, false);
        }
        this.W.a.g();
        hs8 hs8Var = this.V;
        if (hs8Var != null) {
            hs8Var.a.setTextColor(lvb.w0(null, z ? lvb.G6 : i, false));
            TextView textView = this.V.b;
            if (z) {
                i = lvb.G6;
            }
            textView.setTextColor(lvb.w0(null, i, false));
            ib4 ib4Var = this.V.d;
            if (ib4Var != null && (zv4Var = ib4Var.b) != null) {
                if (z) {
                    zv4Var.z = lvb.Ok;
                    zv4Var.A = lvb.Pk;
                }
                zv4Var.b();
            }
        }
        x0();
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}

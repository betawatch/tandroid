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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements nv7 {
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
    public st8 M;
    public av8 N;
    public int O;
    public int P;
    public sh4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public mu8 V;
    public z4b W;
    public boolean X;
    public int Y;
    public int Z;
    public dg9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public gu8 e0;
    public ou8 f;
    public it8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final ut8 n0;
    public final ut8 o0;
    public uw5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public fc4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public iu8 v0;
    public int w;
    public an0 w0;
    public int x;
    public final st3 x0;
    public int y;
    public final tm0 y0;
    public final tm0 z0;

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
        this.n0 = new ut8(cyb.yk, cyb.zk, cyb.Ak, cyb.Bk, null);
        this.p0 = uw5.e;
        ut8 ut8Var = new ut8(cyb.uk, cyb.vk, -1, -1, null);
        this.o0 = ut8Var;
        ut8Var.m = true;
        ut8Var.o = 0.0f;
        ut8Var.p = 0.0f;
        ut8Var.q = 1.0f;
        ut8Var.b = 0.0f;
        ut8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!cyb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        qq4 qq4Var = new qq4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            st3 st3Var = new st3(true);
            this.x0 = st3Var;
            m55 m55Var = new m55(null);
            m55Var.d = st3Var;
            m55Var.e = -3;
            m55Var.f = qq4Var;
            this.y0 = new tm0(m55Var, m55Var, m55Var);
        } else {
            this.x0 = null;
            this.y0 = new tm0(qq4Var, qq4Var, qq4Var);
        }
        this.z0 = new tm0(qq4Var, qq4Var, qq4Var);
    }

    public static void p0(org.telegram.ui.ActionBar.e eVar, ou8 ou8Var, String str, oj0 oj0Var) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = o21.a;
        int currentAccount = eVar == null ? dlc.t0 : eVar.getCurrentAccount();
        if (lj7.s1(currentAccount).x2()) {
            i5.b(currentAccount);
            return;
        }
        if (ou8Var == null && (tL_help_premiumPromo = py6.d0(currentAccount).E) != null) {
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
                    ou8Var = new ou8(tL_premiumSubscriptionOption3);
                } else if (i2 == 12) {
                    ou8Var = new ou8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        ou8 ou8Var2 = ou8Var;
        v0();
        if (!o21.b()) {
            rx8 rx8Var = mj0.l;
            if (rx8Var == null || rx8Var.h.isEmpty()) {
                return;
            }
            if (ou8Var2.f == null) {
                ou8Var2.f = mj0.l;
            }
            ou8Var2.a();
            if (ou8Var2.g == null) {
                return;
            }
            mj0.h().p("subs", new ao((Object) eVar, currentAccount, (Object) oj0Var, (Object) ou8Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.I1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (ou8Var2 != null && (tL_premiumSubscriptionOption = ou8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.X0 = true;
                }
                v11.u(launchActivity, ou8Var2.a.bot_url);
                return;
            }
            lj7 s1 = lj7.s1(currentAccount);
            if (TextUtils.isEmpty(s1.n4.N0.f)) {
                if (TextUtils.isEmpty(s1.n4.P0.f)) {
                    return;
                }
                launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + s1.n4.P0.f)), null);
                return;
            }
            launchActivity.X0 = true;
            launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + s1.n4.N0.f + "?start=" + str)), null);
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
            case rv7.S /* 30 */:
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
        lj7 s1 = lj7.s1(i);
        SparseIntArray sparseIntArray = s1.H0;
        if (z) {
            arrayList.add(new nu8(12, R.drawable.filled_premium_status2, hi6.M0(2131746660, null), hi6.M0(2131746659, null)));
            arrayList.add(new nu8(35, R.drawable.premium_tags, hi6.M0(2131746646, null), hi6.M0(2131746645, null)));
            arrayList.add(new nu8(14, R.drawable.filled_premium_camera, hi6.M0(2131746658, null), hi6.M0(2131746657, null)));
        } else {
            arrayList.add(new nu8(29, R.drawable.filled_location, hi6.M0(2131746697, null), hi6.M0(2131746696, null)));
            arrayList.add(new nu8(30, R.drawable.filled_premium_hours, hi6.M0(2131746695, null), hi6.M0(2131746694, null)));
            arrayList.add(new nu8(31, R.drawable.filled_open_message, hi6.M0(2131746693, null), hi6.M0(2131746692, null)));
            arrayList.add(new nu8(32, R.drawable.premium_status, hi6.M0(2131746701, null), hi6.M0(2131746700, null)));
            arrayList.add(new nu8(33, R.drawable.filled_premium_away, hi6.M0(2131746708, null), hi6.M0(2131746707, null)));
            arrayList.add(new nu8(34, R.drawable.filled_premium_bots, hi6.M0(2131746703, null), hi6.M0(2131746702, null)));
            arrayList.add(new nu8(37, R.drawable.filled_premium_chatlink, hi6.M0(2131746706, null), hi6.M0(2131746705, null)));
            arrayList.add(new nu8(36, R.drawable.filled_premium_intro, hi6.M0(2131746699, null), hi6.M0(2131746698, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((nu8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = o21.a;
                }
            }
        }
        Collections.sort(arrayList, new wf7(s1, (byte) 3));
    }

    public static void s0(int i, ArrayList arrayList) {
        lj7 s1 = lj7.s1(i);
        String M0 = hi6.M0(2131746642, null);
        gs gsVar = s1.n4;
        byte b = 4;
        arrayList.add(new nu8(0, R.drawable.msg_premium_limits, M0, hi6.a0(null, null, 2131746641, Integer.valueOf(gsVar.v3.f()), Integer.valueOf(gsVar.j1.f()), Integer.valueOf(gsVar.n1.f()), Integer.valueOf(gsVar.o1.f()), 4)));
        arrayList.add(new nu8(14, R.drawable.msg_filled_stories, hi6.M0(2131746618, null), hi6.a0(null, null, 2131746617, new Object[0])));
        arrayList.add(new nu8(1, R.drawable.msg_premium_uploads, hi6.M0(2131746608, null), hi6.M0(2131746607, null)));
        arrayList.add(new nu8(2, R.drawable.msg_premium_speed, hi6.M0(2131746656, null), hi6.M0(2131746655, null)));
        arrayList.add(new nu8(8, R.drawable.msg_premium_voice, hi6.M0(2131746606, null), hi6.M0(2131746605, null)));
        arrayList.add(new nu8(3, R.drawable.msg_premium_ads, hi6.M0(2131746636, null), hi6.M0(2131746635, null)));
        arrayList.add(new nu8(4, R.drawable.msg_premium_reactions, hi6.M0(2131746626, null), hi6.M0(2131746625, null)));
        arrayList.add(new nu8(5, R.drawable.msg_premium_stickers, hi6.M0(2131746620, null), hi6.M0(2131746619, null)));
        arrayList.add(new nu8(11, R.drawable.msg_premium_emoji, hi6.M0(2131746651, null), hi6.M0(2131746650, null)));
        arrayList.add(new nu8(9, R.drawable.menu_premium_tools, hi6.M0(2131746669, null), hi6.M0(2131746668, null)));
        arrayList.add(new nu8(6, R.drawable.msg_premium_badge, hi6.M0(2131746631, null), hi6.M0(2131746630, null)));
        arrayList.add(new nu8(27, R.drawable.filled_messages_paid, hi6.M0(2131746633, null), hi6.M0(2131746632, null)));
        arrayList.add(new nu8(7, R.drawable.msg_premium_avatar, hi6.M0(2131746666, null), hi6.M0(2131746665, null)));
        arrayList.add(new nu8(24, R.drawable.premium_tags, hi6.M0(2131746615, null), hi6.M0(2131746613, null)));
        arrayList.add(new nu8(10, R.drawable.msg_premium_icons, hi6.M0(2131746664, null), hi6.M0(2131746663, null)));
        arrayList.add(new nu8(12, R.drawable.premium_status, hi6.M0(2131746648, null), hi6.M0(2131746647, null)));
        arrayList.add(new nu8(13, R.drawable.msg_premium_translate, hi6.M0(2131746610, null), hi6.M0(2131746609, null)));
        arrayList.add(new nu8(22, R.drawable.premium_wallpaper, hi6.M0(2131746603, null), hi6.M0(2131746602, null)));
        arrayList.add(new nu8(23, R.drawable.premium_colors, hi6.M0(2131746629, null), hi6.M0(2131746628, null)));
        arrayList.add(new nu8(26, R.drawable.menu_premium_seen, hi6.M0(2131746644, null), hi6.M0(2131746643, null)));
        arrayList.add(new nu8(28, R.drawable.filled_premium_business, hi6.M0(2131743808, null), hi6.M0(2131746661, null)));
        arrayList.add(new nu8(38, R.drawable.menu_premium_effects, hi6.M0(2131746653, null), hi6.M0(2131746652, null)));
        arrayList.add(new nu8(39, R.drawable.msg_premium_icons, hi6.M0(2131746612, null), hi6.M0(2131746611, null)));
        arrayList.add(new nu8(41, R.drawable.filled_sharing_off2_24, hi6.M0(2131746622, null), hi6.M0(2131746621, null)));
        arrayList.add(new nu8(42, R.drawable.premium_ai_editor, hi6.M0(2131746671, null), hi6.M0(2131746670, null)));
        arrayList.add(new nu8(43, R.drawable.premium_rich_editor, hi6.M0(2131746624, null), hi6.M0(2131746623, null)));
        SparseIntArray sparseIntArray = s1.G0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((nu8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = o21.a;
                }
            }
        }
        Collections.sort(arrayList, new wf7(s1, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String t0(int i, ou8 ou8Var) {
        String str;
        String e;
        boolean z = o21.a;
        int i2 = 2131743985;
        if (ou8Var != null) {
            if (!o21.b()) {
                ou8Var.a();
                if (ou8Var.g == null) {
                    return hi6.M0(2131748497, null);
                }
            }
            boolean p = dlc.h(i).p();
            int i3 = ou8Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? ou8Var.f() : ou8Var.e();
            if (p) {
                i2 = z3 ? 2131743365 : 2131743366;
            } else {
                if (z3) {
                    if (lj7.s1(i).n4.d3.f) {
                        f = ou8Var.e();
                    } else {
                        f = ou8Var.d();
                    }
                } else if (!z2) {
                    f = ou8Var.e();
                } else {
                    if (!lj7.s1(i).n4.d3.f) {
                        return hi6.a0(null, null, 2131743986, ou8Var.d(), hi6.G(ou8Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = ou8Var.e();
                }
                i2 = 2131743991;
            }
            return hi6.a0(null, null, i2, f);
        }
        if (o21.b()) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = py6.d0(i).E;
            if (tL_help_premiumPromo == null) {
                return hi6.M0(2131743990, null);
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
                return hi6.M0(2131743990, null);
            }
            if (tL_premiumSubscriptionOption.months != 12) {
                e = mj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
            } else {
                if (!lj7.s1(i).n4.d3.f) {
                    e = mj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
                    return hi6.a0(null, null, i2, e);
                }
                e = mj0.h().e(tL_premiumSubscriptionOption.amount / 12, tL_premiumSubscriptionOption.currency);
            }
            i2 = 2131743991;
            return hi6.a0(null, null, i2, e);
        }
        rx8 rx8Var = mj0.l;
        if (rx8Var != null) {
            ArrayList arrayList2 = rx8Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((qx8) arrayList2.get(0)).b.b;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    px8 px8Var = (px8) obj;
                    if (px8Var.d.equals("P1M")) {
                        str = px8Var.a;
                    } else if (px8Var.d.equals("P1Y")) {
                        if (lj7.s1(i).n4.d3.f) {
                            mj0.h();
                            str = mj0.f(px8Var.c, 6, px8Var.b / 12, false);
                        } else {
                            mj0.h();
                            str = mj0.f(px8Var.c, 6, px8Var.b, false);
                        }
                    }
                }
                i2 = 2131743991;
                return str != null ? hi6.M0(2131748497, null) : hi6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131743991;
        if (str != null) {
        }
    }

    public static void v0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(dlc.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(dlc.t0).sendRequest(tL_help_saveAppLog, new eh2((byte) 0));
    }

    public static void w0(int i, int i2) {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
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
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(i).sendRequest(tL_help_saveAppLog, new eh2((byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void x0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(dlc.t0);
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
        connectionsManager.sendRequest(tL_help_saveAppLog, new eh2((byte) 0));
    }

    public final void A0() {
        ww4 ww4Var;
        if (this.V == null || this.actionBar == null) {
            return;
        }
        boolean z = this.i0;
        int v0 = cyb.v0(null, z ? cyb.A6 : cyb.Ck, false);
        if (v0 != this.u0) {
            this.u0 = v0;
            this.actionBar.L(v0, true);
            this.actionBar.L(v0, false);
        }
        int i = cyb.Ck;
        int o = hp2.o(cyb.v0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.q0 != o) {
            aVar.K(o, false);
        }
        this.W.a.g();
        mu8 mu8Var = this.V;
        if (mu8Var != null) {
            mu8Var.a.setTextColor(cyb.v0(null, z ? cyb.A6 : i, false));
            TextView textView = this.V.b;
            if (z) {
                i = cyb.A6;
            }
            textView.setTextColor(cyb.v0(null, i, false));
            fc4 fc4Var = this.V.d;
            if (fc4Var != null && (ww4Var = fc4Var.b) != null) {
                if (z) {
                    ww4Var.z = cyb.Gk;
                    ww4Var.A = cyb.Hk;
                }
                ww4Var.b();
            }
        }
        y0();
    }

    public final void B0(boolean z) {
        fc4 fc4Var;
        if (z != this.a0) {
            this.a0 = z;
            mu8 mu8Var = this.V;
            if (mu8Var != null && (fc4Var = mu8Var.d) != null) {
                fc4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public final void C0() {
        ou8 ou8Var;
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
        bm.W3(this.K, (getUserConfig().p() && ((ou8Var = this.f) == null || ou8Var.a.months >= ((ou8) this.d.get(this.e)).a.months || this.q0)) ? false : true, 1.0f, true, false);
        int M = this.K.getVisibility() == 0 ? bm.M(64.0f) : 0;
        sh4 sh4Var = this.Q;
        sh4Var.M = (this.Y + M) - bm.M(16.0f);
        sh4Var.o1();
        this.Q.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        fc4 fc4Var;
        mu8 mu8Var = this.V;
        return mu8Var == null || (fc4Var = mu8Var.d) == null || !fc4Var.a;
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
        int v0 = cyb.v0(null, cyb.xk, false);
        int v02 = cyb.v0(null, cyb.wk, false);
        int i = cyb.vk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{v0, v02, cyb.v0(null, i, false), cyb.v0(null, cyb.uk, false), cyb.v0(null, cyb.tk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new st8(context, null);
        this.N = new av8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.h0;
        if (z) {
            r0(i2, arrayList, false);
            r0(this.currentAccount, arrayList2, true);
            da9.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                py6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
                h51.a(this.currentAccount).c(null);
                if (getMessagesController().O0.isEmpty()) {
                    getMessagesController().l3();
                }
                a61 d = a61.d(this.currentAccount);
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
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(cyb.b5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = bm.m;
        this.e0 = new gu8(this, context);
        gtc gtcVar = new gtc(this.e0);
        gu8 gu8Var = this.e0;
        tm0 tm0Var = this.y0;
        tm0Var.h = gtcVar;
        tm0Var.i = gu8Var;
        gtc gtcVar2 = new gtc(this.e0);
        gu8 gu8Var2 = this.e0;
        tm0 tm0Var2 = this.z0;
        tm0Var2.h = gtcVar2;
        tm0Var2.i = gu8Var2;
        dg9 dg9Var = new dg9(context, null);
        this.a = dg9Var;
        dg9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new lm0(this, b));
        this.a.I0(new fu8(this, b3));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        dg9 dg9Var2 = this.a;
        sh4 sh4Var = new sh4((bm.M(68.0f) + this.Y) - bm.M(16.0f), this.a);
        this.Q = sh4Var;
        dg9Var2.setLayoutManager(sh4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.k(new zo7(this, (byte) 6));
        this.V = new mu8(this, context);
        z4b z4bVar = new z4b(context);
        this.W = z4bVar;
        z4bVar.c();
        if (z) {
            z4b z4bVar2 = this.W;
            if (this.i0) {
                y4b y4bVar = z4bVar2.a;
                y4bVar.q = true;
                y4bVar.J = false;
                y4bVar.H = true;
                y4bVar.I = true;
                y4bVar.k = bm.M(-14.0f);
                y4b y4bVar2 = this.W.a;
                y4bVar2.x = (short) 2000;
                y4bVar2.y = (short) 3000;
                y4bVar2.r = (byte) 16;
                y4bVar2.G = false;
                y4bVar2.N = 28;
                y4bVar2.P = i;
            } else {
                y4b y4bVar3 = z4bVar2.a;
                y4bVar3.I = true;
                y4bVar3.k = bm.M(28.0f);
                y4b y4bVar4 = this.W.a;
                y4bVar4.x = (short) 2000;
                y4bVar4.y = (short) 3000;
                y4bVar4.r = (byte) 16;
                y4bVar4.G = false;
                y4bVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, h3f.c(-2.0f, -1));
        this.e0.addView(this.V, h3f.c(-2.0f, -1));
        this.a.setOnItemClickListener(new zk4(this, (byte) 22));
        this.e0.addView(this.a, h3f.d(-1, -1.0f, rv7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        it8 it8Var = new it8(getResourceProvider(), context, false);
        this.f0 = it8Var;
        it8Var.L = true;
        it8Var.setClickable(false);
        it8Var.w.setClickable(false);
        it8Var.setStateListAnimator(null);
        z0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.L.addView(this.f0, h3f.c(-1.0f, -1));
        FrameLayout frameLayout = this.L;
        rm0 c = tm0Var.c(frameLayout, null, false);
        c.q(q4e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        frameLayout.setBackground(c);
        r9f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, h3f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        an0 an0Var = new an0(tm0Var.c(this.K, null, false));
        an0Var.b(bm.M(40.0f), false);
        this.w0 = new an0(tm0Var.c(this.e0, null, false));
        this.K.setBackground(an0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, h3f.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        fr5 fr5Var = this.parentLayout;
        if (fr5Var == null || !((ActionBarLayout) fr5Var).U0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new ny5(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, h3f.e(-1, -2, 48));
        A0();
        C0();
        this.V.d.m(200L);
        if (this.q0) {
            bm.g3(new fu8(this, b2), 400L);
        }
        py6.d0(this.currentAccount).q1();
        x0(this.j0);
        View view = this.fragmentView;
        x78 x78Var = new x78((Object) this, (byte) 14);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(view, x78Var);
        return this.fragmentView;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.o5;
        int i4 = rv7.l5;
        if (i == i3 || i == i4) {
            z0(false);
            this.V.a();
        }
        if (i == rv7.k5 || i == i4) {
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
    public final jw3 getEdgeToEdgeSupportMode() {
        return jw3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return jaf.a(new b20(this, (byte) 14), cyb.uk, cyb.vk, cyb.wk, cyb.xk, cyb.yk, cyb.zk, cyb.Ak, cyb.Bk, cyb.Ck, cyb.Ek, cyb.Fk, cyb.Dk, cyb.Ik);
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

    public final void o0() {
        st3 st3Var;
        if (Build.VERSION.SDK_INT < 31 || (st3Var = this.x0) == null) {
            return;
        }
        this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - bm.M(132.0f), this.fragmentView.getMeasuredWidth(), bm.M(48.0f) + this.fragmentView.getMeasuredHeight());
        st3Var.g(1, this.B0);
        st3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        B0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (getMessagesController().N3()) {
            return false;
        }
        rv7.e().b(this, rv7.o5);
        rv7.e().b(this, rv7.k5);
        getNotificationCenter().b(this, rv7.l5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                wf4.H(this.currentAccount).Z(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            f3c.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rv7.e().n(this, rv7.o5);
        rv7.e().n(this, rv7.k5);
        getNotificationCenter().n(this, rv7.l5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        fc4 fc4Var;
        super.onPause();
        mu8 mu8Var = this.V;
        if (mu8Var != null && (fc4Var = mu8Var.d) != null) {
            fc4Var.setDialogVisible(true);
        }
        z4b z4bVar = this.W;
        if (z4bVar != null) {
            z4bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        fc4 fc4Var;
        super.onResume();
        mu8 mu8Var = this.V;
        if (mu8Var != null && (fc4Var = mu8Var.d) != null) {
            fc4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new dz(this, (byte) 17));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(cyb.b5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            z4b z4bVar = this.W;
            if (z4bVar == null || z4bVar.a == null || this.e0 == null) {
                return;
            }
            A0();
        } catch (Exception e) {
            bg4.g(e, true);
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
        ou8 ou8Var;
        om omVar;
        st8 st8Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
                if (Y1 != null) {
                    wub wubVar = (wub) view;
                    wubVar.setChecked(!wubVar.d());
                    Y1.sponsored_enabled = wubVar.d();
                    TL_account.toggleSponsoredMessages togglesponsoredmessages = new TL_account.toggleSponsoredMessages();
                    togglesponsoredmessages.enabled = Y1.sponsored_enabled;
                    getConnectionsManager().sendRequest(togglesponsoredmessages, new r75(this, (byte) 20));
                    getMessagesStorage().p2(Y1, false);
                    return;
                }
                return;
            }
            if (view instanceof st8) {
                st8 st8Var2 = (st8) view;
                boolean z = this.h0;
                if (!z || !getUserConfig().p()) {
                    w0(this.currentAccount, st8Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            ou8Var = (ou8) arrayList.get(this.e);
                            showDialog(new rt8(this, getParentActivity(), this.currentAccount, z, st8Var2.f.a, false, ou8Var));
                            return;
                        }
                    }
                    ou8Var = null;
                    showDialog(new rt8(this, getParentActivity(), this.currentAccount, z, st8Var2.f.a, false, ou8Var));
                    return;
                }
                byte b = st8Var2.f.a;
                if (b == 29) {
                    presentFragment(new mj6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new xb5());
                    return;
                }
                if (b == 33) {
                    me0 me0Var = new me0(null);
                    me0Var.f = -4;
                    presentFragment(me0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new i28());
                    return;
                }
                if (b == 34) {
                    presentFragment(new wi2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new z99());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", dlc.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new ws6(bundle, null));
                    return;
                }
                if (b != 12) {
                    if (b == 35) {
                        FiltersSetupActivity filtersSetupActivity = new FiltersSetupActivity();
                        filtersSetupActivity.f = true;
                        presentFragment(filtersSetupActivity);
                        return;
                    } else if (b == 36) {
                        presentFragment(new p51());
                        return;
                    } else {
                        if (b == 37) {
                            presentFragment(new w51());
                            return;
                        }
                        return;
                    }
                }
                Long i5 = rlc.i(getUserConfig().f());
                bh7 bh7Var = new bh7(this, st8Var2, (byte) 8);
                if (this.v0 == null) {
                    baa[] baaVarArr = new baa[1];
                    boolean z2 = ((float) (st8Var2.getHeight() + st8Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = bm.M(330.0f);
                    Point point = bm.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                    om omVar2 = st8Var2.h;
                    if (omVar2 != null) {
                        Drawable[] drawableArr = omVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof qm) {
                                ((qm) drawable).n(omVar2);
                            }
                            drawableArr[1] = null;
                        }
                        om omVar3 = st8Var2.h;
                        if (omVar3 != null) {
                            omVar3.f();
                            st8Var2.c();
                            Rect rect = bm.Q;
                            rect.set(st8Var2.h.getBounds());
                            int M2 = z2 ? (bm.M(12.0f) + (-rect.centerY())) - min : (-(st8Var2.getHeight() - rect.centerY())) - bm.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            omVar = omVar3;
                            i2 = M2;
                        } else {
                            omVar = omVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        st8Var = st8Var2;
                    } else {
                        omVar = null;
                        st8Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i6 = i2;
                    hu8 hu8Var = new hu8(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, bh7Var, baaVarArr);
                    hu8Var.h1 = true;
                    hu8Var.setSelected(i5);
                    hu8Var.setSaveState(3);
                    hu8Var.y(omVar, st8Var);
                    iu8 iu8Var = new iu8(this, hu8Var);
                    this.v0 = iu8Var;
                    baaVarArr[0] = iu8Var;
                    iu8Var.showAsDropDown(st8Var2, 0, i6, 53);
                    baaVarArr[0].a();
                }
            }
        }
    }

    public final void y0() {
        mu8 mu8Var;
        if (this.e0.getMeasuredWidth() == 0 || this.e0.getMeasuredHeight() == 0 || (mu8Var = this.V) == null || mu8Var.d == null) {
            return;
        }
        if (!this.i0) {
            int measuredWidth = this.e0.getMeasuredWidth();
            int measuredHeight = this.e0.getMeasuredHeight();
            ut8 ut8Var = this.n0;
            ut8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), ut8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
            return;
        }
        int f = hp2.f(0.5f, getThemedColor(cyb.vk), getThemedColor(cyb.b5));
        fc4 fc4Var = this.s0;
        fc4 fc4Var2 = this.V.d;
        if (fc4Var == fc4Var2 && this.t0 == f) {
            return;
        }
        this.s0 = fc4Var2;
        this.t0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.V.d.setBackgroundBitmap(createBitmap);
    }

    public final void z0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((ou8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (hi6.a0) {
                    z = false;
                }
                if (!o21.b() && (!mj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((ou8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(hi6.M0(2131748497, null), null, z);
                    this.L.setOnClickListener(new f20((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.f0.b(t0(this.currentAccount, (ou8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new dc7(this, (byte) 29));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}

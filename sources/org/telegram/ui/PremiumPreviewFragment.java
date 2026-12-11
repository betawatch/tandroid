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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements nu7 {
    public ic0 A0;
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
    public ps8 M;
    public xt8 N;
    public int O;
    public int P;
    public dh4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public jt8 V;
    public k3b W;
    public boolean X;
    public int Y;
    public int Z;
    public ye9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public dt8 e0;
    public lt8 f;
    public fs8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final rs8 n0;
    public final rs8 o0;
    public xv5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public pb4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public ft8 v0;
    public int w;
    public an0 w0;
    public int x;
    public final ct3 x0;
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
        this.n0 = new rs8(jwb.Ek, jwb.Fk, jwb.Gk, jwb.Hk, null);
        this.p0 = xv5.e;
        rs8 rs8Var = new rs8(jwb.Ak, jwb.Bk, -1, -1, null);
        this.o0 = rs8Var;
        rs8Var.m = true;
        rs8Var.o = 0.0f;
        rs8Var.p = 0.0f;
        rs8Var.q = 1.0f;
        rs8Var.b = 0.0f;
        rs8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!jwb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        bq4 bq4Var = new bq4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            ct3 ct3Var = new ct3(true);
            this.x0 = ct3Var;
            v45 v45Var = new v45(null);
            v45Var.d = ct3Var;
            v45Var.e = -3;
            v45Var.f = bq4Var;
            this.y0 = new tm0(v45Var, v45Var, v45Var);
        } else {
            this.x0 = null;
            this.y0 = new tm0(bq4Var, bq4Var, bq4Var);
        }
        this.z0 = new tm0(bq4Var, bq4Var, bq4Var);
    }

    public static void p0(org.telegram.ui.ActionBar.e eVar, lt8 lt8Var, String str, oj0 oj0Var) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = o21.a;
        int currentAccount = eVar == null ? djc.t0 : eVar.getCurrentAccount();
        if (li7.s1(currentAccount).x2()) {
            i5.b(currentAccount);
            return;
        }
        if (lt8Var == null && (tL_help_premiumPromo = rx6.d0(currentAccount).E) != null) {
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
                    lt8Var = new lt8(tL_premiumSubscriptionOption3);
                } else if (i2 == 12) {
                    lt8Var = new lt8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        lt8 lt8Var2 = lt8Var;
        v0();
        if (!o21.b()) {
            ow8 ow8Var = mj0.l;
            if (ow8Var == null || ow8Var.h.isEmpty()) {
                return;
            }
            if (lt8Var2.f == null) {
                lt8Var2.f = mj0.l;
            }
            lt8Var2.a();
            if (lt8Var2.g == null) {
                return;
            }
            mj0.h().p("subs", new zn((Object) eVar, currentAccount, (Object) oj0Var, (Object) lt8Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.I1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (lt8Var2 != null && (tL_premiumSubscriptionOption = lt8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.X0 = true;
                }
                v11.u(launchActivity, lt8Var2.a.bot_url);
                return;
            }
            li7 s1 = li7.s1(currentAccount);
            if (TextUtils.isEmpty(s1.n4.O0.f)) {
                if (TextUtils.isEmpty(s1.n4.Q0.f)) {
                    return;
                }
                launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + s1.n4.Q0.f)), null);
                return;
            }
            launchActivity.X0 = true;
            launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + s1.n4.O0.f + "?start=" + str)), null);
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
            case ru7.S /* 30 */:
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
        li7 s1 = li7.s1(i);
        SparseIntArray sparseIntArray = s1.H0;
        if (z) {
            arrayList.add(new kt8(12, R.drawable.filled_premium_status2, jh6.M0(2131746676, null), jh6.M0(2131746675, null)));
            arrayList.add(new kt8(35, R.drawable.premium_tags, jh6.M0(2131746662, null), jh6.M0(2131746661, null)));
            arrayList.add(new kt8(14, R.drawable.filled_premium_camera, jh6.M0(2131746674, null), jh6.M0(2131746673, null)));
        } else {
            arrayList.add(new kt8(29, R.drawable.filled_location, jh6.M0(2131746713, null), jh6.M0(2131746712, null)));
            arrayList.add(new kt8(30, R.drawable.filled_premium_hours, jh6.M0(2131746711, null), jh6.M0(2131746710, null)));
            arrayList.add(new kt8(31, R.drawable.filled_open_message, jh6.M0(2131746709, null), jh6.M0(2131746708, null)));
            arrayList.add(new kt8(32, R.drawable.premium_status, jh6.M0(2131746717, null), jh6.M0(2131746716, null)));
            arrayList.add(new kt8(33, R.drawable.filled_premium_away, jh6.M0(2131746724, null), jh6.M0(2131746723, null)));
            arrayList.add(new kt8(34, R.drawable.filled_premium_bots, jh6.M0(2131746719, null), jh6.M0(2131746718, null)));
            arrayList.add(new kt8(37, R.drawable.filled_premium_chatlink, jh6.M0(2131746722, null), jh6.M0(2131746721, null)));
            arrayList.add(new kt8(36, R.drawable.filled_premium_intro, jh6.M0(2131746715, null), jh6.M0(2131746714, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((kt8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = o21.a;
                }
            }
        }
        Collections.sort(arrayList, new we7(s1, (byte) 3));
    }

    public static void s0(int i, ArrayList arrayList) {
        li7 s1 = li7.s1(i);
        String M0 = jh6.M0(2131746658, null);
        fs fsVar = s1.n4;
        byte b = 4;
        arrayList.add(new kt8(0, R.drawable.msg_premium_limits, M0, jh6.a0(null, null, 2131746657, Integer.valueOf(fsVar.w3.f()), Integer.valueOf(fsVar.k1.f()), Integer.valueOf(fsVar.o1.f()), Integer.valueOf(fsVar.p1.f()), 4)));
        arrayList.add(new kt8(14, R.drawable.msg_filled_stories, jh6.M0(2131746634, null), jh6.a0(null, null, 2131746633, new Object[0])));
        arrayList.add(new kt8(1, R.drawable.msg_premium_uploads, jh6.M0(2131746624, null), jh6.M0(2131746623, null)));
        arrayList.add(new kt8(2, R.drawable.msg_premium_speed, jh6.M0(2131746672, null), jh6.M0(2131746671, null)));
        arrayList.add(new kt8(8, R.drawable.msg_premium_voice, jh6.M0(2131746622, null), jh6.M0(2131746621, null)));
        arrayList.add(new kt8(3, R.drawable.msg_premium_ads, jh6.M0(2131746652, null), jh6.M0(2131746651, null)));
        arrayList.add(new kt8(4, R.drawable.msg_premium_reactions, jh6.M0(2131746642, null), jh6.M0(2131746641, null)));
        arrayList.add(new kt8(5, R.drawable.msg_premium_stickers, jh6.M0(2131746636, null), jh6.M0(2131746635, null)));
        arrayList.add(new kt8(11, R.drawable.msg_premium_emoji, jh6.M0(2131746667, null), jh6.M0(2131746666, null)));
        arrayList.add(new kt8(9, R.drawable.menu_premium_tools, jh6.M0(2131746685, null), jh6.M0(2131746684, null)));
        arrayList.add(new kt8(6, R.drawable.msg_premium_badge, jh6.M0(2131746647, null), jh6.M0(2131746646, null)));
        arrayList.add(new kt8(27, R.drawable.filled_messages_paid, jh6.M0(2131746649, null), jh6.M0(2131746648, null)));
        arrayList.add(new kt8(7, R.drawable.msg_premium_avatar, jh6.M0(2131746682, null), jh6.M0(2131746681, null)));
        arrayList.add(new kt8(24, R.drawable.premium_tags, jh6.M0(2131746631, null), jh6.M0(2131746629, null)));
        arrayList.add(new kt8(10, R.drawable.msg_premium_icons, jh6.M0(2131746680, null), jh6.M0(2131746679, null)));
        arrayList.add(new kt8(12, R.drawable.premium_status, jh6.M0(2131746664, null), jh6.M0(2131746663, null)));
        arrayList.add(new kt8(13, R.drawable.msg_premium_translate, jh6.M0(2131746626, null), jh6.M0(2131746625, null)));
        arrayList.add(new kt8(22, R.drawable.premium_wallpaper, jh6.M0(2131746619, null), jh6.M0(2131746618, null)));
        arrayList.add(new kt8(23, R.drawable.premium_colors, jh6.M0(2131746645, null), jh6.M0(2131746644, null)));
        arrayList.add(new kt8(26, R.drawable.menu_premium_seen, jh6.M0(2131746660, null), jh6.M0(2131746659, null)));
        arrayList.add(new kt8(28, R.drawable.filled_premium_business, jh6.M0(2131743824, null), jh6.M0(2131746677, null)));
        arrayList.add(new kt8(38, R.drawable.menu_premium_effects, jh6.M0(2131746669, null), jh6.M0(2131746668, null)));
        arrayList.add(new kt8(39, R.drawable.msg_premium_icons, jh6.M0(2131746628, null), jh6.M0(2131746627, null)));
        arrayList.add(new kt8(41, R.drawable.filled_sharing_off2_24, jh6.M0(2131746638, null), jh6.M0(2131746637, null)));
        arrayList.add(new kt8(42, R.drawable.premium_ai_editor, jh6.M0(2131746687, null), jh6.M0(2131746686, null)));
        arrayList.add(new kt8(43, R.drawable.premium_rich_editor, jh6.M0(2131746640, null), jh6.M0(2131746639, null)));
        SparseIntArray sparseIntArray = s1.G0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((kt8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = o21.a;
                }
            }
        }
        Collections.sort(arrayList, new we7(s1, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String t0(int i, lt8 lt8Var) {
        String str;
        String e;
        boolean z = o21.a;
        int i2 = 2131744001;
        if (lt8Var != null) {
            if (!o21.b()) {
                lt8Var.a();
                if (lt8Var.g == null) {
                    return jh6.M0(2131748506, null);
                }
            }
            boolean p = djc.h(i).p();
            int i3 = lt8Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? lt8Var.f() : lt8Var.e();
            if (p) {
                i2 = z3 ? 2131743381 : 2131743382;
            } else {
                if (z3) {
                    if (li7.s1(i).n4.e3.f) {
                        f = lt8Var.e();
                    } else {
                        f = lt8Var.d();
                    }
                } else if (!z2) {
                    f = lt8Var.e();
                } else {
                    if (!li7.s1(i).n4.e3.f) {
                        return jh6.a0(null, null, 2131744002, lt8Var.d(), jh6.G(lt8Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = lt8Var.e();
                }
                i2 = 2131744007;
            }
            return jh6.a0(null, null, i2, f);
        }
        if (o21.b()) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = rx6.d0(i).E;
            if (tL_help_premiumPromo == null) {
                return jh6.M0(2131744006, null);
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
                return jh6.M0(2131744006, null);
            }
            if (tL_premiumSubscriptionOption.months != 12) {
                e = mj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
            } else {
                if (!li7.s1(i).n4.e3.f) {
                    e = mj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
                    return jh6.a0(null, null, i2, e);
                }
                e = mj0.h().e(tL_premiumSubscriptionOption.amount / 12, tL_premiumSubscriptionOption.currency);
            }
            i2 = 2131744007;
            return jh6.a0(null, null, i2, e);
        }
        ow8 ow8Var = mj0.l;
        if (ow8Var != null) {
            ArrayList arrayList2 = ow8Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((nw8) arrayList2.get(0)).b.b;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    mw8 mw8Var = (mw8) obj;
                    if (mw8Var.d.equals("P1M")) {
                        str = mw8Var.a;
                    } else if (mw8Var.d.equals("P1Y")) {
                        if (li7.s1(i).n4.e3.f) {
                            mj0.h();
                            str = mj0.f(mw8Var.c, 6, mw8Var.b / 12, false);
                        } else {
                            mj0.h();
                            str = mj0.f(mw8Var.c, 6, mw8Var.b, false);
                        }
                    }
                }
                i2 = 2131744007;
                return str != null ? jh6.M0(2131748506, null) : jh6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131744007;
        if (str != null) {
        }
    }

    public static void v0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(djc.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(djc.t0).sendRequest(tL_help_saveAppLog, new vg2((byte) 0));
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
        ConnectionsManager.getInstance(i).sendRequest(tL_help_saveAppLog, new vg2((byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void x0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(djc.t0);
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
        connectionsManager.sendRequest(tL_help_saveAppLog, new vg2((byte) 0));
    }

    public final void A0() {
        hw4 hw4Var;
        if (this.V == null || this.actionBar == null) {
            return;
        }
        boolean z = this.i0;
        int x0 = jwb.x0(null, z ? jwb.G6 : jwb.Ik, false);
        if (x0 != this.u0) {
            this.u0 = x0;
            this.actionBar.L(x0, true);
            this.actionBar.L(x0, false);
        }
        int i = jwb.Ik;
        int o = vo2.o(jwb.x0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.q0 != o) {
            aVar.K(o, false);
        }
        this.W.a.g();
        jt8 jt8Var = this.V;
        if (jt8Var != null) {
            jt8Var.a.setTextColor(jwb.x0(null, z ? jwb.G6 : i, false));
            TextView textView = this.V.b;
            if (z) {
                i = jwb.G6;
            }
            textView.setTextColor(jwb.x0(null, i, false));
            pb4 pb4Var = this.V.d;
            if (pb4Var != null && (hw4Var = pb4Var.b) != null) {
                if (z) {
                    hw4Var.z = jwb.Mk;
                    hw4Var.A = jwb.Nk;
                }
                hw4Var.b();
            }
        }
        y0();
    }

    public final void B0(boolean z) {
        pb4 pb4Var;
        if (z != this.a0) {
            this.a0 = z;
            jt8 jt8Var = this.V;
            if (jt8Var != null && (pb4Var = jt8Var.d) != null) {
                pb4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public final void C0() {
        lt8 lt8Var;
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
        am.W3(this.K, (getUserConfig().p() && ((lt8Var = this.f) == null || lt8Var.a.months >= ((lt8) this.d.get(this.e)).a.months || this.q0)) ? false : true, 1.0f, true, false);
        int M = this.K.getVisibility() == 0 ? am.M(64.0f) : 0;
        dh4 dh4Var = this.Q;
        dh4Var.M = (this.Y + M) - am.M(16.0f);
        dh4Var.o1();
        this.Q.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        pb4 pb4Var;
        jt8 jt8Var = this.V;
        return jt8Var == null || (pb4Var = jt8Var.d) == null || !pb4Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 7;
        this.A0 = new ic0(this, b);
        byte b2 = 1;
        this.hasOwnBackground = true;
        byte b3 = 0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, am.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int x0 = jwb.x0(null, jwb.Dk, false);
        int x02 = jwb.x0(null, jwb.Ck, false);
        int i = jwb.Bk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{x0, x02, jwb.x0(null, i, false), jwb.x0(null, jwb.Ak, false), jwb.x0(null, jwb.zk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new ps8(context, null);
        this.N = new xt8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.h0;
        if (z) {
            r0(i2, arrayList, false);
            r0(this.currentAccount, arrayList2, true);
            z89.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                rx6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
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
        Drawable e = j10.e(context, R.drawable.sheet_shadow_round);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(jwb.h5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = am.m;
        this.e0 = new dt8(this, context);
        frc frcVar = new frc(this.e0);
        dt8 dt8Var = this.e0;
        tm0 tm0Var = this.y0;
        tm0Var.h = frcVar;
        tm0Var.i = dt8Var;
        frc frcVar2 = new frc(this.e0);
        dt8 dt8Var2 = this.e0;
        tm0 tm0Var2 = this.z0;
        tm0Var2.h = frcVar2;
        tm0Var2.i = dt8Var2;
        ye9 ye9Var = new ye9(context, null);
        this.a = ye9Var;
        ye9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new lm0(this, b));
        this.a.H0(new ct8(this, b3));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        ye9 ye9Var2 = this.a;
        dh4 dh4Var = new dh4((am.M(68.0f) + this.Y) - am.M(16.0f), this.a);
        this.Q = dh4Var;
        ye9Var2.setLayoutManager(dh4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.j(new ao7(this, (byte) 6));
        this.V = new jt8(this, context);
        k3b k3bVar = new k3b(context);
        this.W = k3bVar;
        k3bVar.c();
        if (z) {
            k3b k3bVar2 = this.W;
            if (this.i0) {
                j3b j3bVar = k3bVar2.a;
                j3bVar.q = true;
                j3bVar.J = false;
                j3bVar.H = true;
                j3bVar.I = true;
                j3bVar.k = am.M(-14.0f);
                j3b j3bVar2 = this.W.a;
                j3bVar2.x = (short) 2000;
                j3bVar2.y = (short) 3000;
                j3bVar2.r = (byte) 16;
                j3bVar2.G = false;
                j3bVar2.N = 28;
                j3bVar2.P = i;
            } else {
                j3b j3bVar3 = k3bVar2.a;
                j3bVar3.I = true;
                j3bVar3.k = am.M(28.0f);
                j3b j3bVar4 = this.W.a;
                j3bVar4.x = (short) 2000;
                j3bVar4.y = (short) 3000;
                j3bVar4.r = (byte) 16;
                j3bVar4.G = false;
                j3bVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, b1f.c(-2.0f, -1));
        this.e0.addView(this.V, b1f.c(-2.0f, -1));
        this.a.setOnItemClickListener(new lk4(this, (byte) 22));
        this.e0.addView(this.a, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        fs8 fs8Var = new fs8(getResourceProvider(), context, false);
        this.f0 = fs8Var;
        fs8Var.L = true;
        fs8Var.setClickable(false);
        fs8Var.w.setClickable(false);
        fs8Var.setStateListAnimator(null);
        z0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        this.L.addView(this.f0, b1f.c(-1.0f, -1));
        FrameLayout frameLayout = this.L;
        rm0 c = tm0Var.c(frameLayout, null, false);
        c.q(o2e.j(this.resourceProvider));
        c.s(am.M(28.0f));
        c.r(am.M(5.0f));
        frameLayout.setBackground(c);
        n7f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, b1f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        an0 an0Var = new an0(tm0Var.c(this.K, null, false));
        an0Var.b(am.M(40.0f), false);
        this.w0 = new an0(tm0Var.c(this.e0, null, false));
        this.K.setBackground(an0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, b1f.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        iq5 iq5Var = this.parentLayout;
        if (iq5Var == null || !((ActionBarLayout) iq5Var).U0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, b1f.e(-1, -2, 48));
        A0();
        C0();
        this.V.d.m(200L);
        if (this.q0) {
            am.g3(new ct8(this, b2), 400L);
        }
        rx6.d0(this.currentAccount).q1();
        x0(this.j0);
        View view = this.fragmentView;
        e68 e68Var = new e68((Object) this, (byte) 15);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(view, e68Var);
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.o5;
        int i4 = ru7.l5;
        if (i == i3 || i == i4) {
            z0(false);
            this.V.a();
        }
        if (i == ru7.k5 || i == i4) {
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
    public final tv3 getEdgeToEdgeSupportMode() {
        return tv3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return f8f.a(new b20(this, (byte) 14), jwb.Ak, jwb.Bk, jwb.Ck, jwb.Dk, jwb.Ek, jwb.Fk, jwb.Gk, jwb.Hk, jwb.Ik, jwb.Kk, jwb.Lk, jwb.Jk, jwb.Ok);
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
        ct3 ct3Var;
        if (Build.VERSION.SDK_INT < 31 || (ct3Var = this.x0) == null) {
            return;
        }
        this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - am.M(132.0f), this.fragmentView.getMeasuredWidth(), am.M(48.0f) + this.fragmentView.getMeasuredHeight());
        ct3Var.g(1, this.B0);
        ct3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
        ru7.e().b(this, ru7.o5);
        ru7.e().b(this, ru7.k5);
        getNotificationCenter().b(this, ru7.l5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                gf4.H(this.currentAccount).Z(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            f1c.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.e().n(this, ru7.o5);
        ru7.e().n(this, ru7.k5);
        getNotificationCenter().n(this, ru7.l5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        pb4 pb4Var;
        super.onPause();
        jt8 jt8Var = this.V;
        if (jt8Var != null && (pb4Var = jt8Var.d) != null) {
            pb4Var.setDialogVisible(true);
        }
        k3b k3bVar = this.W;
        if (k3bVar != null) {
            k3bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        pb4 pb4Var;
        super.onResume();
        jt8 jt8Var = this.V;
        if (jt8Var != null && (pb4Var = jt8Var.d) != null) {
            pb4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new cz(this, (byte) 17));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(jwb.h5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            k3b k3bVar = this.W;
            if (k3bVar == null || k3bVar.a == null || this.e0 == null) {
                return;
            }
            A0();
        } catch (Exception e) {
            lf4.g(e, true);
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
        lt8 lt8Var;
        nm nmVar;
        ps8 ps8Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
                if (Y1 != null) {
                    btb btbVar = (btb) view;
                    btbVar.setChecked(!btbVar.d());
                    Y1.sponsored_enabled = btbVar.d();
                    TL_account.toggleSponsoredMessages togglesponsoredmessages = new TL_account.toggleSponsoredMessages();
                    togglesponsoredmessages.enabled = Y1.sponsored_enabled;
                    getConnectionsManager().sendRequest(togglesponsoredmessages, new z65(this, (byte) 20));
                    getMessagesStorage().m2(Y1, false);
                    return;
                }
                return;
            }
            if (view instanceof ps8) {
                ps8 ps8Var2 = (ps8) view;
                boolean z = this.h0;
                if (!z || !getUserConfig().p()) {
                    w0(this.currentAccount, ps8Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            lt8Var = (lt8) arrayList.get(this.e);
                            showDialog(new os8(this, getParentActivity(), this.currentAccount, z, ps8Var2.f.a, false, lt8Var));
                            return;
                        }
                    }
                    lt8Var = null;
                    showDialog(new os8(this, getParentActivity(), this.currentAccount, z, ps8Var2.f.a, false, lt8Var));
                    return;
                }
                byte b = ps8Var2.f.a;
                if (b == 29) {
                    presentFragment(new oi6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new db5());
                    return;
                }
                if (b == 33) {
                    le0 le0Var = new le0(null);
                    le0Var.f = -4;
                    presentFragment(le0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new c18());
                    return;
                }
                if (b == 34) {
                    presentFragment(new ki2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new v89());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", djc.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new zr6(bundle, null));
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
                Long i5 = rjc.i(getUserConfig().f());
                yf7 yf7Var = new yf7(this, ps8Var2, (byte) 8);
                if (this.v0 == null) {
                    u8a[] u8aVarArr = new u8a[1];
                    boolean z2 = ((float) (ps8Var2.getHeight() + ps8Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = am.M(330.0f);
                    Point point = am.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(am.M(324.0f), point.x * 0.95f);
                    nm nmVar2 = ps8Var2.h;
                    if (nmVar2 != null) {
                        Drawable[] drawableArr = nmVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof pm) {
                                ((pm) drawable).n(nmVar2);
                            }
                            drawableArr[1] = null;
                        }
                        nm nmVar3 = ps8Var2.h;
                        if (nmVar3 != null) {
                            nmVar3.f();
                            ps8Var2.c();
                            Rect rect = am.Q;
                            rect.set(ps8Var2.h.getBounds());
                            int M2 = z2 ? (am.M(12.0f) + (-rect.centerY())) - min : (-(ps8Var2.getHeight() - rect.centerY())) - am.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            nmVar = nmVar3;
                            i2 = M2;
                        } else {
                            nmVar = nmVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        ps8Var = ps8Var2;
                    } else {
                        nmVar = null;
                        ps8Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i6 = i2;
                    et8 et8Var = new et8(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, yf7Var, u8aVarArr);
                    et8Var.h1 = true;
                    et8Var.setSelected(i5);
                    et8Var.setSaveState(3);
                    et8Var.y(nmVar, ps8Var);
                    ft8 ft8Var = new ft8(this, et8Var);
                    this.v0 = ft8Var;
                    u8aVarArr[0] = ft8Var;
                    ft8Var.showAsDropDown(ps8Var2, 0, i6, 53);
                    u8aVarArr[0].a();
                }
            }
        }
    }

    public final void y0() {
        jt8 jt8Var;
        if (this.e0.getMeasuredWidth() == 0 || this.e0.getMeasuredHeight() == 0 || (jt8Var = this.V) == null || jt8Var.d == null) {
            return;
        }
        if (!this.i0) {
            int measuredWidth = this.e0.getMeasuredWidth();
            int measuredHeight = this.e0.getMeasuredHeight();
            rs8 rs8Var = this.n0;
            rs8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), rs8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
            return;
        }
        int f = vo2.f(0.5f, getThemedColor(jwb.Bk), getThemedColor(jwb.h5));
        pb4 pb4Var = this.s0;
        pb4 pb4Var2 = this.V.d;
        if (pb4Var == pb4Var2 && this.t0 == f) {
            return;
        }
        this.s0 = pb4Var2;
        this.t0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.V.d.setBackgroundBitmap(createBitmap);
    }

    public final void z0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((lt8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (jh6.a0) {
                    z = false;
                }
                if (!o21.b() && (!mj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((lt8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(jh6.M0(2131748506, null), null, z);
                    this.L.setOnClickListener(new f20((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.f0.b(t0(this.currentAccount, (lt8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new fb7(this, (byte) 29));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}

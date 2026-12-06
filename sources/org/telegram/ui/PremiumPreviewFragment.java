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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements ut7 {
    public ps0 A0;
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
    public ur8 M;
    public bt8 N;
    public int O;
    public int P;
    public ah4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public os8 V;
    public t2b W;
    public boolean X;
    public int Y;
    public int Z;
    public ce9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public is8 e0;
    public qs8 f;
    public kr8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final wr8 n0;
    public final wr8 o0;
    public uu5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public mb4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public ks8 v0;
    public int w;
    public um0 w0;
    public int x;
    public final at3 x0;
    public int y;
    public final nm0 y0;
    public final nm0 z0;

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
        this.n0 = new wr8(svb.Ek, svb.Fk, svb.Gk, svb.Hk, null);
        this.p0 = uu5.e;
        wr8 wr8Var = new wr8(svb.Ak, svb.Bk, -1, -1, null);
        this.o0 = wr8Var;
        wr8Var.m = true;
        wr8Var.o = 0.0f;
        wr8Var.p = 0.0f;
        wr8Var.q = 1.0f;
        wr8Var.b = 0.0f;
        wr8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!svb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        xp4 xp4Var = new xp4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            at3 at3Var = new at3(true);
            this.x0 = at3Var;
            q35 q35Var = new q35(null);
            q35Var.d = at3Var;
            q35Var.e = -3;
            q35Var.f = xp4Var;
            this.y0 = new nm0(q35Var, q35Var, q35Var);
        } else {
            this.x0 = null;
            this.y0 = new nm0(xp4Var, xp4Var, xp4Var);
        }
        this.z0 = new nm0(xp4Var, xp4Var, xp4Var);
    }

    public static void o0(org.telegram.ui.ActionBar.e eVar, qs8 qs8Var, String str, ij0 ij0Var) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = j21.a;
        int currentAccount = eVar == null ? uic.t0 : eVar.getCurrentAccount();
        if (qh7.s1(currentAccount).x2()) {
            i5.b(currentAccount);
            return;
        }
        if (qs8Var == null && (tL_help_premiumPromo = yw6.d0(currentAccount).E) != null) {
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
                    qs8Var = new qs8(tL_premiumSubscriptionOption3);
                } else if (i2 == 12) {
                    qs8Var = new qs8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        qs8 qs8Var2 = qs8Var;
        u0();
        if (!j21.b()) {
            sv8 sv8Var = gj0.l;
            if (sv8Var == null || sv8Var.h.isEmpty()) {
                return;
            }
            if (qs8Var2.f == null) {
                qs8Var2.f = gj0.l;
            }
            qs8Var2.a();
            if (qs8Var2.g == null) {
                return;
            }
            gj0.h().p("subs", new sn((Object) eVar, currentAccount, (Object) ij0Var, (Object) qs8Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.H1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (qs8Var2 != null && (tL_premiumSubscriptionOption = qs8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.X0 = true;
                }
                q11.u(launchActivity, qs8Var2.a.bot_url);
                return;
            }
            qh7 s1 = qh7.s1(currentAccount);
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
            case yt7.S /* 30 */:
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
        qh7 s1 = qh7.s1(i);
        SparseIntArray sparseIntArray = s1.H0;
        if (z) {
            arrayList.add(new ps8(12, R.drawable.filled_premium_status2, fg6.M0(2131746693, null), fg6.M0(2131746692, null)));
            arrayList.add(new ps8(35, R.drawable.premium_tags, fg6.M0(2131746679, null), fg6.M0(2131746678, null)));
            arrayList.add(new ps8(14, R.drawable.filled_premium_camera, fg6.M0(2131746691, null), fg6.M0(2131746690, null)));
        } else {
            arrayList.add(new ps8(29, R.drawable.filled_location, fg6.M0(2131746730, null), fg6.M0(2131746729, null)));
            arrayList.add(new ps8(30, R.drawable.filled_premium_hours, fg6.M0(2131746728, null), fg6.M0(2131746727, null)));
            arrayList.add(new ps8(31, R.drawable.filled_open_message, fg6.M0(2131746726, null), fg6.M0(2131746725, null)));
            arrayList.add(new ps8(32, R.drawable.premium_status, fg6.M0(2131746734, null), fg6.M0(2131746733, null)));
            arrayList.add(new ps8(33, R.drawable.filled_premium_away, fg6.M0(2131746741, null), fg6.M0(2131746740, null)));
            arrayList.add(new ps8(34, R.drawable.filled_premium_bots, fg6.M0(2131746736, null), fg6.M0(2131746735, null)));
            arrayList.add(new ps8(37, R.drawable.filled_premium_chatlink, fg6.M0(2131746739, null), fg6.M0(2131746738, null)));
            arrayList.add(new ps8(36, R.drawable.filled_premium_intro, fg6.M0(2131746732, null), fg6.M0(2131746731, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((ps8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = j21.a;
                }
            }
        }
        Collections.sort(arrayList, new de7(s1, (byte) 3));
    }

    public static void r0(int i, ArrayList arrayList) {
        qh7 s1 = qh7.s1(i);
        String M0 = fg6.M0(2131746675, null);
        yr yrVar = s1.n4;
        byte b = 4;
        arrayList.add(new ps8(0, R.drawable.msg_premium_limits, M0, fg6.a0(null, null, 2131746674, Integer.valueOf(yrVar.x3.f()), Integer.valueOf(yrVar.l1.f()), Integer.valueOf(yrVar.p1.f()), Integer.valueOf(yrVar.q1.f()), 4)));
        arrayList.add(new ps8(14, R.drawable.msg_filled_stories, fg6.M0(2131746651, null), fg6.a0(null, null, 2131746650, new Object[0])));
        arrayList.add(new ps8(1, R.drawable.msg_premium_uploads, fg6.M0(2131746641, null), fg6.M0(2131746640, null)));
        arrayList.add(new ps8(2, R.drawable.msg_premium_speed, fg6.M0(2131746689, null), fg6.M0(2131746688, null)));
        arrayList.add(new ps8(8, R.drawable.msg_premium_voice, fg6.M0(2131746639, null), fg6.M0(2131746638, null)));
        arrayList.add(new ps8(3, R.drawable.msg_premium_ads, fg6.M0(2131746669, null), fg6.M0(2131746668, null)));
        arrayList.add(new ps8(4, R.drawable.msg_premium_reactions, fg6.M0(2131746659, null), fg6.M0(2131746658, null)));
        arrayList.add(new ps8(5, R.drawable.msg_premium_stickers, fg6.M0(2131746653, null), fg6.M0(2131746652, null)));
        arrayList.add(new ps8(11, R.drawable.msg_premium_emoji, fg6.M0(2131746684, null), fg6.M0(2131746683, null)));
        arrayList.add(new ps8(9, R.drawable.menu_premium_tools, fg6.M0(2131746702, null), fg6.M0(2131746701, null)));
        arrayList.add(new ps8(6, R.drawable.msg_premium_badge, fg6.M0(2131746664, null), fg6.M0(2131746663, null)));
        arrayList.add(new ps8(27, R.drawable.filled_messages_paid, fg6.M0(2131746666, null), fg6.M0(2131746665, null)));
        arrayList.add(new ps8(7, R.drawable.msg_premium_avatar, fg6.M0(2131746699, null), fg6.M0(2131746698, null)));
        arrayList.add(new ps8(24, R.drawable.premium_tags, fg6.M0(2131746648, null), fg6.M0(2131746646, null)));
        arrayList.add(new ps8(10, R.drawable.msg_premium_icons, fg6.M0(2131746697, null), fg6.M0(2131746696, null)));
        arrayList.add(new ps8(12, R.drawable.premium_status, fg6.M0(2131746681, null), fg6.M0(2131746680, null)));
        arrayList.add(new ps8(13, R.drawable.msg_premium_translate, fg6.M0(2131746643, null), fg6.M0(2131746642, null)));
        arrayList.add(new ps8(22, R.drawable.premium_wallpaper, fg6.M0(2131746636, null), fg6.M0(2131746635, null)));
        arrayList.add(new ps8(23, R.drawable.premium_colors, fg6.M0(2131746662, null), fg6.M0(2131746661, null)));
        arrayList.add(new ps8(26, R.drawable.menu_premium_seen, fg6.M0(2131746677, null), fg6.M0(2131746676, null)));
        arrayList.add(new ps8(28, R.drawable.filled_premium_business, fg6.M0(2131743847, null), fg6.M0(2131746694, null)));
        arrayList.add(new ps8(38, R.drawable.menu_premium_effects, fg6.M0(2131746686, null), fg6.M0(2131746685, null)));
        arrayList.add(new ps8(39, R.drawable.msg_premium_icons, fg6.M0(2131746645, null), fg6.M0(2131746644, null)));
        arrayList.add(new ps8(41, R.drawable.filled_sharing_off2_24, fg6.M0(2131746655, null), fg6.M0(2131746654, null)));
        arrayList.add(new ps8(42, R.drawable.premium_ai_editor, fg6.M0(2131746704, null), fg6.M0(2131746703, null)));
        arrayList.add(new ps8(43, R.drawable.premium_rich_editor, fg6.M0(2131746657, null), fg6.M0(2131746656, null)));
        SparseIntArray sparseIntArray = s1.G0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((ps8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = j21.a;
                }
            }
        }
        Collections.sort(arrayList, new de7(s1, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String s0(int i, qs8 qs8Var) {
        String str;
        String e;
        boolean z = j21.a;
        int i2 = 2131744024;
        if (qs8Var != null) {
            if (!j21.b()) {
                qs8Var.a();
                if (qs8Var.g == null) {
                    return fg6.M0(2131748523, null);
                }
            }
            boolean p = uic.h(i).p();
            int i3 = qs8Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? qs8Var.f() : qs8Var.e();
            if (p) {
                i2 = z3 ? 2131743404 : 2131743405;
            } else {
                if (z3) {
                    if (qh7.s1(i).n4.f3.f) {
                        f = qs8Var.e();
                    } else {
                        f = qs8Var.d();
                    }
                } else if (!z2) {
                    f = qs8Var.e();
                } else {
                    if (!qh7.s1(i).n4.f3.f) {
                        return fg6.a0(null, null, 2131744025, qs8Var.d(), fg6.G(qs8Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = qs8Var.e();
                }
                i2 = 2131744030;
            }
            return fg6.a0(null, null, i2, f);
        }
        if (j21.b()) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = yw6.d0(i).E;
            if (tL_help_premiumPromo == null) {
                return fg6.M0(2131744029, null);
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
                return fg6.M0(2131744029, null);
            }
            if (tL_premiumSubscriptionOption.months != 12) {
                e = gj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
            } else {
                if (!qh7.s1(i).n4.f3.f) {
                    e = gj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
                    return fg6.a0(null, null, i2, e);
                }
                e = gj0.h().e(tL_premiumSubscriptionOption.amount / 12, tL_premiumSubscriptionOption.currency);
            }
            i2 = 2131744030;
            return fg6.a0(null, null, i2, e);
        }
        sv8 sv8Var = gj0.l;
        if (sv8Var != null) {
            ArrayList arrayList2 = sv8Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((rv8) arrayList2.get(0)).b.b;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    qv8 qv8Var = (qv8) obj;
                    if (qv8Var.d.equals("P1M")) {
                        str = qv8Var.a;
                    } else if (qv8Var.d.equals("P1Y")) {
                        if (qh7.s1(i).n4.f3.f) {
                            gj0.h();
                            str = gj0.f(qv8Var.c, 6, qv8Var.b / 12, false);
                        } else {
                            gj0.h();
                            str = gj0.f(qv8Var.c, 6, qv8Var.b, false);
                        }
                    }
                }
                i2 = 2131744030;
                return str != null ? fg6.M0(2131748523, null) : fg6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131744030;
        if (str != null) {
        }
    }

    public static void u0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(uic.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(uic.t0).sendRequest(tL_help_saveAppLog, new sg2((byte) 0));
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
        ConnectionsManager.getInstance(i).sendRequest(tL_help_saveAppLog, new sg2((byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void w0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(uic.t0);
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
        connectionsManager.sendRequest(tL_help_saveAppLog, new sg2((byte) 0));
    }

    public final void A0(boolean z) {
        mb4 mb4Var;
        if (z != this.a0) {
            this.a0 = z;
            os8 os8Var = this.V;
            if (os8Var != null && (mb4Var = os8Var.d) != null) {
                mb4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public final void B0() {
        qs8 qs8Var;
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
        ul.V3(this.K, (getUserConfig().p() && ((qs8Var = this.f) == null || qs8Var.a.months >= ((qs8) this.d.get(this.e)).a.months || this.q0)) ? false : true, 1.0f, true, false);
        int M = this.K.getVisibility() == 0 ? ul.M(64.0f) : 0;
        ah4 ah4Var = this.Q;
        ah4Var.M = (this.Y + M) - ul.M(16.0f);
        ah4Var.o1();
        this.Q.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        mb4 mb4Var;
        os8 os8Var = this.V;
        return os8Var == null || (mb4Var = os8Var.d) == null || !mb4Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.A0 = new ps0(this, (byte) 6);
        byte b = 1;
        this.hasOwnBackground = true;
        byte b2 = 0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int x0 = svb.x0(null, svb.Dk, false);
        int x02 = svb.x0(null, svb.Ck, false);
        int i = svb.Bk;
        int[] iArr = {x0, x02, svb.x0(null, i, false), svb.x0(null, svb.Ak, false), svb.x0(null, svb.zk, false)};
        byte b3 = 5;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, iArr, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new ur8(context, null);
        this.N = new bt8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.h0;
        if (z) {
            q0(i2, arrayList, false);
            q0(this.currentAccount, arrayList2, true);
            d89.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                yw6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
                c51.a(this.currentAccount).c(null);
                if (getMessagesController().O0.isEmpty()) {
                    getMessagesController().l3();
                }
                v51 d = v51.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        } else {
            r0(i2, arrayList);
        }
        Rect rect = new Rect();
        Drawable e = f10.e(context, R.drawable.sheet_shadow_round);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(svb.h5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = ul.m;
        this.e0 = new is8(this, context);
        wqc wqcVar = new wqc(this.e0);
        is8 is8Var = this.e0;
        nm0 nm0Var = this.y0;
        nm0Var.h = wqcVar;
        nm0Var.i = is8Var;
        wqc wqcVar2 = new wqc(this.e0);
        is8 is8Var2 = this.e0;
        nm0 nm0Var2 = this.z0;
        nm0Var2.h = wqcVar2;
        nm0Var2.i = is8Var2;
        ce9 ce9Var = new ce9(context, null);
        this.a = ce9Var;
        ce9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new fm0(this, (byte) 7));
        this.a.H0(new hs8(this, b2));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        ce9 ce9Var2 = this.a;
        ah4 ah4Var = new ah4((ul.M(68.0f) + this.Y) - ul.M(16.0f), this.a);
        this.Q = ah4Var;
        ce9Var2.setLayoutManager(ah4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.j(new wr7(this, b3));
        this.V = new os8(this, context);
        t2b t2bVar = new t2b(context);
        this.W = t2bVar;
        t2bVar.c();
        if (z) {
            t2b t2bVar2 = this.W;
            if (this.i0) {
                s2b s2bVar = t2bVar2.a;
                s2bVar.q = true;
                s2bVar.J = false;
                s2bVar.H = true;
                s2bVar.I = true;
                s2bVar.k = ul.M(-14.0f);
                s2b s2bVar2 = this.W.a;
                s2bVar2.x = (short) 2000;
                s2bVar2.y = (short) 3000;
                s2bVar2.r = (byte) 16;
                s2bVar2.G = false;
                s2bVar2.N = 28;
                s2bVar2.P = i;
            } else {
                s2b s2bVar3 = t2bVar2.a;
                s2bVar3.I = true;
                s2bVar3.k = ul.M(28.0f);
                s2b s2bVar4 = this.W.a;
                s2bVar4.x = (short) 2000;
                s2bVar4.y = (short) 3000;
                s2bVar4.r = (byte) 16;
                s2bVar4.G = false;
                s2bVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, n0f.c(-2.0f, -1));
        this.e0.addView(this.V, n0f.c(-2.0f, -1));
        this.a.setOnItemClickListener(new hk4(this, (byte) 21));
        this.e0.addView(this.a, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        kr8 kr8Var = new kr8(getResourceProvider(), context, false);
        this.f0 = kr8Var;
        kr8Var.L = true;
        kr8Var.setClickable(false);
        kr8Var.w.setClickable(false);
        kr8Var.setStateListAnimator(null);
        y0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        this.L.addView(this.f0, n0f.c(-1.0f, -1));
        FrameLayout frameLayout = this.L;
        lm0 c = nm0Var.c(frameLayout, null, false);
        c.q(c2e.j(this.resourceProvider));
        c.s(ul.M(28.0f));
        c.r(ul.M(5.0f));
        frameLayout.setBackground(c);
        b7f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, n0f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        um0 um0Var = new um0(nm0Var.c(this.K, null, false));
        um0Var.b(ul.M(40.0f), false);
        this.w0 = new um0(nm0Var.c(this.e0, null, false));
        this.K.setBackground(um0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, n0f.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        fp5 fp5Var = this.parentLayout;
        if (fp5Var == null || !((ActionBarLayout) fp5Var).U0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, n0f.e(-1, -2, 48));
        z0();
        B0();
        this.V.d.m(200L);
        if (this.q0) {
            ul.f3(new hs8(this, b), 400L);
        }
        yw6.d0(this.currentAccount).q1();
        w0(this.j0);
        View view = this.fragmentView;
        z58 z58Var = new z58((Object) this, (byte) 14);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(view, z58Var);
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.o5;
        int i4 = yt7.l5;
        if (i == i3 || i == i4) {
            y0(false);
            this.V.a();
        }
        if (i == yt7.k5 || i == i4) {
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
    public final rv3 getEdgeToEdgeSupportMode() {
        return rv3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return r7f.a(new x10(this, (byte) 14), svb.Ak, svb.Bk, svb.Ck, svb.Dk, svb.Ek, svb.Fk, svb.Gk, svb.Hk, svb.Ik, svb.Kk, svb.Lk, svb.Jk, svb.Ok);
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
        at3 at3Var;
        if (Build.VERSION.SDK_INT < 31 || (at3Var = this.x0) == null) {
            return;
        }
        this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - ul.M(132.0f), this.fragmentView.getMeasuredWidth(), ul.M(48.0f) + this.fragmentView.getMeasuredHeight());
        at3Var.g(1, this.B0);
        at3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
        yt7.e().b(this, yt7.o5);
        yt7.e().b(this, yt7.k5);
        getNotificationCenter().b(this, yt7.l5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                df4.H(this.currentAccount).Z(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            q0c.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.e().n(this, yt7.o5);
        yt7.e().n(this, yt7.k5);
        getNotificationCenter().n(this, yt7.l5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        mb4 mb4Var;
        super.onPause();
        os8 os8Var = this.V;
        if (os8Var != null && (mb4Var = os8Var.d) != null) {
            mb4Var.setDialogVisible(true);
        }
        t2b t2bVar = this.W;
        if (t2bVar != null) {
            t2bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        mb4 mb4Var;
        super.onResume();
        os8 os8Var = this.V;
        if (os8Var != null && (mb4Var = os8Var.d) != null) {
            mb4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new yy(this, (byte) 16));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(svb.h5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            t2b t2bVar = this.W;
            if (t2bVar == null || t2bVar.a == null || this.e0 == null) {
                return;
            }
            z0();
        } catch (Exception e) {
            if4.g(e, true);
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
        qs8 qs8Var;
        hm hmVar;
        ur8 ur8Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
                if (Y1 != null) {
                    ksb ksbVar = (ksb) view;
                    ksbVar.setChecked(!ksbVar.d());
                    Y1.sponsored_enabled = ksbVar.d();
                    TL_account.toggleSponsoredMessages togglesponsoredmessages = new TL_account.toggleSponsoredMessages();
                    togglesponsoredmessages.enabled = Y1.sponsored_enabled;
                    getConnectionsManager().sendRequest(togglesponsoredmessages, new v55(this, (byte) 20));
                    getMessagesStorage().m2(Y1, false);
                    return;
                }
                return;
            }
            if (view instanceof ur8) {
                ur8 ur8Var2 = (ur8) view;
                boolean z = this.h0;
                if (!z || !getUserConfig().p()) {
                    v0(this.currentAccount, ur8Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            qs8Var = (qs8) arrayList.get(this.e);
                            showDialog(new tr8(this, getParentActivity(), this.currentAccount, z, ur8Var2.f.a, false, qs8Var));
                            return;
                        }
                    }
                    qs8Var = null;
                    showDialog(new tr8(this, getParentActivity(), this.currentAccount, z, ur8Var2.f.a, false, qs8Var));
                    return;
                }
                byte b = ur8Var2.f.a;
                if (b == 29) {
                    presentFragment(new kh6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new y95());
                    return;
                }
                if (b == 33) {
                    ge0 ge0Var = new ge0(null);
                    ge0Var.f = -4;
                    presentFragment(ge0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new i08());
                    return;
                }
                if (b == 34) {
                    presentFragment(new gi2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new z79());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", uic.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new vq6(bundle, null));
                    return;
                }
                if (b != 12) {
                    if (b == 35) {
                        FiltersSetupActivity filtersSetupActivity = new FiltersSetupActivity();
                        filtersSetupActivity.f = true;
                        presentFragment(filtersSetupActivity);
                        return;
                    } else if (b == 36) {
                        presentFragment(new k51());
                        return;
                    } else {
                        if (b == 37) {
                            presentFragment(new r51());
                            return;
                        }
                        return;
                    }
                }
                Long i5 = ijc.i(getUserConfig().f());
                ff7 ff7Var = new ff7(this, ur8Var2, (byte) 8);
                if (this.v0 == null) {
                    h8a[] h8aVarArr = new h8a[1];
                    boolean z2 = ((float) (ur8Var2.getHeight() + ur8Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = ul.M(330.0f);
                    Point point = ul.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(ul.M(324.0f), point.x * 0.95f);
                    hm hmVar2 = ur8Var2.h;
                    if (hmVar2 != null) {
                        Drawable[] drawableArr = hmVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof jm) {
                                ((jm) drawable).n(hmVar2);
                            }
                            drawableArr[1] = null;
                        }
                        hm hmVar3 = ur8Var2.h;
                        if (hmVar3 != null) {
                            hmVar3.f();
                            ur8Var2.c();
                            Rect rect = ul.Q;
                            rect.set(ur8Var2.h.getBounds());
                            int M2 = z2 ? (ul.M(12.0f) + (-rect.centerY())) - min : (-(ur8Var2.getHeight() - rect.centerY())) - ul.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            hmVar = hmVar3;
                            i2 = M2;
                        } else {
                            hmVar = hmVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        ur8Var = ur8Var2;
                    } else {
                        hmVar = null;
                        ur8Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i6 = i2;
                    js8 js8Var = new js8(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, ff7Var, h8aVarArr);
                    js8Var.h1 = true;
                    js8Var.setSelected(i5);
                    js8Var.setSaveState(3);
                    js8Var.y(hmVar, ur8Var);
                    ks8 ks8Var = new ks8(this, js8Var);
                    this.v0 = ks8Var;
                    h8aVarArr[0] = ks8Var;
                    ks8Var.showAsDropDown(ur8Var2, 0, i6, 53);
                    h8aVarArr[0].a();
                }
            }
        }
    }

    public final void x0() {
        os8 os8Var;
        if (this.e0.getMeasuredWidth() == 0 || this.e0.getMeasuredHeight() == 0 || (os8Var = this.V) == null || os8Var.d == null) {
            return;
        }
        if (!this.i0) {
            int measuredWidth = this.e0.getMeasuredWidth();
            int measuredHeight = this.e0.getMeasuredHeight();
            wr8 wr8Var = this.n0;
            wr8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), wr8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
            return;
        }
        int f = qo2.f(0.5f, getThemedColor(svb.Bk), getThemedColor(svb.h5));
        mb4 mb4Var = this.s0;
        mb4 mb4Var2 = this.V.d;
        if (mb4Var == mb4Var2 && this.t0 == f) {
            return;
        }
        this.s0 = mb4Var2;
        this.t0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.V.d.setBackgroundBitmap(createBitmap);
    }

    public final void y0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((qs8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (fg6.a0) {
                    z = false;
                }
                if (!j21.b() && (!gj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((qs8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(fg6.M0(2131748523, null), null, z);
                    this.L.setOnClickListener(new b20((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.f0.b(s0(this.currentAccount, (qs8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new os7(this, (byte) 26));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void z0() {
        ew4 ew4Var;
        if (this.V == null || this.actionBar == null) {
            return;
        }
        boolean z = this.i0;
        int x0 = svb.x0(null, z ? svb.G6 : svb.Ik, false);
        if (x0 != this.u0) {
            this.u0 = x0;
            this.actionBar.L(x0, true);
            this.actionBar.L(x0, false);
        }
        int i = svb.Ik;
        int o = qo2.o(svb.x0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.q0 != o) {
            aVar.K(o, false);
        }
        this.W.a.g();
        os8 os8Var = this.V;
        if (os8Var != null) {
            os8Var.a.setTextColor(svb.x0(null, z ? svb.G6 : i, false));
            TextView textView = this.V.b;
            if (z) {
                i = svb.G6;
            }
            textView.setTextColor(svb.x0(null, i, false));
            mb4 mb4Var = this.V.d;
            if (mb4Var != null && (ew4Var = mb4Var.b) != null) {
                if (z) {
                    ew4Var.z = svb.Mk;
                    ew4Var.A = svb.Nk;
                }
                ew4Var.b();
            }
        }
        x0();
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}

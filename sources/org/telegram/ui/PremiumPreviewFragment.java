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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements kp7 {
    public ms0 A0;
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
    public kn8 M;
    public ro8 N;
    public int O;
    public int P;
    public we4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public eo8 V;
    public zxa W;
    public boolean X;
    public int Y;
    public int Z;
    public u99 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public yn8 e0;
    public go8 f;
    public an8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final mn8 n0;
    public final mn8 o0;
    public gs5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public la4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public ao8 v0;
    public int w;
    public rm0 w0;
    public int x;
    public final as3 x0;
    public int y;
    public final lm0 y0;
    public final lm0 z0;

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
        this.n0 = new mn8(brb.Gk, brb.Hk, brb.Ik, brb.Jk, null);
        this.p0 = gs5.e;
        mn8 mn8Var = new mn8(brb.Ck, brb.Dk, -1, -1, null);
        this.o0 = mn8Var;
        mn8Var.m = true;
        mn8Var.o = 0.0f;
        mn8Var.p = 0.0f;
        mn8Var.q = 1.0f;
        mn8Var.b = 0.0f;
        mn8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!brb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        pk4 pk4Var = new pk4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            as3 as3Var = new as3(true);
            this.x0 = as3Var;
            k15 k15Var = new k15(null);
            k15Var.d = as3Var;
            k15Var.e = -3;
            k15Var.f = pk4Var;
            this.y0 = new lm0(k15Var, k15Var, k15Var);
        } else {
            this.x0 = null;
            this.y0 = new lm0(pk4Var, pk4Var, pk4Var);
        }
        this.z0 = new lm0(pk4Var, pk4Var, pk4Var);
    }

    public static void o0(org.telegram.ui.ActionBar.e eVar, go8 go8Var, String str, nnd nndVar) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = f21.a;
        int currentAccount = eVar == null ? aec.t0 : eVar.getCurrentAccount();
        if (ye7.t1(currentAccount).y2()) {
            i5.b(currentAccount);
            return;
        }
        if (go8Var == null && (tL_help_premiumPromo = iu6.d0(currentAccount).E) != null) {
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
                    go8Var = new go8(tL_premiumSubscriptionOption3);
                } else if (i2 == 12) {
                    go8Var = new go8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        go8 go8Var2 = go8Var;
        u0();
        if (!f21.b()) {
            kr8 kr8Var = dj0.l;
            if (kr8Var == null || kr8Var.h.isEmpty()) {
                return;
            }
            if (go8Var2.f == null) {
                go8Var2.f = dj0.l;
            }
            go8Var2.a();
            if (go8Var2.g == null) {
                return;
            }
            dj0.h().p("subs", new ao((Object) eVar, currentAccount, (Object) nndVar, (Object) go8Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.H1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (go8Var2 != null && (tL_premiumSubscriptionOption = go8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.X0 = true;
                }
                m11.u(launchActivity, go8Var2.a.bot_url);
                return;
            }
            ye7 t1 = ye7.t1(currentAccount);
            if (TextUtils.isEmpty(t1.m4.M0.f)) {
                if (TextUtils.isEmpty(t1.m4.O0.f)) {
                    return;
                }
                launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + t1.m4.O0.f)), null);
                return;
            }
            launchActivity.X0 = true;
            launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + t1.m4.M0.f + "?start=" + str)), null);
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
            case op7.S /* 30 */:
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
        ye7 t1 = ye7.t1(i);
        SparseIntArray sparseIntArray = t1.F0;
        if (z) {
            arrayList.add(new fo8(12, R.drawable.filled_premium_status2, nd6.M0(2131746713, null), nd6.M0(2131746712, null)));
            arrayList.add(new fo8(35, R.drawable.premium_tags, nd6.M0(2131746699, null), nd6.M0(2131746698, null)));
            arrayList.add(new fo8(14, R.drawable.filled_premium_camera, nd6.M0(2131746711, null), nd6.M0(2131746710, null)));
        } else {
            arrayList.add(new fo8(29, R.drawable.filled_location, nd6.M0(2131746750, null), nd6.M0(2131746749, null)));
            arrayList.add(new fo8(30, R.drawable.filled_premium_hours, nd6.M0(2131746748, null), nd6.M0(2131746747, null)));
            arrayList.add(new fo8(31, R.drawable.filled_open_message, nd6.M0(2131746746, null), nd6.M0(2131746745, null)));
            arrayList.add(new fo8(32, R.drawable.premium_status, nd6.M0(2131746754, null), nd6.M0(2131746753, null)));
            arrayList.add(new fo8(33, R.drawable.filled_premium_away, nd6.M0(2131746761, null), nd6.M0(2131746760, null)));
            arrayList.add(new fo8(34, R.drawable.filled_premium_bots, nd6.M0(2131746756, null), nd6.M0(2131746755, null)));
            arrayList.add(new fo8(37, R.drawable.filled_premium_chatlink, nd6.M0(2131746759, null), nd6.M0(2131746758, null)));
            arrayList.add(new fo8(36, R.drawable.filled_premium_intro, nd6.M0(2131746752, null), nd6.M0(2131746751, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((fo8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = f21.a;
                }
            }
        }
        Collections.sort(arrayList, new mb7(t1, (byte) 3));
    }

    public static void r0(int i, ArrayList arrayList) {
        ye7 t1 = ye7.t1(i);
        String M0 = nd6.M0(2131746695, null);
        gs gsVar = t1.m4;
        byte b = 4;
        arrayList.add(new fo8(0, R.drawable.msg_premium_limits, M0, nd6.a0(null, null, 2131746694, Integer.valueOf(gsVar.u3.f()), Integer.valueOf(gsVar.i1.f()), Integer.valueOf(gsVar.m1.f()), Integer.valueOf(gsVar.n1.f()), 4)));
        arrayList.add(new fo8(14, R.drawable.msg_filled_stories, nd6.M0(2131746671, null), nd6.a0(null, null, 2131746670, new Object[0])));
        arrayList.add(new fo8(1, R.drawable.msg_premium_uploads, nd6.M0(2131746661, null), nd6.M0(2131746660, null)));
        arrayList.add(new fo8(2, R.drawable.msg_premium_speed, nd6.M0(2131746709, null), nd6.M0(2131746708, null)));
        arrayList.add(new fo8(8, R.drawable.msg_premium_voice, nd6.M0(2131746659, null), nd6.M0(2131746658, null)));
        arrayList.add(new fo8(3, R.drawable.msg_premium_ads, nd6.M0(2131746689, null), nd6.M0(2131746688, null)));
        arrayList.add(new fo8(4, R.drawable.msg_premium_reactions, nd6.M0(2131746679, null), nd6.M0(2131746678, null)));
        arrayList.add(new fo8(5, R.drawable.msg_premium_stickers, nd6.M0(2131746673, null), nd6.M0(2131746672, null)));
        arrayList.add(new fo8(11, R.drawable.msg_premium_emoji, nd6.M0(2131746704, null), nd6.M0(2131746703, null)));
        arrayList.add(new fo8(9, R.drawable.menu_premium_tools, nd6.M0(2131746722, null), nd6.M0(2131746721, null)));
        arrayList.add(new fo8(6, R.drawable.msg_premium_badge, nd6.M0(2131746684, null), nd6.M0(2131746683, null)));
        arrayList.add(new fo8(27, R.drawable.filled_messages_paid, nd6.M0(2131746686, null), nd6.M0(2131746685, null)));
        arrayList.add(new fo8(7, R.drawable.msg_premium_avatar, nd6.M0(2131746719, null), nd6.M0(2131746718, null)));
        arrayList.add(new fo8(24, R.drawable.premium_tags, nd6.M0(2131746668, null), nd6.M0(2131746666, null)));
        arrayList.add(new fo8(10, R.drawable.msg_premium_icons, nd6.M0(2131746717, null), nd6.M0(2131746716, null)));
        arrayList.add(new fo8(12, R.drawable.premium_status, nd6.M0(2131746701, null), nd6.M0(2131746700, null)));
        arrayList.add(new fo8(13, R.drawable.msg_premium_translate, nd6.M0(2131746663, null), nd6.M0(2131746662, null)));
        arrayList.add(new fo8(22, R.drawable.premium_wallpaper, nd6.M0(2131746656, null), nd6.M0(2131746655, null)));
        arrayList.add(new fo8(23, R.drawable.premium_colors, nd6.M0(2131746682, null), nd6.M0(2131746681, null)));
        arrayList.add(new fo8(26, R.drawable.menu_premium_seen, nd6.M0(2131746697, null), nd6.M0(2131746696, null)));
        arrayList.add(new fo8(28, R.drawable.filled_premium_business, nd6.M0(2131743873, null), nd6.M0(2131746714, null)));
        arrayList.add(new fo8(38, R.drawable.menu_premium_effects, nd6.M0(2131746706, null), nd6.M0(2131746705, null)));
        arrayList.add(new fo8(39, R.drawable.msg_premium_icons, nd6.M0(2131746665, null), nd6.M0(2131746664, null)));
        arrayList.add(new fo8(41, R.drawable.filled_sharing_off2_24, nd6.M0(2131746675, null), nd6.M0(2131746674, null)));
        arrayList.add(new fo8(42, R.drawable.premium_ai_editor, nd6.M0(2131746724, null), nd6.M0(2131746723, null)));
        arrayList.add(new fo8(43, R.drawable.premium_rich_editor, nd6.M0(2131746677, null), nd6.M0(2131746676, null)));
        SparseIntArray sparseIntArray = t1.E0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((fo8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = f21.a;
                }
            }
        }
        Collections.sort(arrayList, new mb7(t1, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String s0(int i, go8 go8Var) {
        String str;
        String e;
        boolean z = f21.a;
        int i2 = 2131744050;
        if (go8Var != null) {
            if (!f21.b()) {
                go8Var.a();
                if (go8Var.g == null) {
                    return nd6.M0(2131748501, null);
                }
            }
            boolean p = aec.h(i).p();
            int i3 = go8Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? go8Var.f() : go8Var.e();
            if (p) {
                i2 = z3 ? 2131743430 : 2131743431;
            } else {
                if (z3) {
                    if (ye7.t1(i).m4.c3.f) {
                        f = go8Var.e();
                    } else {
                        f = go8Var.d();
                    }
                } else if (!z2) {
                    f = go8Var.e();
                } else {
                    if (!ye7.t1(i).m4.c3.f) {
                        return nd6.a0(null, null, 2131744051, go8Var.d(), nd6.G(go8Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = go8Var.e();
                }
                i2 = 2131744056;
            }
            return nd6.a0(null, null, i2, f);
        }
        if (f21.b()) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = iu6.d0(i).E;
            if (tL_help_premiumPromo == null) {
                return nd6.M0(2131744055, null);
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
                return nd6.M0(2131744055, null);
            }
            if (tL_premiumSubscriptionOption.months != 12) {
                e = dj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
            } else {
                if (!ye7.t1(i).m4.c3.f) {
                    e = dj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
                    return nd6.a0(null, null, i2, e);
                }
                e = dj0.h().e(tL_premiumSubscriptionOption.amount / 12, tL_premiumSubscriptionOption.currency);
            }
            i2 = 2131744056;
            return nd6.a0(null, null, i2, e);
        }
        kr8 kr8Var = dj0.l;
        if (kr8Var != null) {
            ArrayList arrayList2 = kr8Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((jr8) arrayList2.get(0)).b.a;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    ir8 ir8Var = (ir8) obj;
                    if (ir8Var.d.equals("P1M")) {
                        str = ir8Var.a;
                    } else if (ir8Var.d.equals("P1Y")) {
                        if (ye7.t1(i).m4.c3.f) {
                            dj0.h();
                            str = dj0.f(ir8Var.c, 6, ir8Var.b / 12, false);
                        } else {
                            dj0.h();
                            str = dj0.f(ir8Var.c, 6, ir8Var.b, false);
                        }
                    }
                }
                i2 = 2131744056;
                return str != null ? nd6.M0(2131748501, null) : nd6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131744056;
        if (str != null) {
        }
    }

    public static void u0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(aec.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(aec.t0).sendRequest(tL_help_saveAppLog, new dg2((byte) 0));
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
        ConnectionsManager.getInstance(i).sendRequest(tL_help_saveAppLog, new dg2((byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void w0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aec.t0);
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
        connectionsManager.sendRequest(tL_help_saveAppLog, new dg2((byte) 0));
    }

    public final void A0(boolean z) {
        la4 la4Var;
        if (z != this.a0) {
            this.a0 = z;
            eo8 eo8Var = this.V;
            if (eo8Var != null && (la4Var = eo8Var.d) != null) {
                la4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public final void B0() {
        go8 go8Var;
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
        hm.T3(this.K, (getUserConfig().p() && ((go8Var = this.f) == null || go8Var.a.months >= ((go8) this.d.get(this.e)).a.months || this.q0)) ? false : true, 1.0f, true, false);
        int L = this.K.getVisibility() == 0 ? hm.L(64.0f) : 0;
        we4 we4Var = this.Q;
        we4Var.M = (this.Y + L) - hm.L(16.0f);
        we4Var.o1();
        this.Q.S = L;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        la4 la4Var;
        eo8 eo8Var = this.V;
        return eo8Var == null || (la4Var = eo8Var.d) == null || !la4Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.A0 = new ms0(this, (byte) 6);
        byte b = 1;
        this.hasOwnBackground = true;
        byte b2 = 0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int w0 = brb.w0(null, brb.Fk, false);
        int w02 = brb.w0(null, brb.Ek, false);
        int i = brb.Dk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{w0, w02, brb.w0(null, i, false), brb.w0(null, brb.Ck, false), brb.w0(null, brb.Bk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new kn8(context, null);
        this.N = new ro8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.h0;
        if (z) {
            q0(i2, arrayList, false);
            q0(this.currentAccount, arrayList2, true);
            q39.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                iu6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
                y41.a(this.currentAccount).c(null);
                if (getMessagesController().M0.isEmpty()) {
                    getMessagesController().m3();
                }
                r51 d = r51.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        } else {
            r0(i2, arrayList);
        }
        Rect rect = new Rect();
        Drawable e = b10.e(context, R.drawable.sheet_shadow_round);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(brb.h5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = hm.m;
        this.e0 = new yn8(this, context);
        amc amcVar = new amc(this.e0);
        yn8 yn8Var = this.e0;
        lm0 lm0Var = this.y0;
        lm0Var.h = amcVar;
        lm0Var.i = yn8Var;
        amc amcVar2 = new amc(this.e0);
        yn8 yn8Var2 = this.e0;
        lm0 lm0Var2 = this.z0;
        lm0Var2.h = amcVar2;
        lm0Var2.i = yn8Var2;
        u99 u99Var = new u99(context, null);
        this.a = u99Var;
        u99Var.setClipToOutline(true);
        this.a.setOutlineProvider(new dm0(this, (byte) 7));
        this.a.F0(new xn8(this, b2));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        u99 u99Var2 = this.a;
        we4 we4Var = new we4((hm.L(68.0f) + this.Y) - hm.L(16.0f), this.a);
        this.Q = we4Var;
        u99Var2.setLayoutManager(we4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.j(new ur7(this, (byte) 4));
        this.V = new eo8(this, context);
        zxa zxaVar = new zxa(context);
        this.W = zxaVar;
        zxaVar.c();
        byte b3 = 28;
        if (z) {
            zxa zxaVar2 = this.W;
            if (this.i0) {
                yxa yxaVar = zxaVar2.a;
                yxaVar.q = true;
                yxaVar.J = false;
                yxaVar.H = true;
                yxaVar.I = true;
                yxaVar.k = hm.L(-14.0f);
                yxa yxaVar2 = this.W.a;
                yxaVar2.x = (short) 2000;
                yxaVar2.y = (short) 3000;
                yxaVar2.r = (byte) 16;
                yxaVar2.G = false;
                yxaVar2.N = 28;
                yxaVar2.P = i;
            } else {
                yxa yxaVar3 = zxaVar2.a;
                yxaVar3.I = true;
                yxaVar3.k = hm.L(28.0f);
                yxa yxaVar4 = this.W.a;
                yxaVar4.x = (short) 2000;
                yxaVar4.y = (short) 3000;
                yxaVar4.r = (byte) 16;
                yxaVar4.G = false;
                yxaVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, dve.c(-2.0f, -1));
        this.e0.addView(this.V, dve.c(-2.0f, -1));
        this.a.setOnItemClickListener(new mh4(this, (byte) 22));
        this.e0.addView(this.a, dve.d(-1, -1.0f, op7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        an8 an8Var = new an8(getResourceProvider(), context, false);
        this.f0 = an8Var;
        an8Var.L = true;
        an8Var.setClickable(false);
        an8Var.w.setClickable(false);
        an8Var.setStateListAnimator(null);
        y0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        this.L.addView(this.f0, dve.c(-1.0f, -1));
        FrameLayout frameLayout = this.L;
        jm0 c = lm0Var.c(frameLayout, null, false);
        c.q(swd.j(this.resourceProvider));
        c.s(hm.L(28.0f));
        c.r(hm.L(5.0f));
        frameLayout.setBackground(c);
        s1f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, dve.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rm0 rm0Var = new rm0(lm0Var.c(this.K, null, false));
        rm0Var.b(hm.L(40.0f), false);
        this.w0 = new rm0(lm0Var.c(this.e0, null, false));
        this.K.setBackground(rm0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, dve.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        qm5 qm5Var = this.parentLayout;
        if (qm5Var == null || !((ActionBarLayout) qm5Var).U0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new tn5(this, b3));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, dve.e(-1, -2, 48));
        z0();
        B0();
        this.V.d.m(200L);
        if (this.q0) {
            hm.d3(new xn8(this, b), 400L);
        }
        iu6.d0(this.currentAccount).q1();
        w0(this.j0);
        View view = this.fragmentView;
        ez7 ez7Var = new ez7(this, (byte) 17);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(view, ez7Var);
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.m5;
        int i4 = op7.j5;
        if (i == i3 || i == i4) {
            y0(false);
            this.V.a();
        }
        if (i == op7.i5 || i == i4) {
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
    public final su3 getEdgeToEdgeSupportMode() {
        return su3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return j2f.a(new t10(this, (byte) 14), brb.Ck, brb.Dk, brb.Ek, brb.Fk, brb.Gk, brb.Hk, brb.Ik, brb.Jk, brb.Kk, brb.Mk, brb.Nk, brb.Lk, brb.Qk);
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
        as3 as3Var;
        if (Build.VERSION.SDK_INT < 31 || (as3Var = this.x0) == null) {
            return;
        }
        this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - hm.L(132.0f), this.fragmentView.getMeasuredWidth(), hm.L(48.0f) + this.fragmentView.getMeasuredHeight());
        as3Var.g(1, this.B0);
        as3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
        op7.e().b(this, op7.m5);
        op7.e().b(this, op7.i5);
        getNotificationCenter().b(this, op7.j5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                ad4.G(this.currentAccount).X(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            yvb.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.e().n(this, op7.m5);
        op7.e().n(this, op7.i5);
        getNotificationCenter().n(this, op7.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        la4 la4Var;
        super.onPause();
        eo8 eo8Var = this.V;
        if (eo8Var != null && (la4Var = eo8Var.d) != null) {
            la4Var.setDialogVisible(true);
        }
        zxa zxaVar = this.W;
        if (zxaVar != null) {
            zxaVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        la4 la4Var;
        super.onResume();
        eo8 eo8Var = this.V;
        if (eo8Var != null && (la4Var = eo8Var.d) != null) {
            la4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new s20(this, (byte) 16));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(brb.h5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            zxa zxaVar = this.W;
            if (zxaVar == null || zxaVar.a == null || this.e0 == null) {
                return;
            }
            z0();
        } catch (Exception e) {
            fd4.g(e, true);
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
        go8 go8Var;
        um umVar;
        kn8 kn8Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().e());
                if (Z1 != null) {
                    tnb tnbVar = (tnb) view;
                    tnbVar.setChecked(!tnbVar.d());
                    Z1.sponsored_enabled = tnbVar.d();
                    TL_account.toggleSponsoredMessages togglesponsoredmessages = new TL_account.toggleSponsoredMessages();
                    togglesponsoredmessages.enabled = Z1.sponsored_enabled;
                    getConnectionsManager().sendRequest(togglesponsoredmessages, new o35(this, (byte) 19));
                    getMessagesStorage().l2(Z1, false);
                    return;
                }
                return;
            }
            if (view instanceof kn8) {
                kn8 kn8Var2 = (kn8) view;
                boolean z = this.h0;
                if (!z || !getUserConfig().p()) {
                    v0(this.currentAccount, kn8Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            go8Var = (go8) arrayList.get(this.e);
                            showDialog(new jn8(this, getParentActivity(), this.currentAccount, z, kn8Var2.f.a, false, go8Var));
                            return;
                        }
                    }
                    go8Var = null;
                    showDialog(new jn8(this, getParentActivity(), this.currentAccount, z, kn8Var2.f.a, false, go8Var));
                    return;
                }
                byte b = kn8Var2.f.a;
                if (b == 29) {
                    presentFragment(new se6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new j75());
                    return;
                }
                if (b == 33) {
                    de0 de0Var = new de0(null);
                    de0Var.f = -4;
                    presentFragment(de0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new aw7());
                    return;
                }
                if (b == 34) {
                    presentFragment(new sh2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new m39());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", aec.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new co6(bundle, null));
                    return;
                }
                if (b != 12) {
                    if (b == 35) {
                        FiltersSetupActivity filtersSetupActivity = new FiltersSetupActivity();
                        filtersSetupActivity.f = true;
                        presentFragment(filtersSetupActivity);
                        return;
                    } else if (b == 36) {
                        presentFragment(new g51());
                        return;
                    } else {
                        if (b == 37) {
                            presentFragment(new n51());
                            return;
                        }
                        return;
                    }
                }
                Long i5 = nec.i(getUserConfig().f());
                yb7 yb7Var = new yb7(this, kn8Var2, (byte) 9);
                if (this.v0 == null) {
                    w3a[] w3aVarArr = new w3a[1];
                    boolean z2 = ((float) (kn8Var2.getHeight() + kn8Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float L = hm.L(330.0f);
                    Point point = hm.q;
                    int min = (int) Math.min(L, point.y * 0.75f);
                    int min2 = (int) Math.min(hm.L(324.0f), point.x * 0.95f);
                    um umVar2 = kn8Var2.h;
                    if (umVar2 != null) {
                        Drawable[] drawableArr = umVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof wm) {
                                ((wm) drawable).n(umVar2);
                            }
                            drawableArr[1] = null;
                        }
                        um umVar3 = kn8Var2.h;
                        if (umVar3 != null) {
                            umVar3.f();
                            kn8Var2.c();
                            Rect rect = hm.Q;
                            rect.set(kn8Var2.h.getBounds());
                            int L2 = z2 ? (hm.L(12.0f) + (-rect.centerY())) - min : (-(kn8Var2.getHeight() - rect.centerY())) - hm.L(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            umVar = umVar3;
                            i2 = L2;
                        } else {
                            umVar = umVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        kn8Var = kn8Var2;
                    } else {
                        umVar = null;
                        kn8Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i6 = i2;
                    zn8 zn8Var = new zn8(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, yb7Var, w3aVarArr);
                    zn8Var.h1 = true;
                    zn8Var.setSelected(i5);
                    zn8Var.setSaveState(3);
                    zn8Var.y(umVar, kn8Var);
                    ao8 ao8Var = new ao8(this, zn8Var);
                    this.v0 = ao8Var;
                    w3aVarArr[0] = ao8Var;
                    ao8Var.showAsDropDown(kn8Var2, 0, i6, 53);
                    w3aVarArr[0].a();
                }
            }
        }
    }

    public final void x0() {
        eo8 eo8Var;
        if (this.e0.getMeasuredWidth() == 0 || this.e0.getMeasuredHeight() == 0 || (eo8Var = this.V) == null || eo8Var.d == null) {
            return;
        }
        if (!this.i0) {
            int measuredWidth = this.e0.getMeasuredWidth();
            int measuredHeight = this.e0.getMeasuredHeight();
            mn8 mn8Var = this.n0;
            mn8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), mn8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
            return;
        }
        int f = co2.f(0.5f, getThemedColor(brb.Dk), getThemedColor(brb.h5));
        la4 la4Var = this.s0;
        la4 la4Var2 = this.V.d;
        if (la4Var == la4Var2 && this.t0 == f) {
            return;
        }
        this.s0 = la4Var2;
        this.t0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.V.d.setBackgroundBitmap(createBitmap);
    }

    public final void y0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((go8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (nd6.a0) {
                    z = false;
                }
                if (!f21.b() && (!dj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((go8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(nd6.M0(2131748501, null), null, z);
                    this.L.setOnClickListener(new x10((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.f0.b(s0(this.currentAccount, (go8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new b97(this, (byte) 27));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void z0() {
        au4 au4Var;
        if (this.V == null || this.actionBar == null) {
            return;
        }
        boolean z = this.i0;
        int w0 = brb.w0(null, z ? brb.G6 : brb.Kk, false);
        if (w0 != this.u0) {
            this.u0 = w0;
            this.actionBar.I(w0, true);
            this.actionBar.I(w0, false);
        }
        int i = brb.Kk;
        int p = co2.p(brb.w0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.q0 != p) {
            aVar.H(p, false);
        }
        this.W.a.g();
        eo8 eo8Var = this.V;
        if (eo8Var != null) {
            eo8Var.a.setTextColor(brb.w0(null, z ? brb.G6 : i, false));
            TextView textView = this.V.b;
            if (z) {
                i = brb.G6;
            }
            textView.setTextColor(brb.w0(null, i, false));
            la4 la4Var = this.V.d;
            if (la4Var != null && (au4Var = la4Var.b) != null) {
                if (z) {
                    au4Var.z = brb.Ok;
                    au4Var.A = brb.Pk;
                }
                au4Var.b();
            }
        }
        x0();
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}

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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements hq7 {
    public mr0 A0;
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
    public jo8 M;
    public rp8 N;
    public int O;
    public int P;
    public ve4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public ep8 V;
    public zya W;
    public boolean X;
    public int Y;
    public int Z;
    public ra9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public yo8 e0;
    public gp8 f;
    public zn8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final lo8 n0;
    public final lo8 o0;
    public os5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public t94 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public ap8 v0;
    public int w;
    public rl0 w0;
    public int x;
    public final gr3 x0;
    public int y;
    public final ll0 y0;
    public final ll0 z0;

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
        this.n0 = new lo8(xrb.Gk, xrb.Hk, xrb.Ik, xrb.Jk, null);
        this.p0 = os5.e;
        lo8 lo8Var = new lo8(xrb.Ck, xrb.Dk, -1, -1, null);
        this.o0 = lo8Var;
        lo8Var.m = true;
        lo8Var.o = 0.0f;
        lo8Var.p = 0.0f;
        lo8Var.q = 1.0f;
        lo8Var.b = 0.0f;
        lo8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!xrb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        ao4 ao4Var = new ao4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            gr3 gr3Var = new gr3(true);
            this.x0 = gr3Var;
            j15 j15Var = new j15(null);
            j15Var.d = gr3Var;
            j15Var.e = -3;
            j15Var.f = ao4Var;
            this.y0 = new ll0(j15Var, j15Var, j15Var);
        } else {
            this.x0 = null;
            this.y0 = new ll0(ao4Var, ao4Var, ao4Var);
        }
        this.z0 = new ll0(ao4Var, ao4Var, ao4Var);
    }

    public static void n0(org.telegram.ui.ActionBar.e eVar, gp8 gp8Var, String str, tod todVar) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = g11.a;
        int currentAccount = eVar == null ? wec.t0 : eVar.getCurrentAccount();
        if (ef7.s1(currentAccount).x2()) {
            i5.b(currentAccount);
            return;
        }
        if (gp8Var == null && (tL_help_premiumPromo = qu6.d0(currentAccount).E) != null) {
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
                    gp8Var = new gp8(tL_premiumSubscriptionOption3);
                } else if (i2 == 12) {
                    gp8Var = new gp8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        gp8 gp8Var2 = gp8Var;
        t0();
        if (!g11.b()) {
            ls8 ls8Var = di0.l;
            if (ls8Var == null || ls8Var.h.isEmpty()) {
                return;
            }
            if (gp8Var2.f == null) {
                gp8Var2.f = di0.l;
            }
            gp8Var2.a();
            if (gp8Var2.g == null) {
                return;
            }
            di0.h().p("subs", new an((Object) eVar, currentAccount, (Object) todVar, (Object) gp8Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.H1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (gp8Var2 != null && (tL_premiumSubscriptionOption = gp8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.X0 = true;
                }
                n01.u(launchActivity, gp8Var2.a.bot_url);
                return;
            }
            ef7 s1 = ef7.s1(currentAccount);
            if (TextUtils.isEmpty(s1.l4.N0.f)) {
                if (TextUtils.isEmpty(s1.l4.P0.f)) {
                    return;
                }
                launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + s1.l4.P0.f)), null);
                return;
            }
            launchActivity.X0 = true;
            launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + s1.l4.N0.f + "?start=" + str)), null);
        }
    }

    public static String o0(int i) {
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
            case lq7.S /* 30 */:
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

    public static void p0(int i, ArrayList arrayList, boolean z) {
        ef7 s1 = ef7.s1(i);
        SparseIntArray sparseIntArray = s1.F0;
        if (z) {
            arrayList.add(new fp8(12, R.drawable.filled_premium_status2, xd6.M0(2131746737, null), xd6.M0(2131746736, null)));
            arrayList.add(new fp8(35, R.drawable.premium_tags, xd6.M0(2131746723, null), xd6.M0(2131746722, null)));
            arrayList.add(new fp8(14, R.drawable.filled_premium_camera, xd6.M0(2131746735, null), xd6.M0(2131746734, null)));
        } else {
            arrayList.add(new fp8(29, R.drawable.filled_location, xd6.M0(2131746774, null), xd6.M0(2131746773, null)));
            arrayList.add(new fp8(30, R.drawable.filled_premium_hours, xd6.M0(2131746772, null), xd6.M0(2131746771, null)));
            arrayList.add(new fp8(31, R.drawable.filled_open_message, xd6.M0(2131746770, null), xd6.M0(2131746769, null)));
            arrayList.add(new fp8(32, R.drawable.premium_status, xd6.M0(2131746778, null), xd6.M0(2131746777, null)));
            arrayList.add(new fp8(33, R.drawable.filled_premium_away, xd6.M0(2131746785, null), xd6.M0(2131746784, null)));
            arrayList.add(new fp8(34, R.drawable.filled_premium_bots, xd6.M0(2131746780, null), xd6.M0(2131746779, null)));
            arrayList.add(new fp8(37, R.drawable.filled_premium_chatlink, xd6.M0(2131746783, null), xd6.M0(2131746782, null)));
            arrayList.add(new fp8(36, R.drawable.filled_premium_intro, xd6.M0(2131746776, null), xd6.M0(2131746775, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((fp8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = g11.a;
                }
            }
        }
        Collections.sort(arrayList, new sb7(s1, (byte) 3));
    }

    public static void q0(int i, ArrayList arrayList) {
        ef7 s1 = ef7.s1(i);
        String M0 = xd6.M0(2131746719, null);
        gr grVar = s1.l4;
        byte b = 4;
        arrayList.add(new fp8(0, R.drawable.msg_premium_limits, M0, xd6.a0(null, null, 2131746718, Integer.valueOf(grVar.v3.f()), Integer.valueOf(grVar.j1.f()), Integer.valueOf(grVar.n1.f()), Integer.valueOf(grVar.o1.f()), 4)));
        arrayList.add(new fp8(14, R.drawable.msg_filled_stories, xd6.M0(2131746695, null), xd6.a0(null, null, 2131746694, new Object[0])));
        arrayList.add(new fp8(1, R.drawable.msg_premium_uploads, xd6.M0(2131746685, null), xd6.M0(2131746684, null)));
        arrayList.add(new fp8(2, R.drawable.msg_premium_speed, xd6.M0(2131746733, null), xd6.M0(2131746732, null)));
        arrayList.add(new fp8(8, R.drawable.msg_premium_voice, xd6.M0(2131746683, null), xd6.M0(2131746682, null)));
        arrayList.add(new fp8(3, R.drawable.msg_premium_ads, xd6.M0(2131746713, null), xd6.M0(2131746712, null)));
        arrayList.add(new fp8(4, R.drawable.msg_premium_reactions, xd6.M0(2131746703, null), xd6.M0(2131746702, null)));
        arrayList.add(new fp8(5, R.drawable.msg_premium_stickers, xd6.M0(2131746697, null), xd6.M0(2131746696, null)));
        arrayList.add(new fp8(11, R.drawable.msg_premium_emoji, xd6.M0(2131746728, null), xd6.M0(2131746727, null)));
        arrayList.add(new fp8(9, R.drawable.menu_premium_tools, xd6.M0(2131746746, null), xd6.M0(2131746745, null)));
        arrayList.add(new fp8(6, R.drawable.msg_premium_badge, xd6.M0(2131746708, null), xd6.M0(2131746707, null)));
        arrayList.add(new fp8(27, R.drawable.filled_messages_paid, xd6.M0(2131746710, null), xd6.M0(2131746709, null)));
        arrayList.add(new fp8(7, R.drawable.msg_premium_avatar, xd6.M0(2131746743, null), xd6.M0(2131746742, null)));
        arrayList.add(new fp8(24, R.drawable.premium_tags, xd6.M0(2131746692, null), xd6.M0(2131746690, null)));
        arrayList.add(new fp8(10, R.drawable.msg_premium_icons, xd6.M0(2131746741, null), xd6.M0(2131746740, null)));
        arrayList.add(new fp8(12, R.drawable.premium_status, xd6.M0(2131746725, null), xd6.M0(2131746724, null)));
        arrayList.add(new fp8(13, R.drawable.msg_premium_translate, xd6.M0(2131746687, null), xd6.M0(2131746686, null)));
        arrayList.add(new fp8(22, R.drawable.premium_wallpaper, xd6.M0(2131746680, null), xd6.M0(2131746679, null)));
        arrayList.add(new fp8(23, R.drawable.premium_colors, xd6.M0(2131746706, null), xd6.M0(2131746705, null)));
        arrayList.add(new fp8(26, R.drawable.menu_premium_seen, xd6.M0(2131746721, null), xd6.M0(2131746720, null)));
        arrayList.add(new fp8(28, R.drawable.filled_premium_business, xd6.M0(2131743897, null), xd6.M0(2131746738, null)));
        arrayList.add(new fp8(38, R.drawable.menu_premium_effects, xd6.M0(2131746730, null), xd6.M0(2131746729, null)));
        arrayList.add(new fp8(39, R.drawable.msg_premium_icons, xd6.M0(2131746689, null), xd6.M0(2131746688, null)));
        arrayList.add(new fp8(41, R.drawable.filled_sharing_off2_24, xd6.M0(2131746699, null), xd6.M0(2131746698, null)));
        arrayList.add(new fp8(42, R.drawable.premium_ai_editor, xd6.M0(2131746748, null), xd6.M0(2131746747, null)));
        arrayList.add(new fp8(43, R.drawable.premium_rich_editor, xd6.M0(2131746701, null), xd6.M0(2131746700, null)));
        SparseIntArray sparseIntArray = s1.E0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((fp8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = g11.a;
                }
            }
        }
        Collections.sort(arrayList, new sb7(s1, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String r0(int i, gp8 gp8Var) {
        String str;
        String e;
        boolean z = g11.a;
        int i2 = 2131744074;
        if (gp8Var != null) {
            if (!g11.b()) {
                gp8Var.a();
                if (gp8Var.g == null) {
                    return xd6.M0(2131748525, null);
                }
            }
            boolean p = wec.h(i).p();
            int i3 = gp8Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? gp8Var.f() : gp8Var.e();
            if (p) {
                i2 = z3 ? 2131743454 : 2131743455;
            } else {
                if (z3) {
                    if (ef7.s1(i).l4.d3.f) {
                        f = gp8Var.e();
                    } else {
                        f = gp8Var.d();
                    }
                } else if (!z2) {
                    f = gp8Var.e();
                } else {
                    if (!ef7.s1(i).l4.d3.f) {
                        return xd6.a0(null, null, 2131744075, gp8Var.d(), xd6.G(gp8Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = gp8Var.e();
                }
                i2 = 2131744080;
            }
            return xd6.a0(null, null, i2, f);
        }
        if (g11.b()) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = qu6.d0(i).E;
            if (tL_help_premiumPromo == null) {
                return xd6.M0(2131744079, null);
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
                return xd6.M0(2131744079, null);
            }
            if (tL_premiumSubscriptionOption.months != 12) {
                e = di0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
            } else {
                if (!ef7.s1(i).l4.d3.f) {
                    e = di0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
                    return xd6.a0(null, null, i2, e);
                }
                e = di0.h().e(tL_premiumSubscriptionOption.amount / 12, tL_premiumSubscriptionOption.currency);
            }
            i2 = 2131744080;
            return xd6.a0(null, null, i2, e);
        }
        ls8 ls8Var = di0.l;
        if (ls8Var != null) {
            ArrayList arrayList2 = ls8Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((ks8) arrayList2.get(0)).b.a;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    js8 js8Var = (js8) obj;
                    if (js8Var.d.equals("P1M")) {
                        str = js8Var.a;
                    } else if (js8Var.d.equals("P1Y")) {
                        if (ef7.s1(i).l4.d3.f) {
                            di0.h();
                            str = di0.f(js8Var.c, 6, js8Var.b / 12, false);
                        } else {
                            di0.h();
                            str = di0.f(js8Var.c, 6, js8Var.b, false);
                        }
                    }
                }
                i2 = 2131744080;
                return str != null ? xd6.M0(2131748525, null) : xd6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131744080;
        if (str != null) {
        }
    }

    public static void t0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(wec.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(wec.t0).sendRequest(tL_help_saveAppLog, new hf2((byte) 0));
    }

    public static void u0(int i, int i2) {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_tap";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        tL_inputAppEvent.data = tL_jsonObject;
        TLRPC.TL_jsonObjectValue tL_jsonObjectValue = new TLRPC.TL_jsonObjectValue();
        String o0 = o0(i2);
        if (o0 != null) {
            TLRPC.TL_jsonString tL_jsonString = new TLRPC.TL_jsonString();
            tL_jsonString.value = o0;
            tL_jsonObjectValue.value = tL_jsonString;
        } else {
            tL_jsonObjectValue.value = new TLRPC.TL_jsonNull();
        }
        tL_jsonObjectValue.key = "item";
        tL_jsonObject.value.add(tL_jsonObjectValue);
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(i).sendRequest(tL_help_saveAppLog, new hf2((byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void v0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wec.t0);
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
        connectionsManager.sendRequest(tL_help_saveAppLog, new hf2((byte) 0));
    }

    public final void A0() {
        gp8 gp8Var;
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
        hl.U3(this.K, (getUserConfig().p() && ((gp8Var = this.f) == null || gp8Var.a.months >= ((gp8) this.d.get(this.e)).a.months || this.q0)) ? false : true, 1.0f, true, false);
        int M = this.K.getVisibility() == 0 ? hl.M(64.0f) : 0;
        ve4 ve4Var = this.Q;
        ve4Var.M = (this.Y + M) - hl.M(16.0f);
        ve4Var.o1();
        this.Q.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        t94 t94Var;
        ep8 ep8Var = this.V;
        return ep8Var == null || (t94Var = ep8Var.d) == null || !t94Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.A0 = new mr0(this, (byte) 6);
        byte b = 1;
        this.hasOwnBackground = true;
        byte b2 = 0;
        byte b3 = 3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, hl.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int w0 = xrb.w0(null, xrb.Fk, false);
        int w02 = xrb.w0(null, xrb.Ek, false);
        int i = xrb.Dk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{w0, w02, xrb.w0(null, i, false), xrb.w0(null, xrb.Ck, false), xrb.w0(null, xrb.Bk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new jo8(context, null);
        this.N = new rp8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.h0;
        if (z) {
            p0(i2, arrayList, false);
            p0(this.currentAccount, arrayList2, true);
            p49.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                qu6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
                z31.a(this.currentAccount).c(null);
                if (getMessagesController().M0.isEmpty()) {
                    getMessagesController().l3();
                }
                s41 d = s41.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        } else {
            q0(i2, arrayList);
        }
        Rect rect = new Rect();
        Drawable e = b00.e(context, R.drawable.sheet_shadow_round);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(xrb.h5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = hl.m;
        this.e0 = new yo8(this, context);
        xmc xmcVar = new xmc(this.e0);
        yo8 yo8Var = this.e0;
        ll0 ll0Var = this.y0;
        ll0Var.h = xmcVar;
        ll0Var.i = yo8Var;
        xmc xmcVar2 = new xmc(this.e0);
        yo8 yo8Var2 = this.e0;
        ll0 ll0Var2 = this.z0;
        ll0Var2.h = xmcVar2;
        ll0Var2.i = yo8Var2;
        ra9 ra9Var = new ra9(context, null);
        this.a = ra9Var;
        ra9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new dl0(this, (byte) 7));
        this.a.G0(new xo8(this, b2));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        ra9 ra9Var2 = this.a;
        ve4 ve4Var = new ve4((hl.M(68.0f) + this.Y) - hl.M(16.0f), this.a);
        this.Q = ve4Var;
        ra9Var2.setLayoutManager(ve4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.j(new jc8(this, b3));
        this.V = new ep8(this, context);
        zya zyaVar = new zya(context);
        this.W = zyaVar;
        zyaVar.c();
        byte b4 = 28;
        if (z) {
            zya zyaVar2 = this.W;
            if (this.i0) {
                yya yyaVar = zyaVar2.a;
                yyaVar.q = true;
                yyaVar.J = false;
                yyaVar.H = true;
                yyaVar.I = true;
                yyaVar.k = hl.M(-14.0f);
                yya yyaVar2 = this.W.a;
                yyaVar2.x = (short) 2000;
                yyaVar2.y = (short) 3000;
                yyaVar2.r = (byte) 16;
                yyaVar2.G = false;
                yyaVar2.N = 28;
                yyaVar2.P = i;
            } else {
                yya yyaVar3 = zyaVar2.a;
                yyaVar3.I = true;
                yyaVar3.k = hl.M(28.0f);
                yya yyaVar4 = this.W.a;
                yyaVar4.x = (short) 2000;
                yyaVar4.y = (short) 3000;
                yyaVar4.r = (byte) 16;
                yyaVar4.G = false;
                yyaVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, rwe.c(-2.0f, -1));
        this.e0.addView(this.V, rwe.c(-2.0f, -1));
        this.a.setOnItemClickListener(new di4(this, (byte) 21));
        this.e0.addView(this.a, rwe.d(-1, -1.0f, lq7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        zn8 zn8Var = new zn8(getResourceProvider(), context, false);
        this.f0 = zn8Var;
        zn8Var.L = true;
        zn8Var.setClickable(false);
        zn8Var.w.setClickable(false);
        zn8Var.setStateListAnimator(null);
        x0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        this.L.addView(this.f0, rwe.c(-1.0f, -1));
        FrameLayout frameLayout = this.L;
        jl0 c = ll0Var.c(frameLayout, null, false);
        c.q(cyd.j(this.resourceProvider));
        c.s(hl.M(28.0f));
        c.r(hl.M(5.0f));
        frameLayout.setBackground(c);
        c3f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, rwe.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rl0 rl0Var = new rl0(ll0Var.c(this.K, null, false));
        rl0Var.b(hl.M(40.0f), false);
        this.w0 = new rl0(ll0Var.c(this.e0, null, false));
        this.K.setBackground(rl0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, rwe.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        zm5 zm5Var = this.parentLayout;
        if (zm5Var == null || !((ActionBarLayout) zm5Var).U0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new co5(this, b4));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, rwe.e(-1, -2, 48));
        y0();
        A0();
        this.V.d.m(200L);
        if (this.q0) {
            hl.e3(new xo8(this, b), 400L);
        }
        qu6.d0(this.currentAccount).q1();
        v0(this.j0);
        View view = this.fragmentView;
        o28 o28Var = new o28((Object) this, (byte) 14);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(view, o28Var);
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.m5;
        int i4 = lq7.j5;
        if (i == i3 || i == i4) {
            x0(false);
            this.V.a();
        }
        if (i == lq7.i5 || i == i4) {
            this.V.b();
            this.V.a();
            A0();
            this.a.getAdapter().f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final xt3 getEdgeToEdgeSupportMode() {
        return xt3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return s3f.a(new t00(this, (byte) 14), xrb.Ck, xrb.Dk, xrb.Ek, xrb.Fk, xrb.Gk, xrb.Hk, xrb.Ik, xrb.Jk, xrb.Kk, xrb.Mk, xrb.Nk, xrb.Lk, xrb.Qk);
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

    public final void m0() {
        gr3 gr3Var;
        if (Build.VERSION.SDK_INT < 31 || (gr3Var = this.x0) == null) {
            return;
        }
        this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - hl.M(132.0f), this.fragmentView.getMeasuredWidth(), hl.M(48.0f) + this.fragmentView.getMeasuredHeight());
        gr3Var.g(1, this.B0);
        gr3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        z0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (getMessagesController().M3()) {
            return false;
        }
        lq7.e().b(this, lq7.m5);
        lq7.e().b(this, lq7.i5);
        getNotificationCenter().b(this, lq7.j5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                zc4.H(this.currentAccount).Y(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            uwb.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.e().n(this, lq7.m5);
        lq7.e().n(this, lq7.i5);
        getNotificationCenter().n(this, lq7.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        t94 t94Var;
        super.onPause();
        ep8 ep8Var = this.V;
        if (ep8Var != null && (t94Var = ep8Var.d) != null) {
            t94Var.setDialogVisible(true);
        }
        zya zyaVar = this.W;
        if (zyaVar != null) {
            zyaVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        t94 t94Var;
        super.onResume();
        ep8 ep8Var = this.V;
        if (ep8Var != null && (t94Var = ep8Var.d) != null) {
            t94Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new s10(this, (byte) 16));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(xrb.h5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            zya zyaVar = this.W;
            if (zyaVar == null || zyaVar.a == null || this.e0 == null) {
                return;
            }
            y0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(int i, View view) {
        gp8 gp8Var;
        ul ulVar;
        jo8 jo8Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
                if (Y1 != null) {
                    pob pobVar = (pob) view;
                    pobVar.setChecked(!pobVar.d());
                    Y1.sponsored_enabled = pobVar.d();
                    TL_account.toggleSponsoredMessages togglesponsoredmessages = new TL_account.toggleSponsoredMessages();
                    togglesponsoredmessages.enabled = Y1.sponsored_enabled;
                    getConnectionsManager().sendRequest(togglesponsoredmessages, new o35(this, (byte) 19));
                    getMessagesStorage().l2(Y1, false);
                    return;
                }
                return;
            }
            if (view instanceof jo8) {
                jo8 jo8Var2 = (jo8) view;
                boolean z = this.h0;
                if (!z || !getUserConfig().p()) {
                    u0(this.currentAccount, jo8Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            gp8Var = (gp8) arrayList.get(this.e);
                            showDialog(new io8(this, getParentActivity(), this.currentAccount, z, jo8Var2.f.a, false, gp8Var));
                            return;
                        }
                    }
                    gp8Var = null;
                    showDialog(new io8(this, getParentActivity(), this.currentAccount, z, jo8Var2.f.a, false, gp8Var));
                    return;
                }
                byte b = jo8Var2.f.a;
                if (b == 29) {
                    presentFragment(new cf6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new r75());
                    return;
                }
                if (b == 33) {
                    dd0 dd0Var = new dd0(null);
                    dd0Var.f = -4;
                    presentFragment(dd0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new yw7());
                    return;
                }
                if (b == 34) {
                    presentFragment(new wg2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new l49());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", wec.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new lo6(bundle, null));
                    return;
                }
                if (b != 12) {
                    if (b == 35) {
                        FiltersSetupActivity filtersSetupActivity = new FiltersSetupActivity();
                        filtersSetupActivity.f = true;
                        presentFragment(filtersSetupActivity);
                        return;
                    } else if (b == 36) {
                        presentFragment(new h41());
                        return;
                    } else {
                        if (b == 37) {
                            presentFragment(new o41());
                            return;
                        }
                        return;
                    }
                }
                Long i5 = jfc.i(getUserConfig().f());
                sc7 sc7Var = new sc7(this, jo8Var2, (byte) 8);
                if (this.v0 == null) {
                    v4a[] v4aVarArr = new v4a[1];
                    boolean z2 = ((float) (jo8Var2.getHeight() + jo8Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = hl.M(330.0f);
                    Point point = hl.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(hl.M(324.0f), point.x * 0.95f);
                    ul ulVar2 = jo8Var2.h;
                    if (ulVar2 != null) {
                        Drawable[] drawableArr = ulVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof wl) {
                                ((wl) drawable).n(ulVar2);
                            }
                            drawableArr[1] = null;
                        }
                        ul ulVar3 = jo8Var2.h;
                        if (ulVar3 != null) {
                            ulVar3.f();
                            jo8Var2.c();
                            Rect rect = hl.Q;
                            rect.set(jo8Var2.h.getBounds());
                            int M2 = z2 ? (hl.M(12.0f) + (-rect.centerY())) - min : (-(jo8Var2.getHeight() - rect.centerY())) - hl.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            ulVar = ulVar3;
                            i2 = M2;
                        } else {
                            ulVar = ulVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        jo8Var = jo8Var2;
                    } else {
                        ulVar = null;
                        jo8Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i6 = i2;
                    zo8 zo8Var = new zo8(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, sc7Var, v4aVarArr);
                    zo8Var.h1 = true;
                    zo8Var.setSelected(i5);
                    zo8Var.setSaveState(3);
                    zo8Var.y(ulVar, jo8Var);
                    ap8 ap8Var = new ap8(this, zo8Var);
                    this.v0 = ap8Var;
                    v4aVarArr[0] = ap8Var;
                    ap8Var.showAsDropDown(jo8Var2, 0, i6, 53);
                    v4aVarArr[0].a();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        Dialog showDialog = super.showDialog(dialog);
        z0(showDialog != null);
        return showDialog;
    }

    public final void w0() {
        ep8 ep8Var;
        if (this.e0.getMeasuredWidth() == 0 || this.e0.getMeasuredHeight() == 0 || (ep8Var = this.V) == null || ep8Var.d == null) {
            return;
        }
        if (!this.i0) {
            int measuredWidth = this.e0.getMeasuredWidth();
            int measuredHeight = this.e0.getMeasuredHeight();
            lo8 lo8Var = this.n0;
            lo8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), lo8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
            return;
        }
        int f = fn2.f(0.5f, getThemedColor(xrb.Dk), getThemedColor(xrb.h5));
        t94 t94Var = this.s0;
        t94 t94Var2 = this.V.d;
        if (t94Var == t94Var2 && this.t0 == f) {
            return;
        }
        this.s0 = t94Var2;
        this.t0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.V.d.setBackgroundBitmap(createBitmap);
    }

    public final void x0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((gp8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (xd6.a0) {
                    z = false;
                }
                if (!g11.b() && (!di0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((gp8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(xd6.M0(2131748525, null), null, z);
                    this.L.setOnClickListener(new x00((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.f0.b(r0(this.currentAccount, (gp8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new tt7(this, (byte) 25));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void y0() {
        au4 au4Var;
        if (this.V == null || this.actionBar == null) {
            return;
        }
        boolean z = this.i0;
        int w0 = xrb.w0(null, z ? xrb.G6 : xrb.Kk, false);
        if (w0 != this.u0) {
            this.u0 = w0;
            this.actionBar.H(w0, true);
            this.actionBar.H(w0, false);
        }
        int i = xrb.Kk;
        int o = fn2.o(xrb.w0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.q0 != o) {
            aVar.G(o, false);
        }
        this.W.a.g();
        ep8 ep8Var = this.V;
        if (ep8Var != null) {
            ep8Var.a.setTextColor(xrb.w0(null, z ? xrb.G6 : i, false));
            TextView textView = this.V.b;
            if (z) {
                i = xrb.G6;
            }
            textView.setTextColor(xrb.w0(null, i, false));
            t94 t94Var = this.V.d;
            if (t94Var != null && (au4Var = t94Var.b) != null) {
                if (z) {
                    au4Var.z = xrb.Ok;
                    au4Var.A = xrb.Pk;
                }
                au4Var.b();
            }
        }
        w0();
    }

    public final void z0(boolean z) {
        t94 t94Var;
        if (z != this.a0) {
            this.a0 = z;
            ep8 ep8Var = this.V;
            if (ep8Var != null && (t94Var = ep8Var.d) != null) {
                t94Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}

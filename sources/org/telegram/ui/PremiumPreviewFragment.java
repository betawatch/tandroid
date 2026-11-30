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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements ap7 {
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
    public bn8 M;
    public jo8 N;
    public int O;
    public int P;
    public pe4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public wn8 V;
    public sxa W;
    public boolean X;
    public int Y;
    public int Z;
    public l99 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public qn8 e0;
    public yn8 f;
    public rm8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final dn8 n0;
    public final dn8 o0;
    public lr5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public r94 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public sn8 v0;
    public int w;
    public rl0 w0;
    public int x;
    public final dr3 x0;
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
        this.n0 = new dn8(pqb.Gk, pqb.Hk, pqb.Ik, pqb.Jk, null);
        this.p0 = lr5.e;
        dn8 dn8Var = new dn8(pqb.Ck, pqb.Dk, -1, -1, null);
        this.o0 = dn8Var;
        dn8Var.m = true;
        dn8Var.o = 0.0f;
        dn8Var.p = 0.0f;
        dn8Var.q = 1.0f;
        dn8Var.b = 0.0f;
        dn8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!pqb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        vn4 vn4Var = new vn4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            dr3 dr3Var = new dr3(true);
            this.x0 = dr3Var;
            o05 o05Var = new o05(null);
            o05Var.d = dr3Var;
            o05Var.e = -3;
            o05Var.f = vn4Var;
            this.y0 = new ll0(o05Var, o05Var, o05Var);
        } else {
            this.x0 = null;
            this.y0 = new ll0(vn4Var, vn4Var, vn4Var);
        }
        this.z0 = new ll0(vn4Var, vn4Var, vn4Var);
    }

    public static void m0(org.telegram.ui.ActionBar.e eVar, yn8 yn8Var, String str, bnd bndVar) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = g11.a;
        int currentAccount = eVar == null ? pdc.t0 : eVar.getCurrentAccount();
        if (ce7.s1(currentAccount).x2()) {
            i5.b(currentAccount);
            return;
        }
        if (yn8Var == null && (tL_help_premiumPromo = ot6.d0(currentAccount).E) != null) {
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
                    yn8Var = new yn8(tL_premiumSubscriptionOption3);
                } else if (i2 == 12) {
                    yn8Var = new yn8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        yn8 yn8Var2 = yn8Var;
        s0();
        if (!g11.b()) {
            cr8 cr8Var = di0.l;
            if (cr8Var == null || cr8Var.h.isEmpty()) {
                return;
            }
            if (yn8Var2.f == null) {
                yn8Var2.f = di0.l;
            }
            yn8Var2.a();
            if (yn8Var2.g == null) {
                return;
            }
            di0.h().p("subs", new zm((Object) eVar, currentAccount, (Object) bndVar, (Object) yn8Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.H1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (yn8Var2 != null && (tL_premiumSubscriptionOption = yn8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.X0 = true;
                }
                n01.u(launchActivity, yn8Var2.a.bot_url);
                return;
            }
            ce7 s1 = ce7.s1(currentAccount);
            if (TextUtils.isEmpty(s1.l4.M0.f)) {
                if (TextUtils.isEmpty(s1.l4.O0.f)) {
                    return;
                }
                launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + s1.l4.O0.f)), null);
                return;
            }
            launchActivity.X0 = true;
            launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + s1.l4.M0.f + "?start=" + str)), null);
        }
    }

    public static String n0(int i) {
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
            case ep7.S /* 30 */:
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

    public static void o0(int i, ArrayList arrayList, boolean z) {
        ce7 s1 = ce7.s1(i);
        SparseIntArray sparseIntArray = s1.F0;
        if (z) {
            arrayList.add(new xn8(12, R.drawable.filled_premium_status2, sc6.M0(2131746737, null), sc6.M0(2131746736, null)));
            arrayList.add(new xn8(35, R.drawable.premium_tags, sc6.M0(2131746723, null), sc6.M0(2131746722, null)));
            arrayList.add(new xn8(14, R.drawable.filled_premium_camera, sc6.M0(2131746735, null), sc6.M0(2131746734, null)));
        } else {
            arrayList.add(new xn8(29, R.drawable.filled_location, sc6.M0(2131746774, null), sc6.M0(2131746773, null)));
            arrayList.add(new xn8(30, R.drawable.filled_premium_hours, sc6.M0(2131746772, null), sc6.M0(2131746771, null)));
            arrayList.add(new xn8(31, R.drawable.filled_open_message, sc6.M0(2131746770, null), sc6.M0(2131746769, null)));
            arrayList.add(new xn8(32, R.drawable.premium_status, sc6.M0(2131746778, null), sc6.M0(2131746777, null)));
            arrayList.add(new xn8(33, R.drawable.filled_premium_away, sc6.M0(2131746785, null), sc6.M0(2131746784, null)));
            arrayList.add(new xn8(34, R.drawable.filled_premium_bots, sc6.M0(2131746780, null), sc6.M0(2131746779, null)));
            arrayList.add(new xn8(37, R.drawable.filled_premium_chatlink, sc6.M0(2131746783, null), sc6.M0(2131746782, null)));
            arrayList.add(new xn8(36, R.drawable.filled_premium_intro, sc6.M0(2131746776, null), sc6.M0(2131746775, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((xn8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = g11.a;
                }
            }
        }
        Collections.sort(arrayList, new qa7(s1, (byte) 3));
    }

    public static void p0(int i, ArrayList arrayList) {
        ce7 s1 = ce7.s1(i);
        String M0 = sc6.M0(2131746719, null);
        gr grVar = s1.l4;
        byte b = 4;
        arrayList.add(new xn8(0, R.drawable.msg_premium_limits, M0, sc6.a0(null, null, 2131746718, Integer.valueOf(grVar.u3.f()), Integer.valueOf(grVar.i1.f()), Integer.valueOf(grVar.m1.f()), Integer.valueOf(grVar.n1.f()), 4)));
        arrayList.add(new xn8(14, R.drawable.msg_filled_stories, sc6.M0(2131746695, null), sc6.a0(null, null, 2131746694, new Object[0])));
        arrayList.add(new xn8(1, R.drawable.msg_premium_uploads, sc6.M0(2131746685, null), sc6.M0(2131746684, null)));
        arrayList.add(new xn8(2, R.drawable.msg_premium_speed, sc6.M0(2131746733, null), sc6.M0(2131746732, null)));
        arrayList.add(new xn8(8, R.drawable.msg_premium_voice, sc6.M0(2131746683, null), sc6.M0(2131746682, null)));
        arrayList.add(new xn8(3, R.drawable.msg_premium_ads, sc6.M0(2131746713, null), sc6.M0(2131746712, null)));
        arrayList.add(new xn8(4, R.drawable.msg_premium_reactions, sc6.M0(2131746703, null), sc6.M0(2131746702, null)));
        arrayList.add(new xn8(5, R.drawable.msg_premium_stickers, sc6.M0(2131746697, null), sc6.M0(2131746696, null)));
        arrayList.add(new xn8(11, R.drawable.msg_premium_emoji, sc6.M0(2131746728, null), sc6.M0(2131746727, null)));
        arrayList.add(new xn8(9, R.drawable.menu_premium_tools, sc6.M0(2131746746, null), sc6.M0(2131746745, null)));
        arrayList.add(new xn8(6, R.drawable.msg_premium_badge, sc6.M0(2131746708, null), sc6.M0(2131746707, null)));
        arrayList.add(new xn8(27, R.drawable.filled_messages_paid, sc6.M0(2131746710, null), sc6.M0(2131746709, null)));
        arrayList.add(new xn8(7, R.drawable.msg_premium_avatar, sc6.M0(2131746743, null), sc6.M0(2131746742, null)));
        arrayList.add(new xn8(24, R.drawable.premium_tags, sc6.M0(2131746692, null), sc6.M0(2131746690, null)));
        arrayList.add(new xn8(10, R.drawable.msg_premium_icons, sc6.M0(2131746741, null), sc6.M0(2131746740, null)));
        arrayList.add(new xn8(12, R.drawable.premium_status, sc6.M0(2131746725, null), sc6.M0(2131746724, null)));
        arrayList.add(new xn8(13, R.drawable.msg_premium_translate, sc6.M0(2131746687, null), sc6.M0(2131746686, null)));
        arrayList.add(new xn8(22, R.drawable.premium_wallpaper, sc6.M0(2131746680, null), sc6.M0(2131746679, null)));
        arrayList.add(new xn8(23, R.drawable.premium_colors, sc6.M0(2131746706, null), sc6.M0(2131746705, null)));
        arrayList.add(new xn8(26, R.drawable.menu_premium_seen, sc6.M0(2131746721, null), sc6.M0(2131746720, null)));
        arrayList.add(new xn8(28, R.drawable.filled_premium_business, sc6.M0(2131743897, null), sc6.M0(2131746738, null)));
        arrayList.add(new xn8(38, R.drawable.menu_premium_effects, sc6.M0(2131746730, null), sc6.M0(2131746729, null)));
        arrayList.add(new xn8(39, R.drawable.msg_premium_icons, sc6.M0(2131746689, null), sc6.M0(2131746688, null)));
        arrayList.add(new xn8(41, R.drawable.filled_sharing_off2_24, sc6.M0(2131746699, null), sc6.M0(2131746698, null)));
        arrayList.add(new xn8(42, R.drawable.premium_ai_editor, sc6.M0(2131746748, null), sc6.M0(2131746747, null)));
        arrayList.add(new xn8(43, R.drawable.premium_rich_editor, sc6.M0(2131746701, null), sc6.M0(2131746700, null)));
        SparseIntArray sparseIntArray = s1.E0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((xn8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = g11.a;
                }
            }
        }
        Collections.sort(arrayList, new qa7(s1, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String q0(int i, yn8 yn8Var) {
        String str;
        String e;
        boolean z = g11.a;
        int i2 = 2131744074;
        if (yn8Var != null) {
            if (!g11.b()) {
                yn8Var.a();
                if (yn8Var.g == null) {
                    return sc6.M0(2131748525, null);
                }
            }
            boolean p = pdc.h(i).p();
            int i3 = yn8Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? yn8Var.f() : yn8Var.e();
            if (p) {
                i2 = z3 ? 2131743454 : 2131743455;
            } else {
                if (z3) {
                    if (ce7.s1(i).l4.c3.f) {
                        f = yn8Var.e();
                    } else {
                        f = yn8Var.d();
                    }
                } else if (!z2) {
                    f = yn8Var.e();
                } else {
                    if (!ce7.s1(i).l4.c3.f) {
                        return sc6.a0(null, null, 2131744075, yn8Var.d(), sc6.G(yn8Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = yn8Var.e();
                }
                i2 = 2131744080;
            }
            return sc6.a0(null, null, i2, f);
        }
        if (g11.b()) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = ot6.d0(i).E;
            if (tL_help_premiumPromo == null) {
                return sc6.M0(2131744079, null);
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
                return sc6.M0(2131744079, null);
            }
            if (tL_premiumSubscriptionOption.months != 12) {
                e = di0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
            } else {
                if (!ce7.s1(i).l4.c3.f) {
                    e = di0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
                    return sc6.a0(null, null, i2, e);
                }
                e = di0.h().e(tL_premiumSubscriptionOption.amount / 12, tL_premiumSubscriptionOption.currency);
            }
            i2 = 2131744080;
            return sc6.a0(null, null, i2, e);
        }
        cr8 cr8Var = di0.l;
        if (cr8Var != null) {
            ArrayList arrayList2 = cr8Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((br8) arrayList2.get(0)).b.a;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    ar8 ar8Var = (ar8) obj;
                    if (ar8Var.d.equals("P1M")) {
                        str = ar8Var.a;
                    } else if (ar8Var.d.equals("P1Y")) {
                        if (ce7.s1(i).l4.c3.f) {
                            di0.h();
                            str = di0.f(ar8Var.c, 6, ar8Var.b / 12, false);
                        } else {
                            di0.h();
                            str = di0.f(ar8Var.c, 6, ar8Var.b, false);
                        }
                    }
                }
                i2 = 2131744080;
                return str != null ? sc6.M0(2131748525, null) : sc6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131744080;
        if (str != null) {
        }
    }

    public static void s0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(pdc.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(pdc.t0).sendRequest(tL_help_saveAppLog, new gf2((byte) 0));
    }

    public static void t0(int i, int i2) {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_tap";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        tL_inputAppEvent.data = tL_jsonObject;
        TLRPC.TL_jsonObjectValue tL_jsonObjectValue = new TLRPC.TL_jsonObjectValue();
        String n0 = n0(i2);
        if (n0 != null) {
            TLRPC.TL_jsonString tL_jsonString = new TLRPC.TL_jsonString();
            tL_jsonString.value = n0;
            tL_jsonObjectValue.value = tL_jsonString;
        } else {
            tL_jsonObjectValue.value = new TLRPC.TL_jsonNull();
        }
        tL_jsonObjectValue.key = "item";
        tL_jsonObject.value.add(tL_jsonObjectValue);
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(i).sendRequest(tL_help_saveAppLog, new gf2((byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void u0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(pdc.t0);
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
        connectionsManager.sendRequest(tL_help_saveAppLog, new gf2((byte) 0));
    }

    public final void A0() {
        yn8 yn8Var;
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
        gl.U3(this.K, (getUserConfig().p() && ((yn8Var = this.f) == null || yn8Var.a.months >= ((yn8) this.d.get(this.e)).a.months || this.q0)) ? false : true, 1.0f, true, false);
        int M = this.K.getVisibility() == 0 ? gl.M(64.0f) : 0;
        pe4 pe4Var = this.Q;
        pe4Var.M = (this.Y + M) - gl.M(16.0f);
        pe4Var.o1();
        this.Q.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        r94 r94Var;
        wn8 wn8Var = this.V;
        return wn8Var == null || (r94Var = wn8Var.d) == null || !r94Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.A0 = new mr0(this, (byte) 6);
        byte b = 1;
        this.hasOwnBackground = true;
        byte b2 = 0;
        byte b3 = 3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int w0 = pqb.w0(null, pqb.Fk, false);
        int w02 = pqb.w0(null, pqb.Ek, false);
        int i = pqb.Dk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{w0, w02, pqb.w0(null, i, false), pqb.w0(null, pqb.Ck, false), pqb.w0(null, pqb.Bk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new bn8(context, null);
        this.N = new jo8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.h0;
        if (z) {
            o0(i2, arrayList, false);
            o0(this.currentAccount, arrayList2, true);
            j39.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                ot6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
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
            p0(i2, arrayList);
        }
        Rect rect = new Rect();
        Drawable e = b00.e(context, R.drawable.sheet_shadow_round);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(pqb.h5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = gl.m;
        this.e0 = new qn8(this, context);
        plc plcVar = new plc(this.e0);
        qn8 qn8Var = this.e0;
        ll0 ll0Var = this.y0;
        ll0Var.h = plcVar;
        ll0Var.i = qn8Var;
        plc plcVar2 = new plc(this.e0);
        qn8 qn8Var2 = this.e0;
        ll0 ll0Var2 = this.z0;
        ll0Var2.h = plcVar2;
        ll0Var2.i = qn8Var2;
        l99 l99Var = new l99(context, null);
        this.a = l99Var;
        l99Var.setClipToOutline(true);
        this.a.setOutlineProvider(new dl0(this, (byte) 7));
        this.a.G0(new pn8(this, b2));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        l99 l99Var2 = this.a;
        pe4 pe4Var = new pe4((gl.M(68.0f) + this.Y) - gl.M(16.0f), this.a);
        this.Q = pe4Var;
        l99Var2.setLayoutManager(pe4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.j(new cb8(this, b3));
        this.V = new wn8(this, context);
        sxa sxaVar = new sxa(context);
        this.W = sxaVar;
        sxaVar.c();
        byte b4 = 28;
        if (z) {
            sxa sxaVar2 = this.W;
            if (this.i0) {
                rxa rxaVar = sxaVar2.a;
                rxaVar.q = true;
                rxaVar.J = false;
                rxaVar.H = true;
                rxaVar.I = true;
                rxaVar.k = gl.M(-14.0f);
                rxa rxaVar2 = this.W.a;
                rxaVar2.x = (short) 2000;
                rxaVar2.y = (short) 3000;
                rxaVar2.r = (byte) 16;
                rxaVar2.G = false;
                rxaVar2.N = 28;
                rxaVar2.P = i;
            } else {
                rxa rxaVar3 = sxaVar2.a;
                rxaVar3.I = true;
                rxaVar3.k = gl.M(28.0f);
                rxa rxaVar4 = this.W.a;
                rxaVar4.x = (short) 2000;
                rxaVar4.y = (short) 3000;
                rxaVar4.r = (byte) 16;
                rxaVar4.G = false;
                rxaVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, que.c(-2.0f, -1));
        this.e0.addView(this.V, que.c(-2.0f, -1));
        this.a.setOnItemClickListener(new wh4(this, (byte) 21));
        this.e0.addView(this.a, que.d(-1, -1.0f, ep7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        rm8 rm8Var = new rm8(getResourceProvider(), context, false);
        this.f0 = rm8Var;
        rm8Var.L = true;
        rm8Var.setClickable(false);
        rm8Var.w.setClickable(false);
        rm8Var.setStateListAnimator(null);
        x0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.L.addView(this.f0, que.c(-1.0f, -1));
        FrameLayout frameLayout = this.L;
        jl0 c = ll0Var.c(frameLayout, null, false);
        c.q(awd.j(this.resourceProvider));
        c.s(gl.M(28.0f));
        c.r(gl.M(5.0f));
        frameLayout.setBackground(c);
        g1f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, que.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rl0 rl0Var = new rl0(ll0Var.c(this.K, null, false));
        rl0Var.b(gl.M(40.0f), false);
        this.w0 = new rl0(ll0Var.c(this.e0, null, false));
        this.K.setBackground(rl0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, que.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        vl5 vl5Var = this.parentLayout;
        if (vl5Var == null || !((ActionBarLayout) vl5Var).U0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new ym5(this, b4));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, que.e(-1, -2, 48));
        y0();
        A0();
        this.V.d.m(200L);
        if (this.q0) {
            gl.e3(new pn8(this, b), 400L);
        }
        ot6.d0(this.currentAccount).q1();
        u0(this.j0);
        View view = this.fragmentView;
        t08 t08Var = new t08((Object) this, (byte) 15);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(view, t08Var);
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.m5;
        int i4 = ep7.j5;
        if (i == i3 || i == i4) {
            x0(false);
            this.V.a();
        }
        if (i == ep7.i5 || i == i4) {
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
    public final tt3 getEdgeToEdgeSupportMode() {
        return tt3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return x1f.a(new t00(this, (byte) 14), pqb.Ck, pqb.Dk, pqb.Ek, pqb.Fk, pqb.Gk, pqb.Hk, pqb.Ik, pqb.Jk, pqb.Kk, pqb.Mk, pqb.Nk, pqb.Lk, pqb.Qk);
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

    public final void l0() {
        dr3 dr3Var;
        if (Build.VERSION.SDK_INT < 31 || (dr3Var = this.x0) == null) {
            return;
        }
        this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - gl.M(132.0f), this.fragmentView.getMeasuredWidth(), gl.M(48.0f) + this.fragmentView.getMeasuredHeight());
        dr3Var.g(1, this.B0);
        dr3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
        ep7.e().b(this, ep7.m5);
        ep7.e().b(this, ep7.i5);
        getNotificationCenter().b(this, ep7.j5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                tc4.H(this.currentAccount).Y(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            ovb.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.e().n(this, ep7.m5);
        ep7.e().n(this, ep7.i5);
        getNotificationCenter().n(this, ep7.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        r94 r94Var;
        super.onPause();
        wn8 wn8Var = this.V;
        if (wn8Var != null && (r94Var = wn8Var.d) != null) {
            r94Var.setDialogVisible(true);
        }
        sxa sxaVar = this.W;
        if (sxaVar != null) {
            sxaVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        r94 r94Var;
        super.onResume();
        wn8 wn8Var = this.V;
        if (wn8Var != null && (r94Var = wn8Var.d) != null) {
            r94Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new s10(this, (byte) 16));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(pqb.h5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            sxa sxaVar = this.W;
            if (sxaVar == null || sxaVar.a == null || this.e0 == null) {
                return;
            }
            y0();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x024d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0(int i, View view) {
        yn8 yn8Var;
        tl tlVar;
        bn8 bn8Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
                if (Y1 != null) {
                    hnb hnbVar = (hnb) view;
                    hnbVar.setChecked(!hnbVar.d());
                    Y1.sponsored_enabled = hnbVar.d();
                    TL_account.toggleSponsoredMessages togglesponsoredmessages = new TL_account.toggleSponsoredMessages();
                    togglesponsoredmessages.enabled = Y1.sponsored_enabled;
                    getConnectionsManager().sendRequest(togglesponsoredmessages, new t25(this, (byte) 19));
                    getMessagesStorage().l2(Y1, false);
                    return;
                }
                return;
            }
            if (view instanceof bn8) {
                bn8 bn8Var2 = (bn8) view;
                boolean z = this.h0;
                if (!z || !getUserConfig().p()) {
                    t0(this.currentAccount, bn8Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            yn8Var = (yn8) arrayList.get(this.e);
                            showDialog(new an8(this, getParentActivity(), this.currentAccount, z, bn8Var2.f.a, false, yn8Var));
                            return;
                        }
                    }
                    yn8Var = null;
                    showDialog(new an8(this, getParentActivity(), this.currentAccount, z, bn8Var2.f.a, false, yn8Var));
                    return;
                }
                byte b = bn8Var2.f.a;
                if (b == 29) {
                    presentFragment(new xd6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new o65());
                    return;
                }
                if (b == 33) {
                    dd0 dd0Var = new dd0(null);
                    dd0Var.f = -4;
                    presentFragment(dd0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new rv7());
                    return;
                }
                if (b == 34) {
                    presentFragment(new vg2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new f39());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", pdc.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new jn6(bundle, null));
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
                Long i5 = cec.i(getUserConfig().f());
                qb7 qb7Var = new qb7(this, bn8Var2, (byte) 7);
                if (this.v0 == null) {
                    o3a[] o3aVarArr = new o3a[1];
                    boolean z2 = ((float) (bn8Var2.getHeight() + bn8Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = gl.M(330.0f);
                    Point point = gl.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(gl.M(324.0f), point.x * 0.95f);
                    tl tlVar2 = bn8Var2.h;
                    if (tlVar2 != null) {
                        Drawable[] drawableArr = tlVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof vl) {
                                ((vl) drawable).n(tlVar2);
                            }
                            drawableArr[1] = null;
                        }
                        tl tlVar3 = bn8Var2.h;
                        if (tlVar3 != null) {
                            tlVar3.f();
                            bn8Var2.c();
                            Rect rect = gl.Q;
                            rect.set(bn8Var2.h.getBounds());
                            int M2 = z2 ? (gl.M(12.0f) + (-rect.centerY())) - min : (-(bn8Var2.getHeight() - rect.centerY())) - gl.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            tlVar = tlVar3;
                            i2 = M2;
                        } else {
                            tlVar = tlVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        bn8Var = bn8Var2;
                    } else {
                        tlVar = null;
                        bn8Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i6 = i2;
                    rn8 rn8Var = new rn8(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, qb7Var, o3aVarArr);
                    rn8Var.h1 = true;
                    rn8Var.setSelected(i5);
                    rn8Var.setSaveState(3);
                    rn8Var.y(tlVar, bn8Var);
                    sn8 sn8Var = new sn8(this, rn8Var);
                    this.v0 = sn8Var;
                    o3aVarArr[0] = sn8Var;
                    sn8Var.showAsDropDown(bn8Var2, 0, i6, 53);
                    o3aVarArr[0].a();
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
        wn8 wn8Var;
        if (this.e0.getMeasuredWidth() == 0 || this.e0.getMeasuredHeight() == 0 || (wn8Var = this.V) == null || wn8Var.d == null) {
            return;
        }
        if (!this.i0) {
            int measuredWidth = this.e0.getMeasuredWidth();
            int measuredHeight = this.e0.getMeasuredHeight();
            dn8 dn8Var = this.n0;
            dn8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), dn8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
            return;
        }
        int f = en2.f(0.5f, getThemedColor(pqb.Dk), getThemedColor(pqb.h5));
        r94 r94Var = this.s0;
        r94 r94Var2 = this.V.d;
        if (r94Var == r94Var2 && this.t0 == f) {
            return;
        }
        this.s0 = r94Var2;
        this.t0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.V.d.setBackgroundBitmap(createBitmap);
    }

    public final void x0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((yn8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (sc6.a0) {
                    z = false;
                }
                if (!g11.b() && (!di0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((yn8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(sc6.M0(2131748525, null), null, z);
                    this.L.setOnClickListener(new x00((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.f0.b(q0(this.currentAccount, (yn8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new ls7(this, (byte) 25));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void y0() {
        vt4 vt4Var;
        if (this.V == null || this.actionBar == null) {
            return;
        }
        boolean z = this.i0;
        int w0 = pqb.w0(null, z ? pqb.G6 : pqb.Kk, false);
        if (w0 != this.u0) {
            this.u0 = w0;
            this.actionBar.H(w0, true);
            this.actionBar.H(w0, false);
        }
        int i = pqb.Kk;
        int o = en2.o(pqb.w0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.q0 != o) {
            aVar.G(o, false);
        }
        this.W.a.g();
        wn8 wn8Var = this.V;
        if (wn8Var != null) {
            wn8Var.a.setTextColor(pqb.w0(null, z ? pqb.G6 : i, false));
            TextView textView = this.V.b;
            if (z) {
                i = pqb.G6;
            }
            textView.setTextColor(pqb.w0(null, i, false));
            r94 r94Var = this.V.d;
            if (r94Var != null && (vt4Var = r94Var.b) != null) {
                if (z) {
                    vt4Var.z = pqb.Ok;
                    vt4Var.A = pqb.Pk;
                }
                vt4Var.b();
            }
        }
        w0();
    }

    public final void z0(boolean z) {
        r94 r94Var;
        if (z != this.a0) {
            this.a0 = z;
            wn8 wn8Var = this.V;
            if (wn8Var != null && (r94Var = wn8Var.d) != null) {
                r94Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}

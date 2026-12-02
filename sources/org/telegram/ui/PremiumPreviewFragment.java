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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements kr7 {
    public xr0 A0;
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
    public pp8 M;
    public wq8 N;
    public int O;
    public int P;
    public qf4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public jq8 V;
    public e0b W;
    public boolean X;
    public int Y;
    public int Z;
    public ub9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public dq8 e0;
    public lq8 f;
    public fp8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final rp8 n0;
    public final rp8 o0;
    public kt5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public oa4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public fq8 v0;
    public int w;
    public cm0 w0;
    public int x;
    public final as3 x0;
    public int y;
    public final wl0 y0;
    public final wl0 z0;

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
        this.n0 = new rp8(etb.Gk, etb.Hk, etb.Ik, etb.Jk, null);
        this.p0 = kt5.e;
        rp8 rp8Var = new rp8(etb.Ck, etb.Dk, -1, -1, null);
        this.o0 = rp8Var;
        rp8Var.m = true;
        rp8Var.o = 0.0f;
        rp8Var.p = 0.0f;
        rp8Var.q = 1.0f;
        rp8Var.b = 0.0f;
        rp8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!etb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        jl4 jl4Var = new jl4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            as3 as3Var = new as3(true);
            this.x0 = as3Var;
            g25 g25Var = new g25(null);
            g25Var.d = as3Var;
            g25Var.e = -3;
            g25Var.f = jl4Var;
            this.y0 = new wl0(g25Var, g25Var, g25Var);
        } else {
            this.x0 = null;
            this.y0 = new wl0(jl4Var, jl4Var, jl4Var);
        }
        this.z0 = new wl0(jl4Var, jl4Var, jl4Var);
    }

    public static void o0(org.telegram.ui.ActionBar.e eVar, lq8 lq8Var, String str, pi0 pi0Var) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = r11.a;
        int currentAccount = eVar == null ? dgc.t0 : eVar.getCurrentAccount();
        if (fg7.s1(currentAccount).x2()) {
            i5.b(currentAccount);
            return;
        }
        if (lq8Var == null && (tL_help_premiumPromo = nv6.d0(currentAccount).E) != null) {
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
                    lq8Var = new lq8(tL_premiumSubscriptionOption3);
                } else if (i2 == 12) {
                    lq8Var = new lq8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        lq8 lq8Var2 = lq8Var;
        u0();
        if (!r11.b()) {
            pt8 pt8Var = ni0.l;
            if (pt8Var == null || pt8Var.h.isEmpty()) {
                return;
            }
            if (lq8Var2.f == null) {
                lq8Var2.f = ni0.l;
            }
            lq8Var2.a();
            if (lq8Var2.g == null) {
                return;
            }
            ni0.h().p("subs", new zm((Object) eVar, currentAccount, (Object) pi0Var, (Object) lq8Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.H1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (lq8Var2 != null && (tL_premiumSubscriptionOption = lq8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.X0 = true;
                }
                y01.u(launchActivity, lq8Var2.a.bot_url);
                return;
            }
            fg7 s1 = fg7.s1(currentAccount);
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
            case or7.S /* 30 */:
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
        fg7 s1 = fg7.s1(i);
        SparseIntArray sparseIntArray = s1.F0;
        if (z) {
            arrayList.add(new kq8(12, R.drawable.filled_premium_status2, ue6.M0(2131746732, null), ue6.M0(2131746731, null)));
            arrayList.add(new kq8(35, R.drawable.premium_tags, ue6.M0(2131746718, null), ue6.M0(2131746717, null)));
            arrayList.add(new kq8(14, R.drawable.filled_premium_camera, ue6.M0(2131746730, null), ue6.M0(2131746729, null)));
        } else {
            arrayList.add(new kq8(29, R.drawable.filled_location, ue6.M0(2131746769, null), ue6.M0(2131746768, null)));
            arrayList.add(new kq8(30, R.drawable.filled_premium_hours, ue6.M0(2131746767, null), ue6.M0(2131746766, null)));
            arrayList.add(new kq8(31, R.drawable.filled_open_message, ue6.M0(2131746765, null), ue6.M0(2131746764, null)));
            arrayList.add(new kq8(32, R.drawable.premium_status, ue6.M0(2131746773, null), ue6.M0(2131746772, null)));
            arrayList.add(new kq8(33, R.drawable.filled_premium_away, ue6.M0(2131746780, null), ue6.M0(2131746779, null)));
            arrayList.add(new kq8(34, R.drawable.filled_premium_bots, ue6.M0(2131746775, null), ue6.M0(2131746774, null)));
            arrayList.add(new kq8(37, R.drawable.filled_premium_chatlink, ue6.M0(2131746778, null), ue6.M0(2131746777, null)));
            arrayList.add(new kq8(36, R.drawable.filled_premium_intro, ue6.M0(2131746771, null), ue6.M0(2131746770, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((kq8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = r11.a;
                }
            }
        }
        Collections.sort(arrayList, new tc7(s1, (byte) 3));
    }

    public static void r0(int i, ArrayList arrayList) {
        fg7 s1 = fg7.s1(i);
        String M0 = ue6.M0(2131746714, null);
        fr frVar = s1.l4;
        byte b = 4;
        arrayList.add(new kq8(0, R.drawable.msg_premium_limits, M0, ue6.a0(null, null, 2131746713, Integer.valueOf(frVar.v3.f()), Integer.valueOf(frVar.j1.f()), Integer.valueOf(frVar.n1.f()), Integer.valueOf(frVar.o1.f()), 4)));
        arrayList.add(new kq8(14, R.drawable.msg_filled_stories, ue6.M0(2131746690, null), ue6.a0(null, null, 2131746689, new Object[0])));
        arrayList.add(new kq8(1, R.drawable.msg_premium_uploads, ue6.M0(2131746680, null), ue6.M0(2131746679, null)));
        arrayList.add(new kq8(2, R.drawable.msg_premium_speed, ue6.M0(2131746728, null), ue6.M0(2131746727, null)));
        arrayList.add(new kq8(8, R.drawable.msg_premium_voice, ue6.M0(2131746678, null), ue6.M0(2131746677, null)));
        arrayList.add(new kq8(3, R.drawable.msg_premium_ads, ue6.M0(2131746708, null), ue6.M0(2131746707, null)));
        arrayList.add(new kq8(4, R.drawable.msg_premium_reactions, ue6.M0(2131746698, null), ue6.M0(2131746697, null)));
        arrayList.add(new kq8(5, R.drawable.msg_premium_stickers, ue6.M0(2131746692, null), ue6.M0(2131746691, null)));
        arrayList.add(new kq8(11, R.drawable.msg_premium_emoji, ue6.M0(2131746723, null), ue6.M0(2131746722, null)));
        arrayList.add(new kq8(9, R.drawable.menu_premium_tools, ue6.M0(2131746741, null), ue6.M0(2131746740, null)));
        arrayList.add(new kq8(6, R.drawable.msg_premium_badge, ue6.M0(2131746703, null), ue6.M0(2131746702, null)));
        arrayList.add(new kq8(27, R.drawable.filled_messages_paid, ue6.M0(2131746705, null), ue6.M0(2131746704, null)));
        arrayList.add(new kq8(7, R.drawable.msg_premium_avatar, ue6.M0(2131746738, null), ue6.M0(2131746737, null)));
        arrayList.add(new kq8(24, R.drawable.premium_tags, ue6.M0(2131746687, null), ue6.M0(2131746685, null)));
        arrayList.add(new kq8(10, R.drawable.msg_premium_icons, ue6.M0(2131746736, null), ue6.M0(2131746735, null)));
        arrayList.add(new kq8(12, R.drawable.premium_status, ue6.M0(2131746720, null), ue6.M0(2131746719, null)));
        arrayList.add(new kq8(13, R.drawable.msg_premium_translate, ue6.M0(2131746682, null), ue6.M0(2131746681, null)));
        arrayList.add(new kq8(22, R.drawable.premium_wallpaper, ue6.M0(2131746675, null), ue6.M0(2131746674, null)));
        arrayList.add(new kq8(23, R.drawable.premium_colors, ue6.M0(2131746701, null), ue6.M0(2131746700, null)));
        arrayList.add(new kq8(26, R.drawable.menu_premium_seen, ue6.M0(2131746716, null), ue6.M0(2131746715, null)));
        arrayList.add(new kq8(28, R.drawable.filled_premium_business, ue6.M0(2131743892, null), ue6.M0(2131746733, null)));
        arrayList.add(new kq8(38, R.drawable.menu_premium_effects, ue6.M0(2131746725, null), ue6.M0(2131746724, null)));
        arrayList.add(new kq8(39, R.drawable.msg_premium_icons, ue6.M0(2131746684, null), ue6.M0(2131746683, null)));
        arrayList.add(new kq8(41, R.drawable.filled_sharing_off2_24, ue6.M0(2131746694, null), ue6.M0(2131746693, null)));
        arrayList.add(new kq8(42, R.drawable.premium_ai_editor, ue6.M0(2131746743, null), ue6.M0(2131746742, null)));
        arrayList.add(new kq8(43, R.drawable.premium_rich_editor, ue6.M0(2131746696, null), ue6.M0(2131746695, null)));
        SparseIntArray sparseIntArray = s1.E0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((kq8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = r11.a;
                }
            }
        }
        Collections.sort(arrayList, new tc7(s1, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String s0(int i, lq8 lq8Var) {
        String str;
        String e;
        boolean z = r11.a;
        int i2 = 2131744069;
        if (lq8Var != null) {
            if (!r11.b()) {
                lq8Var.a();
                if (lq8Var.g == null) {
                    return ue6.M0(2131748522, null);
                }
            }
            boolean p = dgc.h(i).p();
            int i3 = lq8Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? lq8Var.f() : lq8Var.e();
            if (p) {
                i2 = z3 ? 2131743449 : 2131743450;
            } else {
                if (z3) {
                    if (fg7.s1(i).l4.d3.f) {
                        f = lq8Var.e();
                    } else {
                        f = lq8Var.d();
                    }
                } else if (!z2) {
                    f = lq8Var.e();
                } else {
                    if (!fg7.s1(i).l4.d3.f) {
                        return ue6.a0(null, null, 2131744070, lq8Var.d(), ue6.G(lq8Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = lq8Var.e();
                }
                i2 = 2131744075;
            }
            return ue6.a0(null, null, i2, f);
        }
        if (r11.b()) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = nv6.d0(i).E;
            if (tL_help_premiumPromo == null) {
                return ue6.M0(2131744074, null);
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
                return ue6.M0(2131744074, null);
            }
            if (tL_premiumSubscriptionOption.months != 12) {
                e = ni0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
            } else {
                if (!fg7.s1(i).l4.d3.f) {
                    e = ni0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
                    return ue6.a0(null, null, i2, e);
                }
                e = ni0.h().e(tL_premiumSubscriptionOption.amount / 12, tL_premiumSubscriptionOption.currency);
            }
            i2 = 2131744075;
            return ue6.a0(null, null, i2, e);
        }
        pt8 pt8Var = ni0.l;
        if (pt8Var != null) {
            ArrayList arrayList2 = pt8Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((ot8) arrayList2.get(0)).b.a;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    nt8 nt8Var = (nt8) obj;
                    if (nt8Var.d.equals("P1M")) {
                        str = nt8Var.a;
                    } else if (nt8Var.d.equals("P1Y")) {
                        if (fg7.s1(i).l4.d3.f) {
                            ni0.h();
                            str = ni0.f(nt8Var.c, 6, nt8Var.b / 12, false);
                        } else {
                            ni0.h();
                            str = ni0.f(nt8Var.c, 6, nt8Var.b, false);
                        }
                    }
                }
                i2 = 2131744075;
                return str != null ? ue6.M0(2131748522, null) : ue6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131744075;
        if (str != null) {
        }
    }

    public static void u0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(dgc.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(dgc.t0).sendRequest(tL_help_saveAppLog, new ag2((byte) 0));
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
        ConnectionsManager.getInstance(i).sendRequest(tL_help_saveAppLog, new ag2((byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void w0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(dgc.t0);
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
        connectionsManager.sendRequest(tL_help_saveAppLog, new ag2((byte) 0));
    }

    public final void A0(boolean z) {
        oa4 oa4Var;
        if (z != this.a0) {
            this.a0 = z;
            jq8 jq8Var = this.V;
            if (jq8Var != null && (oa4Var = jq8Var.d) != null) {
                oa4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public final void B0() {
        lq8 lq8Var;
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
        gl.U3(this.K, (getUserConfig().p() && ((lq8Var = this.f) == null || lq8Var.a.months >= ((lq8) this.d.get(this.e)).a.months || this.q0)) ? false : true, 1.0f, true, false);
        int M = this.K.getVisibility() == 0 ? gl.M(64.0f) : 0;
        qf4 qf4Var = this.Q;
        qf4Var.M = (this.Y + M) - gl.M(16.0f);
        qf4Var.o1();
        this.Q.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        oa4 oa4Var;
        jq8 jq8Var = this.V;
        return jq8Var == null || (oa4Var = jq8Var.d) == null || !oa4Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.A0 = new xr0(this, (byte) 6);
        byte b = 1;
        this.hasOwnBackground = true;
        byte b2 = 0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int w0 = etb.w0(null, etb.Fk, false);
        int w02 = etb.w0(null, etb.Ek, false);
        int i = etb.Dk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{w0, w02, etb.w0(null, i, false), etb.w0(null, etb.Ck, false), etb.w0(null, etb.Bk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new pp8(context, null);
        this.N = new wq8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.h0;
        if (z) {
            q0(i2, arrayList, false);
            q0(this.currentAccount, arrayList2, true);
            t59.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                nv6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
                k41.a(this.currentAccount).c(null);
                if (getMessagesController().M0.isEmpty()) {
                    getMessagesController().l3();
                }
                d51 d = d51.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        } else {
            r0(i2, arrayList);
        }
        Rect rect = new Rect();
        Drawable e = m00.e(context, R.drawable.sheet_shadow_round);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(etb.h5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = gl.m;
        this.e0 = new dq8(this, context);
        eoc eocVar = new eoc(this.e0);
        dq8 dq8Var = this.e0;
        wl0 wl0Var = this.y0;
        wl0Var.h = eocVar;
        wl0Var.i = dq8Var;
        eoc eocVar2 = new eoc(this.e0);
        dq8 dq8Var2 = this.e0;
        wl0 wl0Var2 = this.z0;
        wl0Var2.h = eocVar2;
        wl0Var2.i = dq8Var2;
        ub9 ub9Var = new ub9(context, null);
        this.a = ub9Var;
        ub9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new ol0(this, (byte) 7));
        this.a.H0(new cq8(this, b2));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        ub9 ub9Var2 = this.a;
        qf4 qf4Var = new qf4((gl.M(68.0f) + this.Y) - gl.M(16.0f), this.a);
        this.Q = qf4Var;
        ub9Var2.setLayoutManager(qf4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.j(new wt7(this, (byte) 4));
        this.V = new jq8(this, context);
        e0b e0bVar = new e0b(context);
        this.W = e0bVar;
        e0bVar.c();
        if (z) {
            e0b e0bVar2 = this.W;
            if (this.i0) {
                d0b d0bVar = e0bVar2.a;
                d0bVar.q = true;
                d0bVar.J = false;
                d0bVar.H = true;
                d0bVar.I = true;
                d0bVar.k = gl.M(-14.0f);
                d0b d0bVar2 = this.W.a;
                d0bVar2.x = (short) 2000;
                d0bVar2.y = (short) 3000;
                d0bVar2.r = (byte) 16;
                d0bVar2.G = false;
                d0bVar2.N = 28;
                d0bVar2.P = i;
            } else {
                d0b d0bVar3 = e0bVar2.a;
                d0bVar3.I = true;
                d0bVar3.k = gl.M(28.0f);
                d0b d0bVar4 = this.W.a;
                d0bVar4.x = (short) 2000;
                d0bVar4.y = (short) 3000;
                d0bVar4.r = (byte) 16;
                d0bVar4.G = false;
                d0bVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, vxe.c(-2.0f, -1));
        this.e0.addView(this.V, vxe.c(-2.0f, -1));
        this.a.setOnItemClickListener(new aj4(this, (byte) 21));
        this.e0.addView(this.a, vxe.d(-1, -1.0f, or7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        fp8 fp8Var = new fp8(getResourceProvider(), context, false);
        this.f0 = fp8Var;
        fp8Var.L = true;
        fp8Var.setClickable(false);
        fp8Var.w.setClickable(false);
        fp8Var.setStateListAnimator(null);
        y0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.L.addView(this.f0, vxe.c(-1.0f, -1));
        FrameLayout frameLayout = this.L;
        ul0 c = wl0Var.c(frameLayout, null, false);
        c.q(izd.j(this.resourceProvider));
        c.s(gl.M(28.0f));
        c.r(gl.M(5.0f));
        frameLayout.setBackground(c);
        g4f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, vxe.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        cm0 cm0Var = new cm0(wl0Var.c(this.K, null, false));
        cm0Var.b(gl.M(40.0f), false);
        this.w0 = new cm0(wl0Var.c(this.e0, null, false));
        this.K.setBackground(cm0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, vxe.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        wn5 wn5Var = this.parentLayout;
        if (wn5Var == null || !((ActionBarLayout) wn5Var).U0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, vxe.e(-1, -2, 48));
        z0();
        B0();
        this.V.d.m(200L);
        if (this.q0) {
            gl.e3(new cq8(this, b), 400L);
        }
        nv6.d0(this.currentAccount).q1();
        w0(this.j0);
        View view = this.fragmentView;
        s38 s38Var = new s38((Object) this, (byte) 14);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(view, s38Var);
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.m5;
        int i4 = or7.j5;
        if (i == i3 || i == i4) {
            y0(false);
            this.V.a();
        }
        if (i == or7.i5 || i == i4) {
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
    public final ru3 getEdgeToEdgeSupportMode() {
        return ru3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return w4f.a(new e10(this, (byte) 14), etb.Ck, etb.Dk, etb.Ek, etb.Fk, etb.Gk, etb.Hk, etb.Ik, etb.Jk, etb.Kk, etb.Mk, etb.Nk, etb.Lk, etb.Qk);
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
        this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - gl.M(132.0f), this.fragmentView.getMeasuredWidth(), gl.M(48.0f) + this.fragmentView.getMeasuredHeight());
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
        if (getMessagesController().M3()) {
            return false;
        }
        or7.e().b(this, or7.m5);
        or7.e().b(this, or7.i5);
        getNotificationCenter().b(this, or7.j5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                ud4.H(this.currentAccount).Z(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            cyb.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.e().n(this, or7.m5);
        or7.e().n(this, or7.i5);
        getNotificationCenter().n(this, or7.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        oa4 oa4Var;
        super.onPause();
        jq8 jq8Var = this.V;
        if (jq8Var != null && (oa4Var = jq8Var.d) != null) {
            oa4Var.setDialogVisible(true);
        }
        e0b e0bVar = this.W;
        if (e0bVar != null) {
            e0bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        oa4 oa4Var;
        super.onResume();
        jq8 jq8Var = this.V;
        if (jq8Var != null && (oa4Var = jq8Var.d) != null) {
            oa4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new fy(this, (byte) 16));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(etb.h5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            e0b e0bVar = this.W;
            if (e0bVar == null || e0bVar.a == null || this.e0 == null) {
                return;
            }
            z0();
        } catch (Exception e) {
            zd4.g(e, true);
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
        lq8 lq8Var;
        tl tlVar;
        pp8 pp8Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
                if (Y1 != null) {
                    xpb xpbVar = (xpb) view;
                    xpbVar.setChecked(!xpbVar.d());
                    Y1.sponsored_enabled = xpbVar.d();
                    TL_account.toggleSponsoredMessages togglesponsoredmessages = new TL_account.toggleSponsoredMessages();
                    togglesponsoredmessages.enabled = Y1.sponsored_enabled;
                    getConnectionsManager().sendRequest(togglesponsoredmessages, new l45(this, (byte) 19));
                    getMessagesStorage().l2(Y1, false);
                    return;
                }
                return;
            }
            if (view instanceof pp8) {
                pp8 pp8Var2 = (pp8) view;
                boolean z = this.h0;
                if (!z || !getUserConfig().p()) {
                    v0(this.currentAccount, pp8Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            lq8Var = (lq8) arrayList.get(this.e);
                            showDialog(new op8(this, getParentActivity(), this.currentAccount, z, pp8Var2.f.a, false, lq8Var));
                            return;
                        }
                    }
                    lq8Var = null;
                    showDialog(new op8(this, getParentActivity(), this.currentAccount, z, pp8Var2.f.a, false, lq8Var));
                    return;
                }
                byte b = pp8Var2.f.a;
                if (b == 29) {
                    presentFragment(new zf6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new o85());
                    return;
                }
                if (b == 33) {
                    nd0 nd0Var = new nd0(null);
                    nd0Var.f = -4;
                    presentFragment(nd0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new dy7());
                    return;
                }
                if (b == 34) {
                    presentFragment(new oh2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new p59());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", dgc.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new jp6(bundle, null));
                    return;
                }
                if (b != 12) {
                    if (b == 35) {
                        FiltersSetupActivity filtersSetupActivity = new FiltersSetupActivity();
                        filtersSetupActivity.f = true;
                        presentFragment(filtersSetupActivity);
                        return;
                    } else if (b == 36) {
                        presentFragment(new s41());
                        return;
                    } else {
                        if (b == 37) {
                            presentFragment(new z41());
                            return;
                        }
                        return;
                    }
                }
                Long i5 = rgc.i(getUserConfig().f());
                td7 td7Var = new td7(this, pp8Var2, (byte) 8);
                if (this.v0 == null) {
                    y5a[] y5aVarArr = new y5a[1];
                    boolean z2 = ((float) (pp8Var2.getHeight() + pp8Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = gl.M(330.0f);
                    Point point = gl.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(gl.M(324.0f), point.x * 0.95f);
                    tl tlVar2 = pp8Var2.h;
                    if (tlVar2 != null) {
                        Drawable[] drawableArr = tlVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof vl) {
                                ((vl) drawable).n(tlVar2);
                            }
                            drawableArr[1] = null;
                        }
                        tl tlVar3 = pp8Var2.h;
                        if (tlVar3 != null) {
                            tlVar3.f();
                            pp8Var2.c();
                            Rect rect = gl.Q;
                            rect.set(pp8Var2.h.getBounds());
                            int M2 = z2 ? (gl.M(12.0f) + (-rect.centerY())) - min : (-(pp8Var2.getHeight() - rect.centerY())) - gl.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            tlVar = tlVar3;
                            i2 = M2;
                        } else {
                            tlVar = tlVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        pp8Var = pp8Var2;
                    } else {
                        tlVar = null;
                        pp8Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i6 = i2;
                    eq8 eq8Var = new eq8(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, td7Var, y5aVarArr);
                    eq8Var.h1 = true;
                    eq8Var.setSelected(i5);
                    eq8Var.setSaveState(3);
                    eq8Var.y(tlVar, pp8Var);
                    fq8 fq8Var = new fq8(this, eq8Var);
                    this.v0 = fq8Var;
                    y5aVarArr[0] = fq8Var;
                    fq8Var.showAsDropDown(pp8Var2, 0, i6, 53);
                    y5aVarArr[0].a();
                }
            }
        }
    }

    public final void x0() {
        jq8 jq8Var;
        if (this.e0.getMeasuredWidth() == 0 || this.e0.getMeasuredHeight() == 0 || (jq8Var = this.V) == null || jq8Var.d == null) {
            return;
        }
        if (!this.i0) {
            int measuredWidth = this.e0.getMeasuredWidth();
            int measuredHeight = this.e0.getMeasuredHeight();
            rp8 rp8Var = this.n0;
            rp8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), rp8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
            return;
        }
        int f = yn2.f(0.5f, getThemedColor(etb.Dk), getThemedColor(etb.h5));
        oa4 oa4Var = this.s0;
        oa4 oa4Var2 = this.V.d;
        if (oa4Var == oa4Var2 && this.t0 == f) {
            return;
        }
        this.s0 = oa4Var2;
        this.t0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.V.d.setBackgroundBitmap(createBitmap);
    }

    public final void y0(boolean z) {
        if (this.f0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((lq8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (ue6.a0) {
                    z = false;
                }
                if (!r11.b() && (!ni0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((lq8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(ue6.M0(2131748522, null), null, z);
                    this.L.setOnClickListener(new i10((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.f0.b(s0(this.currentAccount, (lq8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new yu7(this, (byte) 25));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void z0() {
        wu4 wu4Var;
        if (this.V == null || this.actionBar == null) {
            return;
        }
        boolean z = this.i0;
        int w0 = etb.w0(null, z ? etb.G6 : etb.Kk, false);
        if (w0 != this.u0) {
            this.u0 = w0;
            this.actionBar.L(w0, true);
            this.actionBar.L(w0, false);
        }
        int i = etb.Kk;
        int o = yn2.o(etb.w0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.q0 != o) {
            aVar.K(o, false);
        }
        this.W.a.g();
        jq8 jq8Var = this.V;
        if (jq8Var != null) {
            jq8Var.a.setTextColor(etb.w0(null, z ? etb.G6 : i, false));
            TextView textView = this.V.b;
            if (z) {
                i = etb.G6;
            }
            textView.setTextColor(etb.w0(null, i, false));
            oa4 oa4Var = this.V.d;
            if (oa4Var != null && (wu4Var = oa4Var.b) != null) {
                if (z) {
                    wu4Var.z = etb.Ok;
                    wu4Var.A = etb.Pk;
                }
                wu4Var.b();
            }
        }
        x0();
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}

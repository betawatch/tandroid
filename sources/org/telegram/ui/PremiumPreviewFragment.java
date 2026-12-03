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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements zr7 {
    public js0 A0;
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
    public dq8 M;
    public kr8 N;
    public int O;
    public int P;
    public lg4 Q;
    public final Paint R;
    public LinearGradient S;
    public final Matrix T;
    public final Paint U;
    public xq8 V;
    public w0b W;
    public boolean X;
    public int Y;
    public int Z;
    public lc9 a;
    public boolean a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public float c0;
    public final ArrayList d;
    public int d0;
    public int e;
    public rq8 e0;
    public zq8 f;
    public tp8 f0;
    public float g0;
    public int h;
    public final boolean h0;
    public final boolean i0;
    public final String j0;
    public boolean k0;
    public final Bitmap l0;
    public final Canvas m0;
    public boolean n;
    public final fq8 n0;
    public final fq8 o0;
    public eu5 p0;
    public boolean q0;
    public int r;
    public float r0;
    public int s;
    public ib4 s0;
    int showAdsRow;
    public int t0;
    public int u0;
    public tq8 v0;
    public int w;
    public om0 w0;
    public int x;
    public final us3 x0;
    public int y;
    public final im0 y0;
    public final im0 z0;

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
        this.n0 = new fq8(wtb.Gk, wtb.Hk, wtb.Ik, wtb.Jk, null);
        this.p0 = eu5.e;
        fq8 fq8Var = new fq8(wtb.Ck, wtb.Dk, -1, -1, null);
        this.o0 = fq8Var;
        fq8Var.m = true;
        fq8Var.o = 0.0f;
        fq8Var.p = 0.0f;
        fq8Var.q = 1.0f;
        fq8Var.b = 0.0f;
        fq8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.B0 = arrayList;
        RectF rectF = new RectF();
        this.C0 = rectF;
        arrayList.add(rectF);
        this.h0 = i;
        if (!wtb.I.o() && i == 1) {
            z = true;
        }
        this.i0 = z;
        this.j0 = str;
        dm4 dm4Var = new dm4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            us3 us3Var = new us3(true);
            this.x0 = us3Var;
            a35 a35Var = new a35(null);
            a35Var.d = us3Var;
            a35Var.e = -3;
            a35Var.f = dm4Var;
            this.y0 = new im0(a35Var, a35Var, a35Var);
        } else {
            this.x0 = null;
            this.y0 = new im0(dm4Var, dm4Var, dm4Var);
        }
        this.z0 = new im0(dm4Var, dm4Var, dm4Var);
    }

    public static void o0(org.telegram.ui.ActionBar.e eVar, zq8 zq8Var, String str, cj0 cj0Var) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = d21.a;
        int currentAccount = eVar == null ? xgc.t0 : eVar.getCurrentAccount();
        if (yg7.s1(currentAccount).w2()) {
            i5.b(currentAccount);
            return;
        }
        if (zq8Var == null && (tL_help_premiumPromo = gw6.d0(currentAccount).E) != null) {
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
                    zq8Var = new zq8(tL_premiumSubscriptionOption3);
                } else if (i2 == 12) {
                    zq8Var = new zq8(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        zq8 zq8Var2 = zq8Var;
        u0();
        if (!d21.b()) {
            fu8 fu8Var = aj0.l;
            if (fu8Var == null || fu8Var.h.isEmpty()) {
                return;
            }
            if (zq8Var2.f == null) {
                zq8Var2.f = aj0.l;
            }
            zq8Var2.a();
            if (zq8Var2.g == null) {
                return;
            }
            aj0.h().p("subs", new mn((Object) eVar, currentAccount, (Object) cj0Var, (Object) zq8Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.H1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (zq8Var2 != null && (tL_premiumSubscriptionOption = zq8Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.X0 = true;
                }
                k11.u(launchActivity, zq8Var2.a.bot_url);
                return;
            }
            yg7 s1 = yg7.s1(currentAccount);
            if (TextUtils.isEmpty(s1.l4.O0.f)) {
                if (TextUtils.isEmpty(s1.l4.Q0.f)) {
                    return;
                }
                launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + s1.l4.Q0.f)), null);
                return;
            }
            launchActivity.X0 = true;
            launchActivity.f0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + s1.l4.O0.f + "?start=" + str)), null);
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
            case ds7.S /* 30 */:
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
        yg7 s1 = yg7.s1(i);
        SparseIntArray sparseIntArray = s1.F0;
        if (z) {
            arrayList.add(new yq8(12, R.drawable.filled_premium_status2, of6.M0(2131746732, null), of6.M0(2131746731, null)));
            arrayList.add(new yq8(35, R.drawable.premium_tags, of6.M0(2131746718, null), of6.M0(2131746717, null)));
            arrayList.add(new yq8(14, R.drawable.filled_premium_camera, of6.M0(2131746730, null), of6.M0(2131746729, null)));
        } else {
            arrayList.add(new yq8(29, R.drawable.filled_location, of6.M0(2131746769, null), of6.M0(2131746768, null)));
            arrayList.add(new yq8(30, R.drawable.filled_premium_hours, of6.M0(2131746767, null), of6.M0(2131746766, null)));
            arrayList.add(new yq8(31, R.drawable.filled_open_message, of6.M0(2131746765, null), of6.M0(2131746764, null)));
            arrayList.add(new yq8(32, R.drawable.premium_status, of6.M0(2131746773, null), of6.M0(2131746772, null)));
            arrayList.add(new yq8(33, R.drawable.filled_premium_away, of6.M0(2131746780, null), of6.M0(2131746779, null)));
            arrayList.add(new yq8(34, R.drawable.filled_premium_bots, of6.M0(2131746775, null), of6.M0(2131746774, null)));
            arrayList.add(new yq8(37, R.drawable.filled_premium_chatlink, of6.M0(2131746778, null), of6.M0(2131746777, null)));
            arrayList.add(new yq8(36, R.drawable.filled_premium_intro, of6.M0(2131746771, null), of6.M0(2131746770, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((yq8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = d21.a;
                }
            }
        }
        Collections.sort(arrayList, new ld7(s1, (byte) 3));
    }

    public static void r0(int i, ArrayList arrayList) {
        yg7 s1 = yg7.s1(i);
        String M0 = of6.M0(2131746714, null);
        sr srVar = s1.l4;
        byte b = 4;
        arrayList.add(new yq8(0, R.drawable.msg_premium_limits, M0, of6.a0(null, null, 2131746713, Integer.valueOf(srVar.w3.f()), Integer.valueOf(srVar.k1.f()), Integer.valueOf(srVar.o1.f()), Integer.valueOf(srVar.p1.f()), 4)));
        arrayList.add(new yq8(14, R.drawable.msg_filled_stories, of6.M0(2131746690, null), of6.a0(null, null, 2131746689, new Object[0])));
        arrayList.add(new yq8(1, R.drawable.msg_premium_uploads, of6.M0(2131746680, null), of6.M0(2131746679, null)));
        arrayList.add(new yq8(2, R.drawable.msg_premium_speed, of6.M0(2131746728, null), of6.M0(2131746727, null)));
        arrayList.add(new yq8(8, R.drawable.msg_premium_voice, of6.M0(2131746678, null), of6.M0(2131746677, null)));
        arrayList.add(new yq8(3, R.drawable.msg_premium_ads, of6.M0(2131746708, null), of6.M0(2131746707, null)));
        arrayList.add(new yq8(4, R.drawable.msg_premium_reactions, of6.M0(2131746698, null), of6.M0(2131746697, null)));
        arrayList.add(new yq8(5, R.drawable.msg_premium_stickers, of6.M0(2131746692, null), of6.M0(2131746691, null)));
        arrayList.add(new yq8(11, R.drawable.msg_premium_emoji, of6.M0(2131746723, null), of6.M0(2131746722, null)));
        arrayList.add(new yq8(9, R.drawable.menu_premium_tools, of6.M0(2131746741, null), of6.M0(2131746740, null)));
        arrayList.add(new yq8(6, R.drawable.msg_premium_badge, of6.M0(2131746703, null), of6.M0(2131746702, null)));
        arrayList.add(new yq8(27, R.drawable.filled_messages_paid, of6.M0(2131746705, null), of6.M0(2131746704, null)));
        arrayList.add(new yq8(7, R.drawable.msg_premium_avatar, of6.M0(2131746738, null), of6.M0(2131746737, null)));
        arrayList.add(new yq8(24, R.drawable.premium_tags, of6.M0(2131746687, null), of6.M0(2131746685, null)));
        arrayList.add(new yq8(10, R.drawable.msg_premium_icons, of6.M0(2131746736, null), of6.M0(2131746735, null)));
        arrayList.add(new yq8(12, R.drawable.premium_status, of6.M0(2131746720, null), of6.M0(2131746719, null)));
        arrayList.add(new yq8(13, R.drawable.msg_premium_translate, of6.M0(2131746682, null), of6.M0(2131746681, null)));
        arrayList.add(new yq8(22, R.drawable.premium_wallpaper, of6.M0(2131746675, null), of6.M0(2131746674, null)));
        arrayList.add(new yq8(23, R.drawable.premium_colors, of6.M0(2131746701, null), of6.M0(2131746700, null)));
        arrayList.add(new yq8(26, R.drawable.menu_premium_seen, of6.M0(2131746716, null), of6.M0(2131746715, null)));
        arrayList.add(new yq8(28, R.drawable.filled_premium_business, of6.M0(2131743891, null), of6.M0(2131746733, null)));
        arrayList.add(new yq8(38, R.drawable.menu_premium_effects, of6.M0(2131746725, null), of6.M0(2131746724, null)));
        arrayList.add(new yq8(39, R.drawable.msg_premium_icons, of6.M0(2131746684, null), of6.M0(2131746683, null)));
        arrayList.add(new yq8(41, R.drawable.filled_sharing_off2_24, of6.M0(2131746694, null), of6.M0(2131746693, null)));
        arrayList.add(new yq8(42, R.drawable.premium_ai_editor, of6.M0(2131746743, null), of6.M0(2131746742, null)));
        arrayList.add(new yq8(43, R.drawable.premium_rich_editor, of6.M0(2131746696, null), of6.M0(2131746695, null)));
        SparseIntArray sparseIntArray = s1.E0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((yq8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = d21.a;
                }
            }
        }
        Collections.sort(arrayList, new ld7(s1, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String s0(int i, zq8 zq8Var) {
        String str;
        String e;
        boolean z = d21.a;
        int i2 = 2131744068;
        if (zq8Var != null) {
            if (!d21.b()) {
                zq8Var.a();
                if (zq8Var.g == null) {
                    return of6.M0(2131748522, null);
                }
            }
            boolean p = xgc.h(i).p();
            int i3 = zq8Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? zq8Var.f() : zq8Var.e();
            if (p) {
                i2 = z3 ? 2131743448 : 2131743449;
            } else {
                if (z3) {
                    if (yg7.s1(i).l4.e3.f) {
                        f = zq8Var.e();
                    } else {
                        f = zq8Var.d();
                    }
                } else if (!z2) {
                    f = zq8Var.e();
                } else {
                    if (!yg7.s1(i).l4.e3.f) {
                        return of6.a0(null, null, 2131744069, zq8Var.d(), of6.G(zq8Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = zq8Var.e();
                }
                i2 = 2131744074;
            }
            return of6.a0(null, null, i2, f);
        }
        if (d21.b()) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = gw6.d0(i).E;
            if (tL_help_premiumPromo == null) {
                return of6.M0(2131744073, null);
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
                return of6.M0(2131744073, null);
            }
            if (tL_premiumSubscriptionOption.months != 12) {
                e = aj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
            } else {
                if (!yg7.s1(i).l4.e3.f) {
                    e = aj0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
                    return of6.a0(null, null, i2, e);
                }
                e = aj0.h().e(tL_premiumSubscriptionOption.amount / 12, tL_premiumSubscriptionOption.currency);
            }
            i2 = 2131744074;
            return of6.a0(null, null, i2, e);
        }
        fu8 fu8Var = aj0.l;
        if (fu8Var != null) {
            ArrayList arrayList2 = fu8Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((eu8) arrayList2.get(0)).b.a;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    cu8 cu8Var = (cu8) obj;
                    if (cu8Var.d.equals("P1M")) {
                        str = cu8Var.a;
                    } else if (cu8Var.d.equals("P1Y")) {
                        if (yg7.s1(i).l4.e3.f) {
                            aj0.h();
                            str = aj0.f(cu8Var.c, 6, cu8Var.b / 12, false);
                        } else {
                            aj0.h();
                            str = aj0.f(cu8Var.c, 6, cu8Var.b, false);
                        }
                    }
                }
                i2 = 2131744074;
                return str != null ? of6.M0(2131748522, null) : of6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131744074;
        if (str != null) {
        }
    }

    public static void u0() {
        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(xgc.t0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tL_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(xgc.t0).sendRequest(tL_help_saveAppLog, new ng2((byte) 0));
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
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(xgc.t0);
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
            xq8 xq8Var = this.V;
            if (xq8Var != null && (ib4Var = xq8Var.d) != null) {
                ib4Var.setDialogVisible(z);
            }
            this.W.setPaused(z);
            this.e0.invalidate();
        }
    }

    public final void B0() {
        zq8 zq8Var;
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
        ol.U3(this.K, (getUserConfig().p() && ((zq8Var = this.f) == null || zq8Var.a.months >= ((zq8) this.d.get(this.e)).a.months || this.q0)) ? false : true, 1.0f, true, false);
        int M = this.K.getVisibility() == 0 ? ol.M(64.0f) : 0;
        lg4 lg4Var = this.Q;
        lg4Var.M = (this.Y + M) - ol.M(16.0f);
        lg4Var.o1();
        this.Q.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        ib4 ib4Var;
        xq8 xq8Var = this.V;
        return xq8Var == null || (ib4Var = xq8Var.d) == null || !ib4Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.A0 = new js0(this, (byte) 6);
        byte b = 1;
        this.hasOwnBackground = true;
        byte b2 = 0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.R;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int w0 = wtb.w0(null, wtb.Fk, false);
        int w02 = wtb.w0(null, wtb.Ek, false);
        int i = wtb.Dk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{w0, w02, wtb.w0(null, i, false), wtb.w0(null, wtb.Ck, false), wtb.w0(null, wtb.Bk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.S = linearGradient2;
        linearGradient2.setLocalMatrix(this.T);
        this.U.setShader(this.S);
        this.M = new dq8(context, null);
        this.N = new kr8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.h0;
        if (z) {
            q0(i2, arrayList, false);
            q0(this.currentAccount, arrayList2, true);
            k69.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                gw6.d0(this.currentAccount).n0(tL_inputStickerSetShortName, false);
                w41.a(this.currentAccount).c(null);
                if (getMessagesController().M0.isEmpty()) {
                    getMessagesController().k3();
                }
                p51 d = p51.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        } else {
            r0(i2, arrayList);
        }
        Rect rect = new Rect();
        Drawable e = z00.e(context, R.drawable.sheet_shadow_round);
        this.J = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(wtb.h5), PorterDuff.Mode.MULTIPLY));
        this.J.getPadding(rect);
        this.Y = ol.m;
        this.e0 = new rq8(this, context);
        yoc yocVar = new yoc(this.e0);
        rq8 rq8Var = this.e0;
        im0 im0Var = this.y0;
        im0Var.h = yocVar;
        im0Var.i = rq8Var;
        yoc yocVar2 = new yoc(this.e0);
        rq8 rq8Var2 = this.e0;
        im0 im0Var2 = this.z0;
        im0Var2.h = yocVar2;
        im0Var2.i = rq8Var2;
        lc9 lc9Var = new lc9(context, null);
        this.a = lc9Var;
        lc9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new am0(this, (byte) 7));
        this.a.H0(new qq8(this, b2));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        lc9 lc9Var2 = this.a;
        lg4 lg4Var = new lg4((ol.M(68.0f) + this.Y) - ol.M(16.0f), this.a);
        this.Q = lg4Var;
        lc9Var2.setLayoutManager(lg4Var);
        this.Q.R = true;
        this.a.setAdapter(new b0(this));
        this.a.j(new lu7(this, (byte) 4));
        this.V = new xq8(this, context);
        w0b w0bVar = new w0b(context);
        this.W = w0bVar;
        w0bVar.c();
        if (z) {
            w0b w0bVar2 = this.W;
            if (this.i0) {
                v0b v0bVar = w0bVar2.a;
                v0bVar.q = true;
                v0bVar.J = false;
                v0bVar.H = true;
                v0bVar.I = true;
                v0bVar.k = ol.M(-14.0f);
                v0b v0bVar2 = this.W.a;
                v0bVar2.x = (short) 2000;
                v0bVar2.y = (short) 3000;
                v0bVar2.r = (byte) 16;
                v0bVar2.G = false;
                v0bVar2.N = 28;
                v0bVar2.P = i;
            } else {
                v0b v0bVar3 = w0bVar2.a;
                v0bVar3.I = true;
                v0bVar3.k = ol.M(28.0f);
                v0b v0bVar4 = this.W.a;
                v0bVar4.x = (short) 2000;
                v0bVar4.y = (short) 3000;
                v0bVar4.r = (byte) 16;
                v0bVar4.G = false;
                v0bVar4.N = 28;
            }
        }
        this.V.d.setStarParticlesView(this.W);
        this.e0.addView(this.W, sye.c(-2.0f, -1));
        this.e0.addView(this.V, sye.c(-2.0f, -1));
        this.a.setOnItemClickListener(new uj4(this, (byte) 21));
        this.e0.addView(this.a, sye.d(-1, -1.0f, ds7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.L = new FrameLayout(context);
        tp8 tp8Var = new tp8(getResourceProvider(), context, false);
        this.f0 = tp8Var;
        tp8Var.L = true;
        tp8Var.setClickable(false);
        tp8Var.w.setClickable(false);
        tp8Var.setStateListAnimator(null);
        y0(false);
        this.K = new FrameLayout(context);
        this.L.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        this.L.addView(this.f0, sye.c(-1.0f, -1));
        FrameLayout frameLayout = this.L;
        gm0 c = im0Var.c(frameLayout, null, false);
        c.q(h0e.j(this.resourceProvider));
        c.s(ol.M(28.0f));
        c.r(ol.M(5.0f));
        frameLayout.setBackground(c);
        d5f.b(this.L, 0.02f, 1.5f);
        this.K.addView(this.L, sye.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        om0 om0Var = new om0(im0Var.c(this.K, null, false));
        om0Var.b(ol.M(40.0f), false);
        this.w0 = new om0(im0Var.c(this.e0, null, false));
        this.K.setBackground(om0Var);
        if (getUserConfig().o()) {
            this.e0.addView(this.K, sye.e(-1, -2, 80));
        }
        this.fragmentView = this.e0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        qo5 qo5Var = this.parentLayout;
        if (qo5Var == null || !((ActionBarLayout) qo5Var).U0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new xv5(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.e0.addView(this.actionBar, sye.e(-1, -2, 48));
        z0();
        B0();
        this.V.d.m(200L);
        if (this.q0) {
            ol.e3(new qq8(this, b), 400L);
        }
        gw6.d0(this.currentAccount).q1();
        w0(this.j0);
        View view = this.fragmentView;
        h48 h48Var = new h48((Object) this, (byte) 14);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(view, h48Var);
        return this.fragmentView;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.m5;
        int i4 = ds7.j5;
        if (i == i3 || i == i4) {
            y0(false);
            this.V.a();
        }
        if (i == ds7.i5 || i == i4) {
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
    public final lv3 getEdgeToEdgeSupportMode() {
        return lv3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return u5f.a(new r10(this, (byte) 14), wtb.Ck, wtb.Dk, wtb.Ek, wtb.Fk, wtb.Gk, wtb.Hk, wtb.Ik, wtb.Jk, wtb.Kk, wtb.Mk, wtb.Nk, wtb.Lk, wtb.Qk);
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
        us3 us3Var;
        if (Build.VERSION.SDK_INT < 31 || (us3Var = this.x0) == null) {
            return;
        }
        this.C0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.p0.d) - ol.M(132.0f), this.fragmentView.getMeasuredWidth(), ol.M(48.0f) + this.fragmentView.getMeasuredHeight());
        us3Var.g(1, this.B0);
        us3Var.e(this.A0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        A0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (getMessagesController().L3()) {
            return false;
        }
        ds7.e().b(this, ds7.m5);
        ds7.e().b(this, ds7.i5);
        getNotificationCenter().b(this, ds7.j5);
        if (getMediaDataController().E != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().E.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                pe4.H(this.currentAccount).Z(document, getMediaDataController().E, 3, 0);
            }
        }
        if (this.h0) {
            uyb.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ds7.e().n(this, ds7.m5);
        ds7.e().n(this, ds7.i5);
        getNotificationCenter().n(this, ds7.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        ib4 ib4Var;
        super.onPause();
        xq8 xq8Var = this.V;
        if (xq8Var != null && (ib4Var = xq8Var.d) != null) {
            ib4Var.setDialogVisible(true);
        }
        w0b w0bVar = this.W;
        if (w0bVar != null) {
            w0bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        ib4 ib4Var;
        super.onResume();
        xq8 xq8Var = this.V;
        if (xq8Var != null && (ib4Var = xq8Var.d) != null) {
            ib4Var.setPaused(false);
            this.V.d.setDialogVisible(false);
        }
        this.W.setPaused(false);
        setBulletinDelegate(new sy(this, (byte) 16));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(wtb.h5);
        Drawable drawable = this.J;
        if (drawable != null && (drawable != this.D0 || themedColor != this.E0)) {
            this.D0 = drawable;
            this.E0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            w0b w0bVar = this.W;
            if (w0bVar == null || w0bVar.a == null || this.e0 == null) {
                return;
            }
            z0();
        } catch (Exception e) {
            ue4.g(e, true);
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
        zq8 zq8Var;
        bm bmVar;
        dq8 dq8Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
                if (Y1 != null) {
                    pqb pqbVar = (pqb) view;
                    pqbVar.setChecked(!pqbVar.d());
                    Y1.sponsored_enabled = pqbVar.d();
                    TL_account.toggleSponsoredMessages togglesponsoredmessages = new TL_account.toggleSponsoredMessages();
                    togglesponsoredmessages.enabled = Y1.sponsored_enabled;
                    getConnectionsManager().sendRequest(togglesponsoredmessages, new f55(this, (byte) 19));
                    getMessagesStorage().l2(Y1, false);
                    return;
                }
                return;
            }
            if (view instanceof dq8) {
                dq8 dq8Var2 = (dq8) view;
                boolean z = this.h0;
                if (!z || !getUserConfig().p()) {
                    v0(this.currentAccount, dq8Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            zq8Var = (zq8) arrayList.get(this.e);
                            showDialog(new cq8(this, getParentActivity(), this.currentAccount, z, dq8Var2.f.a, false, zq8Var));
                            return;
                        }
                    }
                    zq8Var = null;
                    showDialog(new cq8(this, getParentActivity(), this.currentAccount, z, dq8Var2.f.a, false, zq8Var));
                    return;
                }
                byte b = dq8Var2.f.a;
                if (b == 29) {
                    presentFragment(new tg6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new i95());
                    return;
                }
                if (b == 33) {
                    ae0 ae0Var = new ae0(null);
                    ae0Var.f = -4;
                    presentFragment(ae0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new sy7());
                    return;
                }
                if (b == 34) {
                    presentFragment(new bi2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new g69());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", xgc.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new cq6(bundle, null));
                    return;
                }
                if (b != 12) {
                    if (b == 35) {
                        FiltersSetupActivity filtersSetupActivity = new FiltersSetupActivity();
                        filtersSetupActivity.f = true;
                        presentFragment(filtersSetupActivity);
                        return;
                    } else if (b == 36) {
                        presentFragment(new e51());
                        return;
                    } else {
                        if (b == 37) {
                            presentFragment(new l51());
                            return;
                        }
                        return;
                    }
                }
                Long i5 = lhc.i(getUserConfig().f());
                le7 le7Var = new le7(this, dq8Var2, (byte) 8);
                if (this.v0 == null) {
                    n6a[] n6aVarArr = new n6a[1];
                    boolean z2 = ((float) (dq8Var2.getHeight() + dq8Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = ol.M(330.0f);
                    Point point = ol.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(ol.M(324.0f), point.x * 0.95f);
                    bm bmVar2 = dq8Var2.h;
                    if (bmVar2 != null) {
                        Drawable[] drawableArr = bmVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof dm) {
                                ((dm) drawable).n(bmVar2);
                            }
                            drawableArr[1] = null;
                        }
                        bm bmVar3 = dq8Var2.h;
                        if (bmVar3 != null) {
                            bmVar3.f();
                            dq8Var2.c();
                            Rect rect = ol.Q;
                            rect.set(dq8Var2.h.getBounds());
                            int M2 = z2 ? (ol.M(12.0f) + (-rect.centerY())) - min : (-(dq8Var2.getHeight() - rect.centerY())) - ol.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            bmVar = bmVar3;
                            i2 = M2;
                        } else {
                            bmVar = bmVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        dq8Var = dq8Var2;
                    } else {
                        bmVar = null;
                        dq8Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i6 = i2;
                    sq8 sq8Var = new sq8(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, le7Var, n6aVarArr);
                    sq8Var.h1 = true;
                    sq8Var.setSelected(i5);
                    sq8Var.setSaveState(3);
                    sq8Var.y(bmVar, dq8Var);
                    tq8 tq8Var = new tq8(this, sq8Var);
                    this.v0 = tq8Var;
                    n6aVarArr[0] = tq8Var;
                    tq8Var.showAsDropDown(dq8Var2, 0, i6, 53);
                    n6aVarArr[0].a();
                }
            }
        }
    }

    public final void x0() {
        xq8 xq8Var;
        if (this.e0.getMeasuredWidth() == 0 || this.e0.getMeasuredHeight() == 0 || (xq8Var = this.V) == null || xq8Var.d == null) {
            return;
        }
        if (!this.i0) {
            int measuredWidth = this.e0.getMeasuredWidth();
            int measuredHeight = this.e0.getMeasuredHeight();
            fq8 fq8Var = this.n0;
            fq8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.m0;
            canvas.save();
            canvas.scale(100.0f / this.e0.getMeasuredWidth(), 100.0f / this.e0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.e0.getMeasuredWidth(), this.e0.getMeasuredHeight(), fq8Var.f);
            canvas.restore();
            this.V.d.setBackgroundBitmap(this.l0);
            return;
        }
        int f = lo2.f(0.5f, getThemedColor(wtb.Dk), getThemedColor(wtb.h5));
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
            if (!p || this.f == null || this.e >= arrayList.size() || ((zq8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (of6.a0) {
                    z = false;
                }
                if (!d21.b() && (!aj0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((zq8) arrayList.get(this.e)).f == null)) {
                    this.f0.b(of6.M0(2131748522, null), null, z);
                    this.L.setOnClickListener(new v10((byte) 1));
                    this.f0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.f0.b(s0(this.currentAccount, (zq8) arrayList.get(this.e)), null, z);
                    this.L.setOnClickListener(new nv7(this, (byte) 25));
                    this.f0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void z0() {
        pv4 pv4Var;
        if (this.V == null || this.actionBar == null) {
            return;
        }
        boolean z = this.i0;
        int w0 = wtb.w0(null, z ? wtb.G6 : wtb.Kk, false);
        if (w0 != this.u0) {
            this.u0 = w0;
            this.actionBar.L(w0, true);
            this.actionBar.L(w0, false);
        }
        int i = wtb.Kk;
        int o = lo2.o(wtb.w0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.q0 != o) {
            aVar.K(o, false);
        }
        this.W.a.g();
        xq8 xq8Var = this.V;
        if (xq8Var != null) {
            xq8Var.a.setTextColor(wtb.w0(null, z ? wtb.G6 : i, false));
            TextView textView = this.V.b;
            if (z) {
                i = wtb.G6;
            }
            textView.setTextColor(wtb.w0(null, i, false));
            ib4 ib4Var = this.V.d;
            if (ib4Var != null && (pv4Var = ib4Var.b) != null) {
                if (z) {
                    pv4Var.z = wtb.Ok;
                    pv4Var.A = wtb.Pk;
                }
                pv4Var.b();
            }
        }
        x0();
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}

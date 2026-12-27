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
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements m28 {
    public final jx3 A0;
    public final go0 B0;
    public final go0 C0;
    public sd0 D0;
    public final ArrayList E0;
    public final RectF F0;
    public Drawable G0;
    public int H;
    public int H0;
    public int I;
    public int J;
    public int K;
    public int L;
    public Drawable M;
    public FrameLayout N;
    public FrameLayout O;
    public x09 P;
    public e29 Q;
    public int R;
    public int S;
    public em4 T;
    public final Paint U;
    public LinearGradient V;
    public final Matrix W;
    public final Paint X;
    public r19 Y;
    public odb Z;
    public pn9 a;
    public boolean a0;
    public final ArrayList b;
    public int b0;
    public final ArrayList c;
    public int c0;
    public final ArrayList d;
    public boolean d0;
    public int e;
    public boolean e0;
    public t19 f;
    public float f0;
    public int g0;
    public int h;
    public l19 h0;
    public n09 i0;
    public float j0;
    public final boolean k0;
    public final boolean l0;
    public final String m0;
    public boolean n;
    public boolean n0;
    public final Bitmap o0;
    public final Canvas p0;
    public final z09 q0;
    public int r;
    public final z09 r0;
    public int s;
    public r26 s0;
    int showAdsRow;
    public boolean t0;
    public float u0;
    public pg4 v0;
    public int w;
    public int w0;
    public int x;
    public int x0;
    public int y;
    public n19 y0;
    public no0 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public PremiumPreviewFragment(int i, String str) {
        super(null);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        boolean z = false;
        this.e = 0;
        this.U = new Paint(1);
        this.W = new Matrix();
        this.X = new Paint(1);
        Bitmap createBitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);
        this.o0 = createBitmap;
        this.p0 = new Canvas(createBitmap);
        this.q0 = new z09(fqd.yk, fqd.zk, fqd.Ak, fqd.Bk, null);
        this.s0 = r26.e;
        z09 z09Var = new z09(fqd.uk, fqd.vk, -1, -1, null);
        this.r0 = z09Var;
        z09Var.m = true;
        z09Var.o = 0.0f;
        z09Var.p = 0.0f;
        z09Var.q = 1.0f;
        z09Var.b = 0.0f;
        z09Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.E0 = arrayList;
        RectF rectF = new RectF();
        this.F0 = rectF;
        arrayList.add(rectF);
        this.k0 = i;
        if (!fqd.I.o() && i == 1) {
            z = true;
        }
        this.l0 = z;
        this.m0 = str;
        si4 si4Var = new si4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            jx3 jx3Var = new jx3(true);
            this.A0 = jx3Var;
            eb5 eb5Var = new eb5(null);
            eb5Var.d = jx3Var;
            eb5Var.e = -3;
            eb5Var.f = si4Var;
            this.B0 = new go0(eb5Var, eb5Var, eb5Var);
        } else {
            this.A0 = null;
            this.B0 = new go0(si4Var, si4Var, si4Var);
        }
        this.C0 = new go0(si4Var, si4Var, si4Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A0(int i, t19 t19Var) {
        String str;
        String e;
        boolean z = z31.a;
        int i2 = 2131743878;
        if (t19Var != null) {
            if (!z31.b()) {
                t19Var.a();
                if (t19Var.g == null) {
                    return oo6.M0(2131748418, null);
                }
            }
            boolean p = aee.h(i).p();
            int i3 = t19Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? t19Var.f() : t19Var.e();
            if (p) {
                i2 = z3 ? 2131743256 : 2131743257;
            } else {
                if (z3) {
                    if (wp7.w1(i).r4.k3.f) {
                        f = t19Var.e();
                    } else {
                        f = t19Var.d();
                    }
                } else if (!z2) {
                    f = t19Var.e();
                } else {
                    if (!wp7.w1(i).r4.k3.f) {
                        return oo6.a0(null, null, 2131743879, t19Var.d(), oo6.G(t19Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = t19Var.e();
                }
                i2 = 2131743884;
            }
            return oo6.a0(null, null, i2, f);
        }
        if (z31.b()) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = c57.e0(i).H;
            if (tL_help_premiumPromo == null) {
                return oo6.M0(2131743883, null);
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
                return oo6.M0(2131743883, null);
            }
            if (tL_premiumSubscriptionOption.months != 12) {
                e = vk0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
            } else {
                if (!wp7.w1(i).r4.k3.f) {
                    e = vk0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
                    return oo6.a0(null, null, i2, e);
                }
                e = vk0.h().e(tL_premiumSubscriptionOption.amount / 12, tL_premiumSubscriptionOption.currency);
            }
            i2 = 2131743884;
            return oo6.a0(null, null, i2, e);
        }
        x49 x49Var = vk0.l;
        if (x49Var != null) {
            ArrayList arrayList2 = x49Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((w49) arrayList2.get(0)).b.a;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    v49 v49Var = (v49) obj;
                    if (v49Var.d.equals("P1M")) {
                        str = v49Var.a;
                    } else if (v49Var.d.equals("P1Y")) {
                        if (wp7.w1(i).r4.k3.f) {
                            vk0.h();
                            str = vk0.f(v49Var.c, 6, v49Var.b / 12, false);
                        } else {
                            vk0.h();
                            str = vk0.f(v49Var.c, 6, v49Var.b, false);
                        }
                    }
                }
                i2 = 2131743884;
                return str != null ? oo6.M0(2131748418, null) : oo6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131743884;
        if (str != null) {
        }
    }

    public static void C0() {
        v1d v1dVar = new v1d();
        k2c k2cVar = new k2c();
        k2cVar.time = ConnectionsManager.getInstance(aee.w0).getCurrentTime();
        k2cVar.type = "premium.promo_screen_accept";
        k2cVar.data = new TLRPC.TL_jsonNull();
        v1dVar.events.add(k2cVar);
        ConnectionsManager.getInstance(aee.w0).sendRequest(v1dVar, new bj2((byte) 0));
    }

    public static void D0(int i, int i2) {
        v1d v1dVar = new v1d();
        k2c k2cVar = new k2c();
        k2cVar.time = ConnectionsManager.getInstance(i).getCurrentTime();
        k2cVar.type = "premium.promo_screen_tap";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        k2cVar.data = tL_jsonObject;
        TLRPC.TL_jsonObjectValue tL_jsonObjectValue = new TLRPC.TL_jsonObjectValue();
        String x0 = x0(i2);
        if (x0 != null) {
            TLRPC.TL_jsonString tL_jsonString = new TLRPC.TL_jsonString();
            tL_jsonString.value = x0;
            tL_jsonObjectValue.value = tL_jsonString;
        } else {
            tL_jsonObjectValue.value = new TLRPC.TL_jsonNull();
        }
        tL_jsonObjectValue.key = "item";
        tL_jsonObject.value.add(tL_jsonObjectValue);
        v1dVar.events.add(k2cVar);
        ConnectionsManager.getInstance(i).sendRequest(v1dVar, new bj2((byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void E0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aee.w0);
        v1d v1dVar = new v1d();
        k2c k2cVar = new k2c();
        k2cVar.time = connectionsManager.getCurrentTime();
        k2cVar.type = "premium.promo_screen_show";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        k2cVar.data = tL_jsonObject;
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
        v1dVar.events.add(k2cVar);
        connectionsManager.sendRequest(v1dVar, new bj2((byte) 0));
    }

    public static void w0(org.telegram.ui.ActionBar.e eVar, t19 t19Var, String str, wpf wpfVar) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = z31.a;
        int currentAccount = eVar == null ? aee.w0 : eVar.getCurrentAccount();
        if (wp7.w1(currentAccount).B2()) {
            i5.b(currentAccount);
            return;
        }
        if (t19Var == null && (tL_help_premiumPromo = c57.e0(currentAccount).H) != null) {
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
                    t19Var = new t19(tL_premiumSubscriptionOption3);
                } else if (i2 == 12) {
                    t19Var = new t19(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        t19 t19Var2 = t19Var;
        C0();
        if (!z31.b()) {
            x49 x49Var = vk0.l;
            if (x49Var == null || x49Var.h.isEmpty()) {
                return;
            }
            if (t19Var2.f == null) {
                t19Var2.f = vk0.l;
            }
            t19Var2.a();
            if (t19Var2.g == null) {
                return;
            }
            vk0.h().p("subs", new ap((Object) eVar, currentAccount, (Object) wpfVar, (Object) t19Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.N1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (t19Var2 != null && (tL_premiumSubscriptionOption = t19Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.a1 = true;
                }
                f31.u(launchActivity, t19Var2.a.bot_url);
                return;
            }
            wp7 w1 = wp7.w1(currentAccount);
            if (TextUtils.isEmpty(w1.r4.U0.f)) {
                if (TextUtils.isEmpty(w1.r4.W0.f)) {
                    return;
                }
                launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + w1.r4.W0.f)), null);
                return;
            }
            launchActivity.a1 = true;
            launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + w1.r4.U0.f + "?start=" + str)), null);
        }
    }

    public static String x0(int i) {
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
            case q28.S /* 30 */:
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

    public static void y0(int i, ArrayList arrayList, boolean z) {
        wp7 w1 = wp7.w1(i);
        SparseIntArray sparseIntArray = w1.K0;
        if (z) {
            arrayList.add(new s19(12, R.drawable.filled_premium_status2, oo6.M0(2131746582, null), oo6.M0(2131746581, null)));
            arrayList.add(new s19(35, R.drawable.premium_tags, oo6.M0(2131746568, null), oo6.M0(2131746567, null)));
            arrayList.add(new s19(14, R.drawable.filled_premium_camera, oo6.M0(2131746580, null), oo6.M0(2131746579, null)));
        } else {
            arrayList.add(new s19(29, R.drawable.filled_location, oo6.M0(2131746619, null), oo6.M0(2131746618, null)));
            arrayList.add(new s19(30, R.drawable.filled_premium_hours, oo6.M0(2131746617, null), oo6.M0(2131746616, null)));
            arrayList.add(new s19(31, R.drawable.filled_open_message, oo6.M0(2131746615, null), oo6.M0(2131746614, null)));
            arrayList.add(new s19(32, R.drawable.premium_status, oo6.M0(2131746623, null), oo6.M0(2131746622, null)));
            arrayList.add(new s19(33, R.drawable.filled_premium_away, oo6.M0(2131746630, null), oo6.M0(2131746629, null)));
            arrayList.add(new s19(34, R.drawable.filled_premium_bots, oo6.M0(2131746625, null), oo6.M0(2131746624, null)));
            arrayList.add(new s19(37, R.drawable.filled_premium_chatlink, oo6.M0(2131746628, null), oo6.M0(2131746627, null)));
            arrayList.add(new s19(36, R.drawable.filled_premium_intro, oo6.M0(2131746621, null), oo6.M0(2131746620, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((s19) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = z31.a;
                }
            }
        }
        Collections.sort(arrayList, new fm7(w1, (byte) 3));
    }

    public static void z0(int i, ArrayList arrayList) {
        wp7 w1 = wp7.w1(i);
        String M0 = oo6.M0(2131746564, null);
        ft ftVar = w1.r4;
        byte b = 4;
        arrayList.add(new s19(0, R.drawable.msg_premium_limits, M0, oo6.a0(null, null, 2131746563, Integer.valueOf(ftVar.C3.f()), Integer.valueOf(ftVar.q1.f()), Integer.valueOf(ftVar.u1.f()), Integer.valueOf(ftVar.v1.f()), 4)));
        arrayList.add(new s19(14, R.drawable.msg_filled_stories, oo6.M0(2131746540, null), oo6.a0(null, null, 2131746539, new Object[0])));
        arrayList.add(new s19(1, R.drawable.msg_premium_uploads, oo6.M0(2131746530, null), oo6.M0(2131746529, null)));
        arrayList.add(new s19(2, R.drawable.msg_premium_speed, oo6.M0(2131746578, null), oo6.M0(2131746577, null)));
        arrayList.add(new s19(8, R.drawable.msg_premium_voice, oo6.M0(2131746528, null), oo6.M0(2131746527, null)));
        arrayList.add(new s19(3, R.drawable.msg_premium_ads, oo6.M0(2131746558, null), oo6.M0(2131746557, null)));
        arrayList.add(new s19(4, R.drawable.msg_premium_reactions, oo6.M0(2131746548, null), oo6.M0(2131746547, null)));
        arrayList.add(new s19(5, R.drawable.msg_premium_stickers, oo6.M0(2131746542, null), oo6.M0(2131746541, null)));
        arrayList.add(new s19(11, R.drawable.msg_premium_emoji, oo6.M0(2131746573, null), oo6.M0(2131746572, null)));
        arrayList.add(new s19(9, R.drawable.menu_premium_tools, oo6.M0(2131746591, null), oo6.M0(2131746590, null)));
        arrayList.add(new s19(6, R.drawable.msg_premium_badge, oo6.M0(2131746553, null), oo6.M0(2131746552, null)));
        arrayList.add(new s19(27, R.drawable.filled_messages_paid, oo6.M0(2131746555, null), oo6.M0(2131746554, null)));
        arrayList.add(new s19(7, R.drawable.msg_premium_avatar, oo6.M0(2131746588, null), oo6.M0(2131746587, null)));
        arrayList.add(new s19(24, R.drawable.premium_tags, oo6.M0(2131746537, null), oo6.M0(2131746535, null)));
        arrayList.add(new s19(10, R.drawable.msg_premium_icons, oo6.M0(2131746586, null), oo6.M0(2131746585, null)));
        arrayList.add(new s19(12, R.drawable.premium_status, oo6.M0(2131746570, null), oo6.M0(2131746569, null)));
        arrayList.add(new s19(13, R.drawable.msg_premium_translate, oo6.M0(2131746532, null), oo6.M0(2131746531, null)));
        arrayList.add(new s19(22, R.drawable.premium_wallpaper, oo6.M0(2131746525, null), oo6.M0(2131746524, null)));
        arrayList.add(new s19(23, R.drawable.premium_colors, oo6.M0(2131746551, null), oo6.M0(2131746550, null)));
        arrayList.add(new s19(26, R.drawable.menu_premium_seen, oo6.M0(2131746566, null), oo6.M0(2131746565, null)));
        arrayList.add(new s19(28, R.drawable.filled_premium_business, oo6.M0(2131743701, null), oo6.M0(2131746583, null)));
        arrayList.add(new s19(38, R.drawable.menu_premium_effects, oo6.M0(2131746575, null), oo6.M0(2131746574, null)));
        arrayList.add(new s19(39, R.drawable.msg_premium_icons, oo6.M0(2131746534, null), oo6.M0(2131746533, null)));
        arrayList.add(new s19(41, R.drawable.filled_sharing_off2_24, oo6.M0(2131746544, null), oo6.M0(2131746543, null)));
        arrayList.add(new s19(42, R.drawable.premium_ai_editor, oo6.M0(2131746593, null), oo6.M0(2131746592, null)));
        arrayList.add(new s19(43, R.drawable.premium_rich_editor, oo6.M0(2131746546, null), oo6.M0(2131746545, null)));
        SparseIntArray sparseIntArray = w1.J0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((s19) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = z31.a;
                }
            }
        }
        Collections.sort(arrayList, new fm7(w1, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(int i, View view) {
        t19 t19Var;
        nn nnVar;
        x09 x09Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
                if (c2 != null) {
                    ymd ymdVar = (ymd) view;
                    ymdVar.setChecked(!ymdVar.d());
                    c2.sponsored_enabled = ymdVar.d();
                    htc htcVar = new htc();
                    htcVar.enabled = c2.sponsored_enabled;
                    getConnectionsManager().sendRequest(htcVar, new jk5(this, (byte) 18));
                    getMessagesStorage().q2(c2, false);
                    return;
                }
                return;
            }
            if (view instanceof x09) {
                x09 x09Var2 = (x09) view;
                boolean z = this.k0;
                if (!z || !getUserConfig().p()) {
                    D0(this.currentAccount, x09Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            t19Var = (t19) arrayList.get(this.e);
                            showDialog(new w09(this, getParentActivity(), this.currentAccount, z, x09Var2.f.a, false, t19Var));
                            return;
                        }
                    }
                    t19Var = null;
                    showDialog(new w09(this, getParentActivity(), this.currentAccount, z, x09Var2.f.a, false, t19Var));
                    return;
                }
                byte b = x09Var2.f.a;
                if (b == 29) {
                    presentFragment(new up6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new mh5());
                    return;
                }
                if (b == 33) {
                    vf0 vf0Var = new vf0(null);
                    vf0Var.f = -4;
                    presentFragment(vf0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new j98());
                    return;
                }
                if (b == 34) {
                    presentFragment(new tk2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new mh9());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", aee.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new jz6(bundle, null));
                    return;
                }
                if (b != 12) {
                    if (b == 35) {
                        FiltersSetupActivity filtersSetupActivity = new FiltersSetupActivity();
                        filtersSetupActivity.f = true;
                        presentFragment(filtersSetupActivity);
                        return;
                    } else if (b == 36) {
                        presentFragment(new z61());
                        return;
                    } else {
                        if (b == 37) {
                            presentFragment(new g71());
                            return;
                        }
                        return;
                    }
                }
                Long i5 = nee.i(getUserConfig().f());
                pm7 pm7Var = new pm7(this, x09Var2, (byte) 10);
                if (this.y0 == null) {
                    gia[] giaVarArr = new gia[1];
                    boolean z2 = ((float) (x09Var2.getHeight() + x09Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = an.M(330.0f);
                    Point point = an.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(an.M(324.0f), point.x * 0.95f);
                    nn nnVar2 = x09Var2.h;
                    if (nnVar2 != null) {
                        Drawable[] drawableArr = nnVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof pn) {
                                ((pn) drawable).n(nnVar2);
                            }
                            drawableArr[1] = null;
                        }
                        nn nnVar3 = x09Var2.h;
                        if (nnVar3 != null) {
                            nnVar3.f();
                            x09Var2.c();
                            Rect rect = an.Q;
                            rect.set(x09Var2.h.getBounds());
                            int M2 = z2 ? (an.M(12.0f) + (-rect.centerY())) - min : (-(x09Var2.getHeight() - rect.centerY())) - an.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            nnVar = nnVar3;
                            i2 = M2;
                        } else {
                            nnVar = nnVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        x09Var = x09Var2;
                    } else {
                        nnVar = null;
                        x09Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i6 = i2;
                    m19 m19Var = new m19(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, pm7Var, giaVarArr);
                    m19Var.k1 = true;
                    m19Var.setSelected(i5);
                    m19Var.setSaveState(3);
                    m19Var.x(nnVar, x09Var);
                    n19 n19Var = new n19(this, m19Var);
                    this.y0 = n19Var;
                    giaVarArr[0] = n19Var;
                    n19Var.showAsDropDown(x09Var2, 0, i6, 53);
                    giaVarArr[0].a();
                }
            }
        }
    }

    public final void F0() {
        r19 r19Var;
        if (this.h0.getMeasuredWidth() == 0 || this.h0.getMeasuredHeight() == 0 || (r19Var = this.Y) == null || r19Var.d == null) {
            return;
        }
        if (!this.l0) {
            int measuredWidth = this.h0.getMeasuredWidth();
            int measuredHeight = this.h0.getMeasuredHeight();
            z09 z09Var = this.q0;
            z09Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.p0;
            canvas.save();
            canvas.scale(100.0f / this.h0.getMeasuredWidth(), 100.0f / this.h0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.h0.getMeasuredWidth(), this.h0.getMeasuredHeight(), z09Var.f);
            canvas.restore();
            this.Y.d.setBackgroundBitmap(this.o0);
            return;
        }
        int f = fr2.f(0.5f, getThemedColor(fqd.vk), getThemedColor(fqd.b5));
        pg4 pg4Var = this.v0;
        pg4 pg4Var2 = this.Y.d;
        if (pg4Var == pg4Var2 && this.w0 == f) {
            return;
        }
        this.v0 = pg4Var2;
        this.w0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.Y.d.setBackgroundBitmap(createBitmap);
    }

    public final void G0(boolean z) {
        if (this.i0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((t19) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (oo6.a0) {
                    z = false;
                }
                if (!z31.b() && (!vk0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((t19) arrayList.get(this.e)).f == null)) {
                    this.i0.b(oo6.M0(2131748418, null), null, z);
                    this.O.setOnClickListener(new o30((byte) 1));
                    this.i0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.i0.b(A0(this.currentAccount, (t19) arrayList.get(this.e)), null, z);
                    this.O.setOnClickListener(new py8(this, (byte) 2));
                    this.i0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void H0() {
        z15 z15Var;
        if (this.Y == null || this.actionBar == null) {
            return;
        }
        boolean z = this.l0;
        int v0 = fqd.v0(null, z ? fqd.A6 : fqd.Ck, false);
        if (v0 != this.x0) {
            this.x0 = v0;
            this.actionBar.L(v0, true);
            this.actionBar.L(v0, false);
        }
        int i = fqd.Ck;
        int p = fr2.p(fqd.v0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.t0 != p) {
            aVar.K(p, false);
        }
        this.Z.a.g();
        r19 r19Var = this.Y;
        if (r19Var != null) {
            r19Var.a.setTextColor(fqd.v0(null, z ? fqd.A6 : i, false));
            TextView textView = this.Y.b;
            if (z) {
                i = fqd.A6;
            }
            textView.setTextColor(fqd.v0(null, i, false));
            pg4 pg4Var = this.Y.d;
            if (pg4Var != null && (z15Var = pg4Var.b) != null) {
                if (z) {
                    z15Var.z = fqd.Gk;
                    z15Var.A = fqd.Hk;
                }
                z15Var.b();
            }
        }
        F0();
    }

    public final void I0(boolean z) {
        pg4 pg4Var;
        if (z != this.d0) {
            this.d0 = z;
            r19 r19Var = this.Y;
            if (r19Var != null && (pg4Var = r19Var.d) != null) {
                pg4Var.setDialogVisible(z);
            }
            this.Z.setPaused(z);
            this.h0.invalidate();
        }
    }

    public final void J0() {
        t19 t19Var;
        this.y = -1;
        this.I = -1;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.K = -1;
        this.showAdsRow = -1;
        this.L = -1;
        this.h = 1;
        this.n = true;
        int size = this.b.size() + 1;
        this.h = size;
        this.r = size;
        boolean z = this.k0;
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
        this.H = i4;
        this.h = i4 + 2;
        this.J = i4 + 1;
        if (z && getUserConfig().p()) {
            int i5 = this.h;
            this.K = i5;
            this.showAdsRow = i5 + 1;
            this.h = i5 + 3;
            this.L = i5 + 2;
        }
        an.Y3(this.N, (getUserConfig().p() && ((t19Var = this.f) == null || t19Var.a.months >= ((t19) this.d.get(this.e)).a.months || this.t0)) ? false : true, 1.0f, true, false);
        int M = this.N.getVisibility() == 0 ? an.M(64.0f) : 0;
        em4 em4Var = this.T;
        em4Var.M = (this.b0 + M) - an.M(16.0f);
        em4Var.o1();
        this.T.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        pg4 pg4Var;
        r19 r19Var = this.Y;
        return r19Var == null || (pg4Var = r19Var.d) == null || !pg4Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 7;
        this.D0 = new sd0(this, b);
        byte b2 = 1;
        this.hasOwnBackground = true;
        byte b3 = 0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.U;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int v0 = fqd.v0(null, fqd.xk, false);
        int v02 = fqd.v0(null, fqd.wk, false);
        int i = fqd.vk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{v0, v02, fqd.v0(null, i, false), fqd.v0(null, fqd.uk, false), fqd.v0(null, fqd.tk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.V = linearGradient2;
        linearGradient2.setLocalMatrix(this.W);
        this.X.setShader(this.V);
        this.P = new x09(context, null);
        this.Q = new e29(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.k0;
        if (z) {
            y0(i2, arrayList, false);
            y0(this.currentAccount, arrayList2, true);
            qh9.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                c57.e0(this.currentAccount).o0(tL_inputStickerSetShortName, false);
                r61.a(this.currentAccount).c(null);
                if (getMessagesController().R0.isEmpty()) {
                    getMessagesController().q3();
                }
                k71 d = k71.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        } else {
            z0(i2, arrayList);
        }
        Rect rect = new Rect();
        Drawable e = w50.e(context, R.drawable.sheet_shadow_round);
        this.M = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(fqd.b5), PorterDuff.Mode.MULTIPLY));
        this.M.getPadding(rect);
        this.b0 = an.m;
        this.h0 = new l19(this, context);
        tne tneVar = new tne(this.h0);
        l19 l19Var = this.h0;
        go0 go0Var = this.B0;
        go0Var.h = tneVar;
        go0Var.i = l19Var;
        tne tneVar2 = new tne(this.h0);
        l19 l19Var2 = this.h0;
        go0 go0Var2 = this.C0;
        go0Var2.h = tneVar2;
        go0Var2.i = l19Var2;
        pn9 pn9Var = new pn9(context, null);
        this.a = pn9Var;
        pn9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new yn0(this, (byte) 8));
        this.a.J0(new k19(this, b3));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        pn9 pn9Var2 = this.a;
        em4 em4Var = new em4((an.M(68.0f) + this.b0) - an.M(16.0f), this.a);
        this.T = em4Var;
        pn9Var2.setLayoutManager(em4Var);
        this.T.R = true;
        this.a.setAdapter(new b0(this));
        this.a.l(new nj7(this, b));
        this.Y = new r19(this, context);
        odb odbVar = new odb(context);
        this.Z = odbVar;
        odbVar.c();
        if (z) {
            odb odbVar2 = this.Z;
            if (this.l0) {
                ndb ndbVar = odbVar2.a;
                ndbVar.q = true;
                ndbVar.J = false;
                ndbVar.H = true;
                ndbVar.I = true;
                ndbVar.k = an.M(-14.0f);
                ndb ndbVar2 = this.Z.a;
                ndbVar2.x = (short) 2000;
                ndbVar2.y = (short) 3000;
                ndbVar2.r = (byte) 16;
                ndbVar2.G = false;
                ndbVar2.N = 28;
                ndbVar2.P = i;
            } else {
                ndb ndbVar3 = odbVar2.a;
                ndbVar3.I = true;
                ndbVar3.k = an.M(28.0f);
                ndb ndbVar4 = this.Z.a;
                ndbVar4.x = (short) 2000;
                ndbVar4.y = (short) 3000;
                ndbVar4.r = (byte) 16;
                ndbVar4.G = false;
                ndbVar4.N = 28;
            }
        }
        this.Y.d.setStarParticlesView(this.Z);
        this.h0.addView(this.Z, hyg.c(-2.0f, -1));
        this.h0.addView(this.Y, hyg.c(-2.0f, -1));
        this.a.setOnItemClickListener(new to4(this, (byte) 23));
        this.h0.addView(this.a, hyg.d(-1, -1.0f, q28.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.O = new FrameLayout(context);
        n09 n09Var = new n09(getResourceProvider(), context, false);
        this.i0 = n09Var;
        n09Var.Q = true;
        n09Var.setClickable(false);
        n09Var.y.setClickable(false);
        n09Var.setStateListAnimator(null);
        G0(false);
        this.N = new FrameLayout(context);
        this.O.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        this.O.addView(this.i0, hyg.c(-1.0f, -1));
        FrameLayout frameLayout = this.O;
        eo0 c = go0Var.c(frameLayout, null, false);
        c.q(d0g.j(this.resourceProvider));
        c.s(an.M(28.0f));
        c.r(an.M(5.0f));
        frameLayout.setBackground(c);
        y4h.b(this.O, 0.02f, 1.5f);
        this.N.addView(this.O, hyg.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        no0 no0Var = new no0(go0Var.c(this.N, null, false));
        no0Var.b(an.M(40.0f), false);
        this.z0 = new no0(go0Var.c(this.h0, null, false));
        this.N.setBackground(no0Var);
        if (getUserConfig().o()) {
            this.h0.addView(this.N, hyg.e(-1, -2, 80));
        }
        this.fragmentView = this.h0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        ww5 ww5Var = this.parentLayout;
        if (ww5Var == null || !((ActionBarLayout) ww5Var).X0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new r46(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.h0.addView(this.actionBar, hyg.e(-1, -2, 48));
        H0();
        J0();
        this.Y.d.m(200L);
        if (this.t0) {
            an.i3(new k19(this, b2), 400L);
        }
        c57.e0(this.currentAccount).r1();
        E0(this.m0);
        View view = this.fragmentView;
        yb8 yb8Var = new yb8(this, (byte) 18);
        WeakHashMap weakHashMap = dme.a;
        vle.i(view, yb8Var);
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.s5;
        int i4 = q28.p5;
        if (i == i3 || i == i4) {
            G0(false);
            this.Y.a();
        }
        if (i == q28.o5 || i == i4) {
            this.Y.b();
            this.Y.a();
            J0();
            this.a.getAdapter().f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final yz3 getEdgeToEdgeSupportMode() {
        return yz3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return o5h.a(new k30(this, (byte) 14), fqd.uk, fqd.vk, fqd.wk, fqd.xk, fqd.yk, fqd.zk, fqd.Ak, fqd.Bk, fqd.Ck, fqd.Ek, fqd.Fk, fqd.Dk, fqd.Ik);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return this.l0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        I0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (getMessagesController().T3()) {
            return false;
        }
        q28.e().b(this, q28.s5);
        q28.e().b(this, q28.o5);
        getNotificationCenter().b(this, q28.p5);
        if (getMediaDataController().H != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().H.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                gk4.I(this.currentAccount).a0(document, getMediaDataController().H, 3, 0);
            }
        }
        if (this.k0) {
            ovd.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q28.e().n(this, q28.s5);
        q28.e().n(this, q28.o5);
        getNotificationCenter().n(this, q28.p5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        pg4 pg4Var;
        super.onPause();
        r19 r19Var = this.Y;
        if (r19Var != null && (pg4Var = r19Var.d) != null) {
            pg4Var.setDialogVisible(true);
        }
        odb odbVar = this.Z;
        if (odbVar != null) {
            odbVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        pg4 pg4Var;
        super.onResume();
        r19 r19Var = this.Y;
        if (r19Var != null && (pg4Var = r19Var.d) != null) {
            pg4Var.setPaused(false);
            this.Y.d.setDialogVisible(false);
        }
        this.Z.setPaused(false);
        setBulletinDelegate(new i00(this, (byte) 18));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(fqd.b5);
        Drawable drawable = this.M;
        if (drawable != null && (drawable != this.G0 || themedColor != this.H0)) {
            this.G0 = drawable;
            this.H0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            odb odbVar = this.Z;
            if (odbVar == null || odbVar.a == null || this.h0 == null) {
                return;
            }
            H0();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        Dialog showDialog = super.showDialog(dialog);
        I0(showDialog != null);
        return showDialog;
    }

    public final void v0() {
        jx3 jx3Var;
        if (Build.VERSION.SDK_INT < 31 || (jx3Var = this.A0) == null) {
            return;
        }
        this.F0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.s0.d) - an.M(132.0f), this.fragmentView.getMeasuredWidth(), an.M(48.0f) + this.fragmentView.getMeasuredHeight());
        jx3Var.g(1, this.E0);
        jx3Var.e(this.D0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}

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
import org.telegram.tlgen.TLMethod_account_toggleSponsoredMessages;
import org.telegram.tlgen.TLMethod_help_saveAppLog;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements r28 {
    public final ox3 A0;
    public final jo0 B0;
    public final jo0 C0;
    public ud0 D0;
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
    public b19 P;
    public i29 Q;
    public int R;
    public int S;
    public km4 T;
    public final Paint U;
    public LinearGradient V;
    public final Matrix W;
    public final Paint X;
    public v19 Y;
    public udb Z;
    public un9 a;
    public boolean a0;
    public final ArrayList b;
    public int b0;
    public final ArrayList c;
    public int c0;
    public final ArrayList d;
    public boolean d0;
    public int e;
    public boolean e0;
    public x19 f;
    public float f0;
    public int g0;
    public int h;
    public p19 h0;
    public r09 i0;
    public float j0;
    public final boolean k0;
    public final boolean l0;
    public final String m0;
    public boolean n;
    public boolean n0;
    public final Bitmap o0;
    public final Canvas p0;
    public final d19 q0;
    public int r;
    public final d19 r0;
    public int s;
    public x26 s0;
    int showAdsRow;
    public boolean t0;
    public float u0;
    public vg4 v0;
    public int w;
    public int w0;
    public int x;
    public int x0;
    public int y;
    public r19 y0;
    public qo0 z0;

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
        this.q0 = new d19(d7c.yk, d7c.zk, d7c.Ak, d7c.Bk, null);
        this.s0 = x26.e;
        d19 d19Var = new d19(d7c.uk, d7c.vk, -1, -1, null);
        this.r0 = d19Var;
        d19Var.m = true;
        d19Var.o = 0.0f;
        d19Var.p = 0.0f;
        d19Var.q = 1.0f;
        d19Var.b = 0.0f;
        d19Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.E0 = arrayList;
        RectF rectF = new RectF();
        this.F0 = rectF;
        arrayList.add(rectF);
        this.k0 = i;
        if (!d7c.I.o() && i == 1) {
            z = true;
        }
        this.l0 = z;
        this.m0 = str;
        yi4 yi4Var = new yi4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            ox3 ox3Var = new ox3(true);
            this.A0 = ox3Var;
            jb5 jb5Var = new jb5(null);
            jb5Var.d = ox3Var;
            jb5Var.e = -3;
            jb5Var.f = yi4Var;
            this.B0 = new jo0(jb5Var, jb5Var, jb5Var);
        } else {
            this.A0 = null;
            this.B0 = new jo0(yi4Var, yi4Var, yi4Var);
        }
        this.C0 = new jo0(yi4Var, yi4Var, yi4Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A0(int i, x19 x19Var) {
        String str;
        String e;
        boolean z = e41.a;
        int i2 = 2131743878;
        if (x19Var != null) {
            if (!e41.b()) {
                x19Var.a();
                if (x19Var.g == null) {
                    return uo6.M0(2131748418, null);
                }
            }
            boolean p = yuc.h(i).p();
            int i3 = x19Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? x19Var.f() : x19Var.e();
            if (p) {
                i2 = z3 ? 2131743256 : 2131743257;
            } else {
                if (z3) {
                    if (cq7.w1(i).r4.j3.f) {
                        f = x19Var.e();
                    } else {
                        f = x19Var.d();
                    }
                } else if (!z2) {
                    f = x19Var.e();
                } else {
                    if (!cq7.w1(i).r4.j3.f) {
                        return uo6.a0(null, null, 2131743879, x19Var.d(), uo6.G(x19Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = x19Var.e();
                }
                i2 = 2131743884;
            }
            return uo6.a0(null, null, i2, f);
        }
        if (e41.b()) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = i57.e0(i).H;
            if (tL_help_premiumPromo == null) {
                return uo6.M0(2131743883, null);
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
                return uo6.M0(2131743883, null);
            }
            if (tL_premiumSubscriptionOption.months != 12) {
                e = yk0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
            } else {
                if (!cq7.w1(i).r4.j3.f) {
                    e = yk0.h().e(tL_premiumSubscriptionOption.amount, tL_premiumSubscriptionOption.currency);
                    return uo6.a0(null, null, i2, e);
                }
                e = yk0.h().e(tL_premiumSubscriptionOption.amount / 12, tL_premiumSubscriptionOption.currency);
            }
            i2 = 2131743884;
            return uo6.a0(null, null, i2, e);
        }
        c59 c59Var = yk0.l;
        if (c59Var != null) {
            ArrayList arrayList2 = c59Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = (ArrayList) ((b59) arrayList2.get(0)).b.b;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    a59 a59Var = (a59) obj;
                    if (a59Var.d.equals("P1M")) {
                        str = a59Var.a;
                    } else if (a59Var.d.equals("P1Y")) {
                        if (cq7.w1(i).r4.j3.f) {
                            yk0.h();
                            str = yk0.f(a59Var.c, 6, a59Var.b / 12, false);
                        } else {
                            yk0.h();
                            str = yk0.f(a59Var.c, 6, a59Var.b, false);
                        }
                    }
                }
                i2 = 2131743884;
                return str != null ? uo6.M0(2131748418, null) : uo6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131743884;
        if (str != null) {
        }
    }

    public static void C0() {
        TLMethod_help_saveAppLog tLMethod_help_saveAppLog = new TLMethod_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(yuc.w0).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_accept";
        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
        tLMethod_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(yuc.w0).sendRequest(tLMethod_help_saveAppLog, new jj2((byte) 0));
    }

    public static void D0(int i, int i2) {
        TLMethod_help_saveAppLog tLMethod_help_saveAppLog = new TLMethod_help_saveAppLog();
        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
        tL_inputAppEvent.time = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_inputAppEvent.type = "premium.promo_screen_tap";
        TLRPC.TL_jsonObject tL_jsonObject = new TLRPC.TL_jsonObject();
        tL_inputAppEvent.data = tL_jsonObject;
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
        tLMethod_help_saveAppLog.events.add(tL_inputAppEvent);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_help_saveAppLog, new jj2((byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void E0(String str) {
        TLRPC.TL_jsonNull tL_jsonNull;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yuc.w0);
        TLMethod_help_saveAppLog tLMethod_help_saveAppLog = new TLMethod_help_saveAppLog();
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
        tLMethod_help_saveAppLog.events.add(tL_inputAppEvent);
        connectionsManager.sendRequest(tLMethod_help_saveAppLog, new jj2((byte) 0));
    }

    public static void w0(org.telegram.ui.ActionBar.e eVar, x19 x19Var, String str, v6e v6eVar) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = e41.a;
        int currentAccount = eVar == null ? yuc.w0 : eVar.getCurrentAccount();
        if (cq7.w1(currentAccount).B2()) {
            i5.b(currentAccount);
            return;
        }
        if (x19Var == null && (tL_help_premiumPromo = i57.e0(currentAccount).H) != null) {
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
                    x19Var = new x19(tL_premiumSubscriptionOption3);
                } else if (i2 == 12) {
                    x19Var = new x19(tL_premiumSubscriptionOption3);
                    break;
                }
            }
        }
        x19 x19Var2 = x19Var;
        C0();
        if (!e41.b()) {
            c59 c59Var = yk0.l;
            if (c59Var == null || c59Var.h.isEmpty()) {
                return;
            }
            if (x19Var2.f == null) {
                x19Var2.f = yk0.l;
            }
            x19Var2.a();
            if (x19Var2.g == null) {
                return;
            }
            yk0.h().p("subs", new cp((Object) eVar, currentAccount, (Object) v6eVar, (Object) x19Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.N1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (x19Var2 != null && (tL_premiumSubscriptionOption = x19Var2.a) != null && (str2 = tL_premiumSubscriptionOption.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.a1 = true;
                }
                k31.u(launchActivity, x19Var2.a.bot_url);
                return;
            }
            cq7 w1 = cq7.w1(currentAccount);
            if (TextUtils.isEmpty(w1.r4.T0.f)) {
                if (TextUtils.isEmpty(w1.r4.V0.f)) {
                    return;
                }
                launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + w1.r4.V0.f)), null);
                return;
            }
            launchActivity.a1 = true;
            launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + w1.r4.T0.f + "?start=" + str)), null);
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
            case v28.S /* 30 */:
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
        cq7 w1 = cq7.w1(i);
        SparseIntArray sparseIntArray = w1.K0;
        if (z) {
            arrayList.add(new w19(12, R.drawable.filled_premium_status2, uo6.M0(2131746582, null), uo6.M0(2131746581, null)));
            arrayList.add(new w19(35, R.drawable.premium_tags, uo6.M0(2131746568, null), uo6.M0(2131746567, null)));
            arrayList.add(new w19(14, R.drawable.filled_premium_camera, uo6.M0(2131746580, null), uo6.M0(2131746579, null)));
        } else {
            arrayList.add(new w19(29, R.drawable.filled_location, uo6.M0(2131746619, null), uo6.M0(2131746618, null)));
            arrayList.add(new w19(30, R.drawable.filled_premium_hours, uo6.M0(2131746617, null), uo6.M0(2131746616, null)));
            arrayList.add(new w19(31, R.drawable.filled_open_message, uo6.M0(2131746615, null), uo6.M0(2131746614, null)));
            arrayList.add(new w19(32, R.drawable.premium_status, uo6.M0(2131746623, null), uo6.M0(2131746622, null)));
            arrayList.add(new w19(33, R.drawable.filled_premium_away, uo6.M0(2131746630, null), uo6.M0(2131746629, null)));
            arrayList.add(new w19(34, R.drawable.filled_premium_bots, uo6.M0(2131746625, null), uo6.M0(2131746624, null)));
            arrayList.add(new w19(37, R.drawable.filled_premium_chatlink, uo6.M0(2131746628, null), uo6.M0(2131746627, null)));
            arrayList.add(new w19(36, R.drawable.filled_premium_intro, uo6.M0(2131746621, null), uo6.M0(2131746620, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((w19) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = e41.a;
                }
            }
        }
        Collections.sort(arrayList, new pm7(w1, (byte) 3));
    }

    public static void z0(int i, ArrayList arrayList) {
        cq7 w1 = cq7.w1(i);
        String M0 = uo6.M0(2131746564, null);
        ht htVar = w1.r4;
        byte b = 4;
        arrayList.add(new w19(0, R.drawable.msg_premium_limits, M0, uo6.a0(null, null, 2131746563, Integer.valueOf(htVar.B3.f()), Integer.valueOf(htVar.p1.f()), Integer.valueOf(htVar.t1.f()), Integer.valueOf(htVar.u1.f()), 4)));
        arrayList.add(new w19(14, R.drawable.msg_filled_stories, uo6.M0(2131746540, null), uo6.a0(null, null, 2131746539, new Object[0])));
        arrayList.add(new w19(1, R.drawable.msg_premium_uploads, uo6.M0(2131746530, null), uo6.M0(2131746529, null)));
        arrayList.add(new w19(2, R.drawable.msg_premium_speed, uo6.M0(2131746578, null), uo6.M0(2131746577, null)));
        arrayList.add(new w19(8, R.drawable.msg_premium_voice, uo6.M0(2131746528, null), uo6.M0(2131746527, null)));
        arrayList.add(new w19(3, R.drawable.msg_premium_ads, uo6.M0(2131746558, null), uo6.M0(2131746557, null)));
        arrayList.add(new w19(4, R.drawable.msg_premium_reactions, uo6.M0(2131746548, null), uo6.M0(2131746547, null)));
        arrayList.add(new w19(5, R.drawable.msg_premium_stickers, uo6.M0(2131746542, null), uo6.M0(2131746541, null)));
        arrayList.add(new w19(11, R.drawable.msg_premium_emoji, uo6.M0(2131746573, null), uo6.M0(2131746572, null)));
        arrayList.add(new w19(9, R.drawable.menu_premium_tools, uo6.M0(2131746591, null), uo6.M0(2131746590, null)));
        arrayList.add(new w19(6, R.drawable.msg_premium_badge, uo6.M0(2131746553, null), uo6.M0(2131746552, null)));
        arrayList.add(new w19(27, R.drawable.filled_messages_paid, uo6.M0(2131746555, null), uo6.M0(2131746554, null)));
        arrayList.add(new w19(7, R.drawable.msg_premium_avatar, uo6.M0(2131746588, null), uo6.M0(2131746587, null)));
        arrayList.add(new w19(24, R.drawable.premium_tags, uo6.M0(2131746537, null), uo6.M0(2131746535, null)));
        arrayList.add(new w19(10, R.drawable.msg_premium_icons, uo6.M0(2131746586, null), uo6.M0(2131746585, null)));
        arrayList.add(new w19(12, R.drawable.premium_status, uo6.M0(2131746570, null), uo6.M0(2131746569, null)));
        arrayList.add(new w19(13, R.drawable.msg_premium_translate, uo6.M0(2131746532, null), uo6.M0(2131746531, null)));
        arrayList.add(new w19(22, R.drawable.premium_wallpaper, uo6.M0(2131746525, null), uo6.M0(2131746524, null)));
        arrayList.add(new w19(23, R.drawable.premium_colors, uo6.M0(2131746551, null), uo6.M0(2131746550, null)));
        arrayList.add(new w19(26, R.drawable.menu_premium_seen, uo6.M0(2131746566, null), uo6.M0(2131746565, null)));
        arrayList.add(new w19(28, R.drawable.filled_premium_business, uo6.M0(2131743701, null), uo6.M0(2131746583, null)));
        arrayList.add(new w19(38, R.drawable.menu_premium_effects, uo6.M0(2131746575, null), uo6.M0(2131746574, null)));
        arrayList.add(new w19(39, R.drawable.msg_premium_icons, uo6.M0(2131746534, null), uo6.M0(2131746533, null)));
        arrayList.add(new w19(41, R.drawable.filled_sharing_off2_24, uo6.M0(2131746544, null), uo6.M0(2131746543, null)));
        arrayList.add(new w19(42, R.drawable.premium_ai_editor, uo6.M0(2131746593, null), uo6.M0(2131746592, null)));
        arrayList.add(new w19(43, R.drawable.premium_rich_editor, uo6.M0(2131746546, null), uo6.M0(2131746545, null)));
        SparseIntArray sparseIntArray = w1.J0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((w19) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = e41.a;
                }
            }
        }
        Collections.sort(arrayList, new pm7(w1, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(int i, View view) {
        x19 x19Var;
        pn pnVar;
        b19 b19Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
                if (c2 != null) {
                    w3c w3cVar = (w3c) view;
                    w3cVar.setChecked(!w3cVar.d());
                    c2.sponsored_enabled = w3cVar.d();
                    TLMethod_account_toggleSponsoredMessages tLMethod_account_toggleSponsoredMessages = new TLMethod_account_toggleSponsoredMessages();
                    tLMethod_account_toggleSponsoredMessages.enabled = c2.sponsored_enabled;
                    getConnectionsManager().sendRequest(tLMethod_account_toggleSponsoredMessages, new qk5(this, (byte) 18));
                    getMessagesStorage().p2(c2, false);
                    return;
                }
                return;
            }
            if (view instanceof b19) {
                b19 b19Var2 = (b19) view;
                boolean z = this.k0;
                if (!z || !getUserConfig().p()) {
                    D0(this.currentAccount, b19Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            x19Var = (x19) arrayList.get(this.e);
                            showDialog(new a19(this, getParentActivity(), this.currentAccount, z, b19Var2.f.a, false, x19Var));
                            return;
                        }
                    }
                    x19Var = null;
                    showDialog(new a19(this, getParentActivity(), this.currentAccount, z, b19Var2.f.a, false, x19Var));
                    return;
                }
                byte b = b19Var2.f.a;
                if (b == 29) {
                    presentFragment(new aq6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new th5());
                    return;
                }
                if (b == 33) {
                    xf0 xf0Var = new xf0(null);
                    xf0Var.f = -4;
                    presentFragment(xf0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new o98());
                    return;
                }
                if (b == 34) {
                    presentFragment(new bl2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new rh9());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", yuc.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new qz6(bundle, null));
                    return;
                }
                if (b != 12) {
                    if (b == 35) {
                        FiltersSetupActivity filtersSetupActivity = new FiltersSetupActivity();
                        filtersSetupActivity.f = true;
                        presentFragment(filtersSetupActivity);
                        return;
                    } else if (b == 36) {
                        presentFragment(new e71());
                        return;
                    } else {
                        if (b == 37) {
                            presentFragment(new l71());
                            return;
                        }
                        return;
                    }
                }
                Long i5 = lvc.i(getUserConfig().f());
                ym7 ym7Var = new ym7(this, b19Var2, (byte) 10);
                if (this.y0 == null) {
                    oia[] oiaVarArr = new oia[1];
                    boolean z2 = ((float) (b19Var2.getHeight() + b19Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = cn.M(330.0f);
                    Point point = cn.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(cn.M(324.0f), point.x * 0.95f);
                    pn pnVar2 = b19Var2.h;
                    if (pnVar2 != null) {
                        Drawable[] drawableArr = pnVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof rn) {
                                ((rn) drawable).n(pnVar2);
                            }
                            drawableArr[1] = null;
                        }
                        pn pnVar3 = b19Var2.h;
                        if (pnVar3 != null) {
                            pnVar3.f();
                            b19Var2.c();
                            Rect rect = cn.Q;
                            rect.set(b19Var2.h.getBounds());
                            int M2 = z2 ? (cn.M(12.0f) + (-rect.centerY())) - min : (-(b19Var2.getHeight() - rect.centerY())) - cn.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            pnVar = pnVar3;
                            i2 = M2;
                        } else {
                            pnVar = pnVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        b19Var = b19Var2;
                    } else {
                        pnVar = null;
                        b19Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i6 = i2;
                    q19 q19Var = new q19(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, ym7Var, oiaVarArr);
                    q19Var.k1 = true;
                    q19Var.setSelected(i5);
                    q19Var.setSaveState(3);
                    q19Var.x(pnVar, b19Var);
                    r19 r19Var = new r19(this, q19Var);
                    this.y0 = r19Var;
                    oiaVarArr[0] = r19Var;
                    r19Var.showAsDropDown(b19Var2, 0, i6, 53);
                    oiaVarArr[0].a();
                }
            }
        }
    }

    public final void F0() {
        v19 v19Var;
        if (this.h0.getMeasuredWidth() == 0 || this.h0.getMeasuredHeight() == 0 || (v19Var = this.Y) == null || v19Var.d == null) {
            return;
        }
        if (!this.l0) {
            int measuredWidth = this.h0.getMeasuredWidth();
            int measuredHeight = this.h0.getMeasuredHeight();
            d19 d19Var = this.q0;
            d19Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.p0;
            canvas.save();
            canvas.scale(100.0f / this.h0.getMeasuredWidth(), 100.0f / this.h0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.h0.getMeasuredWidth(), this.h0.getMeasuredHeight(), d19Var.f);
            canvas.restore();
            this.Y.d.setBackgroundBitmap(this.o0);
            return;
        }
        int f = mr2.f(0.5f, getThemedColor(d7c.vk), getThemedColor(d7c.b5));
        vg4 vg4Var = this.v0;
        vg4 vg4Var2 = this.Y.d;
        if (vg4Var == vg4Var2 && this.w0 == f) {
            return;
        }
        this.v0 = vg4Var2;
        this.w0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.Y.d.setBackgroundBitmap(createBitmap);
    }

    public final void G0(boolean z) {
        if (this.i0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((x19) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (uo6.a0) {
                    z = false;
                }
                if (!e41.b() && (!yk0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((x19) arrayList.get(this.e)).f == null)) {
                    this.i0.b(uo6.M0(2131748418, null), null, z);
                    this.O.setOnClickListener(new q30((byte) 1));
                    this.i0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.i0.b(A0(this.currentAccount, (x19) arrayList.get(this.e)), null, z);
                    this.O.setOnClickListener(new uy8(this, (byte) 2));
                    this.i0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void H0() {
        e25 e25Var;
        if (this.Y == null || this.actionBar == null) {
            return;
        }
        boolean z = this.l0;
        int v0 = d7c.v0(null, z ? d7c.A6 : d7c.Ck, false);
        if (v0 != this.x0) {
            this.x0 = v0;
            this.actionBar.M(v0, true);
            this.actionBar.M(v0, false);
        }
        int i = d7c.Ck;
        int p = mr2.p(d7c.v0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.t0 != p) {
            aVar.L(p, false);
        }
        this.Z.a.g();
        v19 v19Var = this.Y;
        if (v19Var != null) {
            v19Var.a.setTextColor(d7c.v0(null, z ? d7c.A6 : i, false));
            TextView textView = this.Y.b;
            if (z) {
                i = d7c.A6;
            }
            textView.setTextColor(d7c.v0(null, i, false));
            vg4 vg4Var = this.Y.d;
            if (vg4Var != null && (e25Var = vg4Var.b) != null) {
                if (z) {
                    e25Var.z = d7c.Gk;
                    e25Var.A = d7c.Hk;
                }
                e25Var.b();
            }
        }
        F0();
    }

    public final void I0(boolean z) {
        vg4 vg4Var;
        if (z != this.d0) {
            this.d0 = z;
            v19 v19Var = this.Y;
            if (v19Var != null && (vg4Var = v19Var.d) != null) {
                vg4Var.setDialogVisible(z);
            }
            this.Z.setPaused(z);
            this.h0.invalidate();
        }
    }

    public final void J0() {
        x19 x19Var;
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
        cn.X3(this.N, (getUserConfig().p() && ((x19Var = this.f) == null || x19Var.a.months >= ((x19) this.d.get(this.e)).a.months || this.t0)) ? false : true, 1.0f, true, false);
        int M = this.N.getVisibility() == 0 ? cn.M(64.0f) : 0;
        km4 km4Var = this.T;
        km4Var.M = (this.b0 + M) - cn.M(16.0f);
        km4Var.o1();
        this.T.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        vg4 vg4Var;
        v19 v19Var = this.Y;
        return v19Var == null || (vg4Var = v19Var.d) == null || !vg4Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 7;
        this.D0 = new ud0(this, b);
        byte b2 = 1;
        this.hasOwnBackground = true;
        byte b3 = 0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.U;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int v0 = d7c.v0(null, d7c.xk, false);
        int v02 = d7c.v0(null, d7c.wk, false);
        int i = d7c.vk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{v0, v02, d7c.v0(null, i, false), d7c.v0(null, d7c.uk, false), d7c.v0(null, d7c.tk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.V = linearGradient2;
        linearGradient2.setLocalMatrix(this.W);
        this.X.setShader(this.V);
        this.P = new b19(context, null);
        this.Q = new i29(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.k0;
        if (z) {
            y0(i2, arrayList, false);
            y0(this.currentAccount, arrayList2, true);
            vh9.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
                i57.e0(this.currentAccount).o0(tL_inputStickerSetShortName, false);
                w61.a(this.currentAccount).c(null);
                if (getMessagesController().R0.isEmpty()) {
                    getMessagesController().q3();
                }
                p71 d = p71.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        } else {
            z0(i2, arrayList);
        }
        Rect rect = new Rect();
        Drawable e = y50.e(context, R.drawable.sheet_shadow_round);
        this.M = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(d7c.b5), PorterDuff.Mode.MULTIPLY));
        this.M.getPadding(rect);
        this.b0 = cn.m;
        this.h0 = new p19(this, context);
        r4d r4dVar = new r4d(this.h0);
        p19 p19Var = this.h0;
        jo0 jo0Var = this.B0;
        jo0Var.h = r4dVar;
        jo0Var.i = p19Var;
        r4d r4dVar2 = new r4d(this.h0);
        p19 p19Var2 = this.h0;
        jo0 jo0Var2 = this.C0;
        jo0Var2.h = r4dVar2;
        jo0Var2.i = p19Var2;
        un9 un9Var = new un9(context, null);
        this.a = un9Var;
        un9Var.setClipToOutline(true);
        this.a.setOutlineProvider(new bo0(this, (byte) 8));
        this.a.J0(new o19(this, b3));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        un9 un9Var2 = this.a;
        km4 km4Var = new km4((cn.M(68.0f) + this.b0) - cn.M(16.0f), this.a);
        this.T = km4Var;
        un9Var2.setLayoutManager(km4Var);
        this.T.R = true;
        this.a.setAdapter(new b0(this));
        this.a.l(new wj7(this, b));
        this.Y = new v19(this, context);
        udb udbVar = new udb(context);
        this.Z = udbVar;
        udbVar.c();
        if (z) {
            udb udbVar2 = this.Z;
            if (this.l0) {
                tdb tdbVar = udbVar2.a;
                tdbVar.q = true;
                tdbVar.J = false;
                tdbVar.H = true;
                tdbVar.I = true;
                tdbVar.k = cn.M(-14.0f);
                tdb tdbVar2 = this.Z.a;
                tdbVar2.x = (short) 2000;
                tdbVar2.y = (short) 3000;
                tdbVar2.r = (byte) 16;
                tdbVar2.G = false;
                tdbVar2.N = 28;
                tdbVar2.P = i;
            } else {
                tdb tdbVar3 = udbVar2.a;
                tdbVar3.I = true;
                tdbVar3.k = cn.M(28.0f);
                tdb tdbVar4 = this.Z.a;
                tdbVar4.x = (short) 2000;
                tdbVar4.y = (short) 3000;
                tdbVar4.r = (byte) 16;
                tdbVar4.G = false;
                tdbVar4.N = 28;
            }
        }
        this.Y.d.setStarParticlesView(this.Z);
        this.h0.addView(this.Z, eff.c(-2.0f, -1));
        this.h0.addView(this.Y, eff.c(-2.0f, -1));
        this.a.setOnItemClickListener(new cp4(this, (byte) 23));
        this.h0.addView(this.a, eff.d(-1, -1.0f, v28.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.O = new FrameLayout(context);
        r09 r09Var = new r09(getResourceProvider(), context, false);
        this.i0 = r09Var;
        r09Var.Q = true;
        r09Var.setClickable(false);
        r09Var.y.setClickable(false);
        r09Var.setStateListAnimator(null);
        G0(false);
        this.N = new FrameLayout(context);
        this.O.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        this.O.addView(this.i0, eff.c(-1.0f, -1));
        FrameLayout frameLayout = this.O;
        ho0 c = jo0Var.c(frameLayout, null, false);
        c.q(che.j(this.resourceProvider));
        c.s(cn.M(28.0f));
        c.r(cn.M(5.0f));
        frameLayout.setBackground(c);
        slf.b(this.O, 0.02f, 1.5f);
        this.N.addView(this.O, eff.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        qo0 qo0Var = new qo0(jo0Var.c(this.N, null, false));
        qo0Var.b(cn.M(40.0f), false);
        this.z0 = new qo0(jo0Var.c(this.h0, null, false));
        this.N.setBackground(qo0Var);
        if (getUserConfig().o()) {
            this.h0.addView(this.N, eff.e(-1, -2, 80));
        }
        this.fragmentView = this.h0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        dx5 dx5Var = this.parentLayout;
        if (dx5Var == null || !((ActionBarLayout) dx5Var).X0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 27));
        this.actionBar.setForceSkipTouches(true);
        this.h0.addView(this.actionBar, eff.e(-1, -2, 48));
        H0();
        J0();
        this.Y.d.m(200L);
        if (this.t0) {
            cn.h3(new o19(this, b2), 400L);
        }
        i57.e0(this.currentAccount).r1();
        E0(this.m0);
        View view = this.fragmentView;
        dc8 dc8Var = new dc8(this, (byte) 18);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(view, dc8Var);
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.s5;
        int i4 = v28.p5;
        if (i == i3 || i == i4) {
            G0(false);
            this.Y.a();
        }
        if (i == v28.o5 || i == i4) {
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
    public final d04 getEdgeToEdgeSupportMode() {
        return d04.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return jmf.a(new m30(this, (byte) 14), d7c.uk, d7c.vk, d7c.wk, d7c.xk, d7c.yk, d7c.zk, d7c.Ak, d7c.Bk, d7c.Ck, d7c.Ek, d7c.Fk, d7c.Dk, d7c.Ik);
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
        if (getMessagesController().S3()) {
            return false;
        }
        v28.e().b(this, v28.s5);
        v28.e().b(this, v28.o5);
        getNotificationCenter().b(this, v28.p5);
        if (getMediaDataController().H != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().H.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                mk4.I(this.currentAccount).a0(document, getMediaDataController().H, 3, 0);
            }
        }
        if (this.k0) {
            mcc.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.e().n(this, v28.s5);
        v28.e().n(this, v28.o5);
        getNotificationCenter().n(this, v28.p5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        vg4 vg4Var;
        super.onPause();
        v19 v19Var = this.Y;
        if (v19Var != null && (vg4Var = v19Var.d) != null) {
            vg4Var.setDialogVisible(true);
        }
        udb udbVar = this.Z;
        if (udbVar != null) {
            udbVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        vg4 vg4Var;
        super.onResume();
        v19 v19Var = this.Y;
        if (v19Var != null && (vg4Var = v19Var.d) != null) {
            vg4Var.setPaused(false);
            this.Y.d.setDialogVisible(false);
        }
        this.Z.setPaused(false);
        setBulletinDelegate(new k00(this, (byte) 18));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(d7c.b5);
        Drawable drawable = this.M;
        if (drawable != null && (drawable != this.G0 || themedColor != this.H0)) {
            this.G0 = drawable;
            this.H0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            udb udbVar = this.Z;
            if (udbVar == null || udbVar.a == null || this.h0 == null) {
                return;
            }
            H0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        Dialog showDialog = super.showDialog(dialog);
        I0(showDialog != null);
        return showDialog;
    }

    public final void v0() {
        ox3 ox3Var;
        if (Build.VERSION.SDK_INT < 31 || (ox3Var = this.A0) == null) {
            return;
        }
        this.F0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.s0.d) - cn.M(132.0f), this.fragmentView.getMeasuredWidth(), cn.M(48.0f) + this.fragmentView.getMeasuredHeight());
        ox3Var.g(1, this.E0);
        ox3Var.e(this.D0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}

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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class PremiumPreviewFragment extends org.telegram.ui.ActionBar.e implements ax7 {
    public final ju3 A0;
    public final kn0 B0;
    public final kn0 C0;
    public cd0 D0;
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
    public ev8 P;
    public kw8 Q;
    public int R;
    public int S;
    public ni4 T;
    public final Paint U;
    public LinearGradient V;
    public final Matrix W;
    public final Paint X;
    public yv8 Y;
    public c5b Z;
    public ch9 a;
    public boolean a0;
    public final ArrayList b;
    public int b0;
    public final ArrayList c;
    public int c0;
    public final ArrayList d;
    public boolean d0;
    public int e;
    public boolean e0;
    public aw8 f;
    public float f0;
    public int g0;
    public int h;
    public rv8 h0;
    public uu8 i0;
    public float j0;
    public final boolean k0;
    public final boolean l0;
    public final String m0;
    public boolean n;
    public boolean n0;
    public final Bitmap o0;
    public final Canvas p0;
    public final gv8 q0;
    public int r;
    public final gv8 r0;
    public int s;
    public ex5 s0;
    int showAdsRow;
    public boolean t0;
    public float u0;
    public zc4 v0;
    public int w;
    public int w0;
    public int x;
    public int x0;
    public int y;
    public uv8 y0;
    public rn0 z0;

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
        this.q0 = new gv8(yle.yk, yle.zk, yle.Ak, yle.Bk, null);
        this.s0 = ex5.e;
        gv8 gv8Var = new gv8(yle.uk, yle.vk, -1, -1, null);
        this.r0 = gv8Var;
        gv8Var.m = true;
        gv8Var.o = 0.0f;
        gv8Var.p = 0.0f;
        gv8Var.q = 1.0f;
        gv8Var.b = 0.0f;
        gv8Var.c = 0.0f;
        ArrayList arrayList = new ArrayList();
        this.E0 = arrayList;
        RectF rectF = new RectF();
        this.F0 = rectF;
        arrayList.add(rectF);
        this.k0 = i;
        if (!yle.I.o() && i == 1) {
            z = true;
        }
        this.l0 = z;
        this.m0 = str;
        kf4 kf4Var = new kf4(this);
        if (Build.VERSION.SDK_INT >= 31) {
            ju3 ju3Var = new ju3(true);
            this.A0 = ju3Var;
            e75 e75Var = new e75(null);
            e75Var.d = ju3Var;
            e75Var.e = -3;
            e75Var.f = kf4Var;
            this.B0 = new kn0(e75Var, e75Var, e75Var);
        } else {
            this.A0 = null;
            this.B0 = new kn0(kf4Var, kf4Var, kf4Var);
        }
        this.C0 = new kn0(kf4Var, kf4Var, kf4Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A0(int i, aw8 aw8Var) {
        String str;
        String e;
        boolean z = z21.a;
        int i2 = 2131743844;
        if (aw8Var != null) {
            if (!z21.b()) {
                aw8Var.a();
                if (aw8Var.g == null) {
                    return fj6.M0(2131748415, null);
                }
            }
            boolean p = t9f.h(i).p();
            int i3 = aw8Var.a.months;
            boolean z2 = i3 > 12 && i3 % 12 == 0;
            boolean z3 = i3 == 12;
            String f = z3 ? aw8Var.f() : aw8Var.e();
            if (p) {
                i2 = z3 ? 2131743222 : 2131743223;
            } else {
                if (z3) {
                    if (mk7.w1(i).r4.m3.f) {
                        f = aw8Var.e();
                    } else {
                        f = aw8Var.d();
                    }
                } else if (!z2) {
                    f = aw8Var.e();
                } else {
                    if (!mk7.w1(i).r4.m3.f) {
                        return fj6.a0(null, null, 2131743845, aw8Var.d(), fj6.G(aw8Var.a.months / 12, "Years", new Object[0]));
                    }
                    f = aw8Var.e();
                }
                i2 = 2131743850;
            }
            return fj6.a0(null, null, i2, f);
        }
        if (z21.b()) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = zz6.e0(i).H;
            if (tL_help_premiumPromo == null) {
                return fj6.M0(2131743849, null);
            }
            ArrayList<vmc> arrayList = tL_help_premiumPromo.period_options;
            int size = arrayList.size();
            int i4 = 0;
            vmc vmcVar = null;
            while (true) {
                if (i4 >= size) {
                    break;
                }
                vmc vmcVar2 = arrayList.get(i4);
                i4++;
                vmc vmcVar3 = vmcVar2;
                int i5 = vmcVar3.months;
                if (i5 == 12) {
                    vmcVar = vmcVar3;
                    break;
                }
                if (vmcVar == null && i5 == 1) {
                    vmcVar = vmcVar3;
                }
            }
            if (vmcVar == null) {
                return fj6.M0(2131743849, null);
            }
            if (vmcVar.months != 12) {
                e = ck0.h().e(vmcVar.amount, vmcVar.currency);
            } else {
                if (!mk7.w1(i).r4.m3.f) {
                    e = ck0.h().e(vmcVar.amount, vmcVar.currency);
                    return fj6.a0(null, null, i2, e);
                }
                e = ck0.h().e(vmcVar.amount / 12, vmcVar.currency);
            }
            i2 = 2131743850;
            return fj6.a0(null, null, i2, e);
        }
        zy8 zy8Var = ck0.l;
        if (zy8Var != null) {
            ArrayList arrayList2 = zy8Var.h;
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = ((yy8) arrayList2.get(0)).b.a;
                int size2 = arrayList3.size();
                int i6 = 0;
                str = null;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    xy8 xy8Var = (xy8) obj;
                    if (xy8Var.d.equals("P1M")) {
                        str = xy8Var.a;
                    } else if (xy8Var.d.equals("P1Y")) {
                        if (mk7.w1(i).r4.m3.f) {
                            ck0.h();
                            str = ck0.f(xy8Var.c, 6, xy8Var.b / 12, false);
                        } else {
                            ck0.h();
                            str = ck0.f(xy8Var.c, 6, xy8Var.b, false);
                        }
                    }
                }
                i2 = 2131743850;
                return str != null ? fj6.M0(2131748415, null) : fj6.a0(null, null, i2, str);
            }
        }
        str = null;
        i2 = 2131743850;
        if (str != null) {
        }
    }

    public static void C0() {
        ayd aydVar = new ayd();
        n4c n4cVar = new n4c();
        n4cVar.time = ConnectionsManager.getInstance(t9f.w0).getCurrentTime();
        n4cVar.type = "premium.promo_screen_accept";
        n4cVar.data = new scc();
        aydVar.events.add(n4cVar);
        ConnectionsManager.getInstance(t9f.w0).sendRequest(aydVar, new bg1((byte) 2));
    }

    public static void D0(int i, int i2) {
        ayd aydVar = new ayd();
        n4c n4cVar = new n4c();
        n4cVar.time = ConnectionsManager.getInstance(i).getCurrentTime();
        n4cVar.type = "premium.promo_screen_tap";
        ucc uccVar = new ucc();
        n4cVar.data = uccVar;
        occ occVar = new occ();
        String x0 = x0(i2);
        if (x0 != null) {
            vcc vccVar = new vcc();
            vccVar.value = x0;
            occVar.value = vccVar;
        } else {
            occVar.value = new scc();
        }
        occVar.key = "item";
        uccVar.value.add(occVar);
        aydVar.events.add(n4cVar);
        ConnectionsManager.getInstance(i).sendRequest(aydVar, new bg1((byte) 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void E0(String str) {
        scc sccVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(t9f.w0);
        ayd aydVar = new ayd();
        n4c n4cVar = new n4c();
        n4cVar.time = connectionsManager.getCurrentTime();
        n4cVar.type = "premium.promo_screen_show";
        ucc uccVar = new ucc();
        n4cVar.data = uccVar;
        occ occVar = new occ();
        if (str != null) {
            vcc vccVar = new vcc();
            vccVar.value = str;
            sccVar = vccVar;
        } else {
            sccVar = new scc();
        }
        occVar.key = "source";
        occVar.value = sccVar;
        uccVar.value.add(occVar);
        aydVar.events.add(n4cVar);
        connectionsManager.sendRequest(aydVar, new bg1((byte) 2));
    }

    public static void w0(org.telegram.ui.ActionBar.e eVar, aw8 aw8Var, String str, nlg nlgVar) {
        vmc vmcVar;
        String str2;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        boolean z = z21.a;
        int currentAccount = eVar == null ? t9f.w0 : eVar.getCurrentAccount();
        if (mk7.w1(currentAccount).B2()) {
            csg.b(currentAccount);
            return;
        }
        if (aw8Var == null && (tL_help_premiumPromo = zz6.e0(currentAccount).H) != null) {
            ArrayList<vmc> arrayList = tL_help_premiumPromo.period_options;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                vmc vmcVar2 = arrayList.get(i);
                i++;
                vmc vmcVar3 = vmcVar2;
                int i2 = vmcVar3.months;
                if (i2 == 1) {
                    aw8Var = new aw8(vmcVar3);
                } else if (i2 == 12) {
                    aw8Var = new aw8(vmcVar3);
                    break;
                }
            }
        }
        aw8 aw8Var2 = aw8Var;
        C0();
        if (!z21.b()) {
            zy8 zy8Var = ck0.l;
            if (zy8Var == null || zy8Var.h.isEmpty()) {
                return;
            }
            if (aw8Var2.f == null) {
                aw8Var2.f = ck0.l;
            }
            aw8Var2.a();
            if (aw8Var2.g == null) {
                return;
            }
            ck0.h().p("subs", new no((Object) eVar, currentAccount, (Object) nlgVar, (Object) aw8Var2, (byte) 8));
            return;
        }
        Activity parentActivity = eVar != null ? eVar.getParentActivity() : LaunchActivity.N1;
        if (parentActivity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) parentActivity;
            if (aw8Var2 != null && (vmcVar = aw8Var2.a) != null && (str2 = vmcVar.bot_url) != null) {
                Uri parse = Uri.parse(str2);
                if (parse.getHost().equals("t.me") && !parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                    launchActivity.a1 = true;
                }
                f21.u(launchActivity, aw8Var2.a.bot_url);
                return;
            }
            mk7 w1 = mk7.w1(currentAccount);
            if (TextUtils.isEmpty((String) w1.r4.W0.g)) {
                if (TextUtils.isEmpty((String) w1.r4.Y0.g)) {
                    return;
                }
                launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/$" + ((String) w1.r4.Y0.g))), null);
                return;
            }
            launchActivity.a1 = true;
            launchActivity.g0(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/" + ((String) w1.r4.W0.g) + "?start=" + str)), null);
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
            case ex7.S /* 30 */:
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
        mk7 w1 = mk7.w1(i);
        SparseIntArray sparseIntArray = w1.K0;
        if (z) {
            arrayList.add(new zv8(12, R.drawable.filled_premium_status2, fj6.M0(2131746549, null), fj6.M0(2131746548, null)));
            arrayList.add(new zv8(35, R.drawable.premium_tags, fj6.M0(2131746535, null), fj6.M0(2131746534, null)));
            arrayList.add(new zv8(14, R.drawable.filled_premium_camera, fj6.M0(2131746547, null), fj6.M0(2131746546, null)));
        } else {
            arrayList.add(new zv8(29, R.drawable.filled_location, fj6.M0(2131746586, null), fj6.M0(2131746585, null)));
            arrayList.add(new zv8(30, R.drawable.filled_premium_hours, fj6.M0(2131746584, null), fj6.M0(2131746583, null)));
            arrayList.add(new zv8(31, R.drawable.filled_open_message, fj6.M0(2131746582, null), fj6.M0(2131746581, null)));
            arrayList.add(new zv8(32, R.drawable.premium_status, fj6.M0(2131746590, null), fj6.M0(2131746589, null)));
            arrayList.add(new zv8(33, R.drawable.filled_premium_away, fj6.M0(2131746597, null), fj6.M0(2131746596, null)));
            arrayList.add(new zv8(34, R.drawable.filled_premium_bots, fj6.M0(2131746592, null), fj6.M0(2131746591, null)));
            arrayList.add(new zv8(37, R.drawable.filled_premium_chatlink, fj6.M0(2131746595, null), fj6.M0(2131746594, null)));
            arrayList.add(new zv8(36, R.drawable.filled_premium_intro, fj6.M0(2131746588, null), fj6.M0(2131746587, null)));
        }
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((zv8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z2 = z21.a;
                }
            }
        }
        Collections.sort(arrayList, new fg7(w1, (byte) 3));
    }

    public static void z0(int i, ArrayList arrayList) {
        mk7 w1 = mk7.w1(i);
        String M0 = fj6.M0(2131746531, null);
        ss ssVar = w1.r4;
        byte b = 4;
        arrayList.add(new zv8(0, R.drawable.msg_premium_limits, M0, fj6.a0(null, null, 2131746530, Integer.valueOf(ssVar.E3.f()), Integer.valueOf(ssVar.s1.f()), Integer.valueOf(ssVar.w1.f()), Integer.valueOf(ssVar.x1.f()), 4)));
        arrayList.add(new zv8(14, R.drawable.msg_filled_stories, fj6.M0(2131746507, null), fj6.a0(null, null, 2131746506, new Object[0])));
        arrayList.add(new zv8(1, R.drawable.msg_premium_uploads, fj6.M0(2131746497, null), fj6.M0(2131746496, null)));
        arrayList.add(new zv8(2, R.drawable.msg_premium_speed, fj6.M0(2131746545, null), fj6.M0(2131746544, null)));
        arrayList.add(new zv8(8, R.drawable.msg_premium_voice, fj6.M0(2131746495, null), fj6.M0(2131746494, null)));
        arrayList.add(new zv8(3, R.drawable.msg_premium_ads, fj6.M0(2131746525, null), fj6.M0(2131746524, null)));
        arrayList.add(new zv8(4, R.drawable.msg_premium_reactions, fj6.M0(2131746515, null), fj6.M0(2131746514, null)));
        arrayList.add(new zv8(5, R.drawable.msg_premium_stickers, fj6.M0(2131746509, null), fj6.M0(2131746508, null)));
        arrayList.add(new zv8(11, R.drawable.msg_premium_emoji, fj6.M0(2131746540, null), fj6.M0(2131746539, null)));
        arrayList.add(new zv8(9, R.drawable.menu_premium_tools, fj6.M0(2131746558, null), fj6.M0(2131746557, null)));
        arrayList.add(new zv8(6, R.drawable.msg_premium_badge, fj6.M0(2131746520, null), fj6.M0(2131746519, null)));
        arrayList.add(new zv8(27, R.drawable.filled_messages_paid, fj6.M0(2131746522, null), fj6.M0(2131746521, null)));
        arrayList.add(new zv8(7, R.drawable.msg_premium_avatar, fj6.M0(2131746555, null), fj6.M0(2131746554, null)));
        arrayList.add(new zv8(24, R.drawable.premium_tags, fj6.M0(2131746504, null), fj6.M0(2131746502, null)));
        arrayList.add(new zv8(10, R.drawable.msg_premium_icons, fj6.M0(2131746553, null), fj6.M0(2131746552, null)));
        arrayList.add(new zv8(12, R.drawable.premium_status, fj6.M0(2131746537, null), fj6.M0(2131746536, null)));
        arrayList.add(new zv8(13, R.drawable.msg_premium_translate, fj6.M0(2131746499, null), fj6.M0(2131746498, null)));
        arrayList.add(new zv8(22, R.drawable.premium_wallpaper, fj6.M0(2131746492, null), fj6.M0(2131746491, null)));
        arrayList.add(new zv8(23, R.drawable.premium_colors, fj6.M0(2131746518, null), fj6.M0(2131746517, null)));
        arrayList.add(new zv8(26, R.drawable.menu_premium_seen, fj6.M0(2131746533, null), fj6.M0(2131746532, null)));
        arrayList.add(new zv8(28, R.drawable.filled_premium_business, fj6.M0(2131743667, null), fj6.M0(2131746550, null)));
        arrayList.add(new zv8(38, R.drawable.menu_premium_effects, fj6.M0(2131746542, null), fj6.M0(2131746541, null)));
        arrayList.add(new zv8(39, R.drawable.msg_premium_icons, fj6.M0(2131746501, null), fj6.M0(2131746500, null)));
        arrayList.add(new zv8(41, R.drawable.filled_sharing_off2_24, fj6.M0(2131746511, null), fj6.M0(2131746510, null)));
        arrayList.add(new zv8(42, R.drawable.premium_ai_editor, fj6.M0(2131746560, null), fj6.M0(2131746559, null)));
        arrayList.add(new zv8(43, R.drawable.premium_rich_editor, fj6.M0(2131746513, null), fj6.M0(2131746512, null)));
        SparseIntArray sparseIntArray = w1.J0;
        if (sparseIntArray.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (sparseIntArray.get(((zv8) arrayList.get(i2)).a, -1) == -1) {
                    boolean z = z21.a;
                }
            }
        }
        Collections.sort(arrayList, new fg7(w1, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(int i, View view) {
        aw8 aw8Var;
        an anVar;
        ev8 ev8Var;
        int i2;
        int i3;
        if (getUserConfig().o()) {
            if (i == this.showAdsRow) {
                l2d c2 = getMessagesController().c2(getUserConfig().e());
                if (c2 != null) {
                    pie pieVar = (pie) view;
                    pieVar.setChecked(!pieVar.d());
                    c2.sponsored_enabled = pieVar.d();
                    ppd ppdVar = new ppd();
                    ppdVar.enabled = c2.sponsored_enabled;
                    getConnectionsManager().sendRequest(ppdVar, new yj5(this, (byte) 17));
                    getMessagesStorage().r2(c2, false);
                    return;
                }
                return;
            }
            if (view instanceof ev8) {
                ev8 ev8Var2 = (ev8) view;
                boolean z = this.k0;
                if (!z || !getUserConfig().p()) {
                    D0(this.currentAccount, ev8Var2.f.a);
                    int i4 = this.e;
                    if (i4 >= 0) {
                        ArrayList arrayList = this.d;
                        if (i4 < arrayList.size()) {
                            aw8Var = (aw8) arrayList.get(this.e);
                            showDialog(new dv8(this, getParentActivity(), this.currentAccount, z ? (byte) 1 : (byte) 0, ev8Var2.f.a, false, aw8Var));
                            return;
                        }
                    }
                    aw8Var = null;
                    showDialog(new dv8(this, getParentActivity(), this.currentAccount, z ? (byte) 1 : (byte) 0, ev8Var2.f.a, false, aw8Var));
                    return;
                }
                byte b = ev8Var2.f.a;
                if (b == 29) {
                    presentFragment(new kk6());
                    return;
                }
                if (b == 32) {
                    presentFragment(new md5());
                    return;
                }
                if (b == 33) {
                    cf0 cf0Var = new cf0(null);
                    cf0Var.f = -4;
                    presentFragment(cf0Var);
                    return;
                }
                if (b == 30) {
                    presentFragment(new h48());
                    return;
                }
                if (b == 34) {
                    presentFragment(new ii2());
                    return;
                }
                if (b == 31) {
                    presentFragment(new fb9());
                    return;
                }
                if (b == 14) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", t9f.h(this.currentAccount).e());
                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    presentFragment(new gu6(bundle, null));
                    return;
                }
                if (b != 12) {
                    if (b == 35) {
                        FiltersSetupActivity filtersSetupActivity = new FiltersSetupActivity();
                        filtersSetupActivity.f = true;
                        presentFragment(filtersSetupActivity);
                        return;
                    } else if (b == 36) {
                        presentFragment(new y51());
                        return;
                    } else {
                        if (b == 37) {
                            presentFragment(new f61(r10));
                            return;
                        }
                        return;
                    }
                }
                Long h = faf.h(getUserConfig().f());
                fh7 fh7Var = new fh7(this, ev8Var2, (byte) 10);
                if (this.y0 == null) {
                    hba[] hbaVarArr = new hba[1];
                    boolean z2 = ((float) (ev8Var2.getHeight() + ev8Var2.getTop())) > ((float) this.a.getMeasuredHeight()) / 2.0f;
                    float M = nm.M(330.0f);
                    Point point = nm.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(nm.M(324.0f), point.x * 0.95f);
                    an anVar2 = ev8Var2.h;
                    if (anVar2 != null) {
                        Drawable[] drawableArr = anVar2.f;
                        Drawable drawable = drawableArr[1];
                        if (drawable != null) {
                            if (drawable instanceof cn) {
                                ((cn) drawable).n(anVar2);
                            }
                            drawableArr[1] = null;
                        }
                        an anVar3 = ev8Var2.h;
                        if (anVar3 != null) {
                            anVar3.f();
                            ev8Var2.c();
                            Rect rect = nm.Q;
                            rect.set(ev8Var2.h.getBounds());
                            int M2 = z2 ? (nm.M(12.0f) + (-rect.centerY())) - min : (-(ev8Var2.getHeight() - rect.centerY())) - nm.M(16.0f);
                            i3 = rect.centerX() - (point.x - min2);
                            anVar = anVar3;
                            i2 = M2;
                        } else {
                            anVar = anVar3;
                            i2 = 0;
                            i3 = 0;
                        }
                        ev8Var = ev8Var2;
                    } else {
                        anVar = null;
                        ev8Var = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    int i5 = i2;
                    tv8 tv8Var = new tv8(this, this, getParentActivity(), Integer.valueOf(i3), z2 ? 12 : 0, getResourceProvider(), z2 ? 24 : 16, fh7Var, hbaVarArr);
                    tv8Var.k1 = true;
                    tv8Var.setSelected(h);
                    tv8Var.setSaveState(3);
                    tv8Var.x(anVar, ev8Var);
                    uv8 uv8Var = new uv8(this, tv8Var);
                    this.y0 = uv8Var;
                    hbaVarArr[0] = uv8Var;
                    uv8Var.showAsDropDown(ev8Var2, 0, i5, 53);
                    hbaVarArr[0].a();
                }
            }
        }
    }

    public final void F0() {
        yv8 yv8Var;
        if (this.h0.getMeasuredWidth() == 0 || this.h0.getMeasuredHeight() == 0 || (yv8Var = this.Y) == null || yv8Var.d == null) {
            return;
        }
        if (!this.l0) {
            int measuredWidth = this.h0.getMeasuredWidth();
            int measuredHeight = this.h0.getMeasuredHeight();
            gv8 gv8Var = this.q0;
            gv8Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.p0;
            canvas.save();
            canvas.scale(100.0f / this.h0.getMeasuredWidth(), 100.0f / this.h0.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.h0.getMeasuredWidth(), this.h0.getMeasuredHeight(), gv8Var.f);
            canvas.restore();
            this.Y.d.setBackgroundBitmap(this.o0);
            return;
        }
        int f = so2.f(0.5f, getThemedColor(yle.vk), getThemedColor(yle.b5));
        zc4 zc4Var = this.v0;
        zc4 zc4Var2 = this.Y.d;
        if (zc4Var == zc4Var2 && this.w0 == f) {
            return;
        }
        this.v0 = zc4Var2;
        this.w0 = f;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawColor(f);
        this.Y.d.setBackgroundBitmap(createBitmap);
    }

    public final void G0(boolean z) {
        if (this.i0 != null) {
            boolean p = getUserConfig().p();
            ArrayList arrayList = this.d;
            if (!p || this.f == null || this.e >= arrayList.size() || ((aw8) arrayList.get(this.e)).a.months >= this.f.a.months) {
                if (fj6.a0) {
                    z = false;
                }
                if (!z21.b() && (!ck0.h().j() || arrayList.isEmpty() || this.e >= arrayList.size() || ((aw8) arrayList.get(this.e)).f == null)) {
                    this.i0.b(fj6.M0(2131748415, null), null, z);
                    this.O.setOnClickListener(new z20((byte) 1));
                    this.i0.setFlickerDisabled(true);
                } else {
                    if (arrayList.isEmpty() || this.e >= arrayList.size()) {
                        return;
                    }
                    this.i0.b(A0(this.currentAccount, (aw8) arrayList.get(this.e)), null, z);
                    this.O.setOnClickListener(new xs8(this, (byte) 2));
                    this.i0.setFlickerDisabled(false);
                }
            }
        }
    }

    public final void H0() {
        by4 by4Var;
        if (this.Y == null || this.actionBar == null) {
            return;
        }
        boolean z = this.l0;
        int v0 = yle.v0(null, z ? yle.A6 : yle.Ck, false);
        if (v0 != this.x0) {
            this.x0 = v0;
            this.actionBar.M(v0, true);
            this.actionBar.M(v0, false);
        }
        int i = yle.Ck;
        int p = so2.p(yle.v0(null, i, false), 60);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar.t0 != p) {
            aVar.L(p, false);
        }
        this.Z.a.g();
        yv8 yv8Var = this.Y;
        if (yv8Var != null) {
            yv8Var.a.setTextColor(yle.v0(null, z ? yle.A6 : i, false));
            TextView textView = this.Y.b;
            if (z) {
                i = yle.A6;
            }
            textView.setTextColor(yle.v0(null, i, false));
            zc4 zc4Var = this.Y.d;
            if (zc4Var != null && (by4Var = zc4Var.b) != null) {
                if (z) {
                    by4Var.z = yle.Gk;
                    by4Var.A = yle.Hk;
                }
                by4Var.b();
            }
        }
        F0();
    }

    public final void I0(boolean z) {
        zc4 zc4Var;
        if (z != this.d0) {
            this.d0 = z;
            yv8 yv8Var = this.Y;
            if (yv8Var != null && (zc4Var = yv8Var.d) != null) {
                zc4Var.setDialogVisible(z);
            }
            this.Z.setPaused(z);
            this.h0.invalidate();
        }
    }

    public final void J0() {
        aw8 aw8Var;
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
        nm.Y3(this.N, (getUserConfig().p() && ((aw8Var = this.f) == null || aw8Var.a.months >= ((aw8) this.d.get(this.e)).a.months || this.t0)) ? false : true, 1.0f, true, false);
        int M = this.N.getVisibility() == 0 ? nm.M(64.0f) : 0;
        ni4 ni4Var = this.T;
        ni4Var.M = (this.b0 + M) - nm.M(16.0f);
        ni4Var.o1();
        this.T.S = M;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        zc4 zc4Var;
        yv8 yv8Var = this.Y;
        return yv8Var == null || (zc4Var = yv8Var.d) == null || !zc4Var.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.D0 = new cd0(this, (byte) 7);
        byte b = 1;
        this.hasOwnBackground = true;
        byte b2 = 0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        Paint paint = this.U;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.STROKE);
        int v0 = yle.v0(null, yle.xk, false);
        int v02 = yle.v0(null, yle.wk, false);
        int i = yle.vk;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 100.0f, new int[]{v0, v02, yle.v0(null, i, false), yle.v0(null, yle.uk, false), yle.v0(null, yle.tk, false)}, new float[]{0.0f, 0.32f, 0.5f, 0.7f, 1.0f}, tileMode);
        this.V = linearGradient2;
        linearGradient2.setLocalMatrix(this.W);
        this.X.setShader(this.V);
        this.P = new ev8(context, null);
        this.Q = new kw8(context);
        ArrayList arrayList = this.b;
        arrayList.clear();
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        int i2 = this.currentAccount;
        boolean z = this.k0;
        if (z) {
            y0(i2, arrayList, false);
            y0(this.currentAccount, arrayList2, true);
            jb9.f(this.currentAccount).h();
            if (getUserConfig().p()) {
                yac yacVar = new yac();
                yacVar.short_name = "RestrictedEmoji";
                zz6.e0(this.currentAccount).o0(yacVar, false);
                q51.a(this.currentAccount).c(null);
                if (getMessagesController().R0.isEmpty()) {
                    getMessagesController().o3();
                }
                j61 d = j61.d(this.currentAccount);
                if (!d.d) {
                    d.e(true, false);
                }
            }
        } else {
            z0(i2, arrayList);
        }
        Rect rect = new Rect();
        Drawable e = h50.e(context, R.drawable.sheet_shadow_round);
        this.M = e;
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(yle.b5), PorterDuff.Mode.MULTIPLY));
        this.M.getPadding(rect);
        this.b0 = nm.m;
        this.h0 = new rv8(this, context);
        tjf tjfVar = new tjf(this.h0);
        rv8 rv8Var = this.h0;
        kn0 kn0Var = this.B0;
        kn0Var.h = tjfVar;
        kn0Var.i = rv8Var;
        tjf tjfVar2 = new tjf(this.h0);
        rv8 rv8Var2 = this.h0;
        kn0 kn0Var2 = this.C0;
        kn0Var2.h = tjfVar2;
        kn0Var2.i = rv8Var2;
        ch9 ch9Var = new ch9(context, null);
        this.a = ch9Var;
        ch9Var.setClipToOutline(true);
        byte b3 = 8;
        this.a.setOutlineProvider(new cn0(this, b3));
        this.a.J0(new qv8(this, b2));
        this.a.setCaptureSectionsDecoratorAllowed(true);
        this.a.setLegacySections(true);
        this.a.setSections(true);
        this.a.setClipToPadding(false);
        ch9 ch9Var2 = this.a;
        ni4 ni4Var = new ni4((nm.M(68.0f) + this.b0) - nm.M(16.0f), this.a);
        this.T = ni4Var;
        ch9Var2.setLayoutManager(ni4Var);
        this.T.R = true;
        this.a.setAdapter(new y(this));
        this.a.l(new xd7(this, b3));
        this.Y = new yv8(this, context);
        c5b c5bVar = new c5b(context);
        this.Z = c5bVar;
        c5bVar.c();
        if (z) {
            c5b c5bVar2 = this.Z;
            if (this.l0) {
                b5b b5bVar = c5bVar2.a;
                b5bVar.q = true;
                b5bVar.J = false;
                b5bVar.H = true;
                b5bVar.I = true;
                b5bVar.k = nm.M(-14.0f);
                b5b b5bVar2 = this.Z.a;
                b5bVar2.x = (short) 2000;
                b5bVar2.y = (short) 3000;
                b5bVar2.r = (byte) 16;
                b5bVar2.G = false;
                b5bVar2.N = 28;
                b5bVar2.P = i;
            } else {
                b5b b5bVar3 = c5bVar2.a;
                b5bVar3.I = true;
                b5bVar3.k = nm.M(28.0f);
                b5b b5bVar4 = this.Z.a;
                b5bVar4.x = (short) 2000;
                b5bVar4.y = (short) 3000;
                b5bVar4.r = (byte) 16;
                b5bVar4.G = false;
                b5bVar4.N = 28;
            }
        }
        this.Y.d.setStarParticlesView(this.Z);
        this.h0.addView(this.Z, euh.c(-2.0f, -1));
        this.h0.addView(this.Y, euh.c(-2.0f, -1));
        this.a.setOnItemClickListener(new el4(this, (byte) 23));
        this.h0.addView(this.a, euh.d(-1, -1.0f, ex7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.O = new FrameLayout(context);
        uu8 uu8Var = new uu8(getResourceProvider(), context, false);
        this.i0 = uu8Var;
        uu8Var.Q = true;
        uu8Var.setClickable(false);
        uu8Var.y.setClickable(false);
        uu8Var.setStateListAnimator(null);
        G0(false);
        this.N = new FrameLayout(context);
        this.O.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.O.addView(this.i0, euh.c(-1.0f, -1));
        FrameLayout frameLayout = this.O;
        in0 c = kn0Var.c(frameLayout, null, false);
        c.q(awg.j(this.resourceProvider));
        c.s(nm.M(28.0f));
        c.r(nm.M(5.0f));
        frameLayout.setBackground(c);
        u0i.b(this.O, 0.02f, 1.5f);
        this.N.addView(this.O, euh.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rn0 rn0Var = new rn0(kn0Var.c(this.N, null, false));
        rn0Var.b(nm.M(40.0f), false);
        this.z0 = new rn0(kn0Var.c(this.h0, null, false));
        this.N.setBackground(rn0Var);
        if (getUserConfig().o()) {
            this.h0.addView(this.N, euh.e(-1, -2, 80));
        }
        this.fragmentView = this.h0;
        this.actionBar.setBackground(null);
        this.actionBar.setCastShadows(false);
        lr5 lr5Var = this.parentLayout;
        if (lr5Var == null || !((ActionBarLayout) lr5Var).X0) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new sv8(this, b2));
        this.actionBar.setForceSkipTouches(true);
        this.h0.addView(this.actionBar, euh.e(-1, -2, 48));
        H0();
        J0();
        this.Y.d.m(200L);
        if (this.t0) {
            nm.i3(new qv8(this, b), 400L);
        }
        zz6.e0(this.currentAccount).r1();
        E0(this.m0);
        View view = this.fragmentView;
        c18 c18Var = new c18(this, (byte) 22);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(view, c18Var);
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.s5;
        int i4 = ex7.p5;
        if (i == i3 || i == i4) {
            G0(false);
            this.Y.a();
        }
        if (i == ex7.o5 || i == i4) {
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
    public final zw3 getEdgeToEdgeSupportMode() {
        return zw3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return i1i.a(new v20(this, (byte) 14), yle.uk, yle.vk, yle.wk, yle.xk, yle.yk, yle.zk, yle.Ak, yle.Bk, yle.Ck, yle.Ek, yle.Fk, yle.Dk, yle.Ik);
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
        if (getMessagesController().R3()) {
            return false;
        }
        ex7.e().b(this, ex7.s5);
        ex7.e().b(this, ex7.o5);
        getNotificationCenter().b(this, ex7.p5);
        if (getMediaDataController().H != null) {
            ArrayList<TLRPC.Document> arrayList = getMediaDataController().H.videos;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Document document = arrayList.get(i);
                i++;
                pg4.I(this.currentAccount).a0(document, getMediaDataController().H, 3, 0);
            }
        }
        if (this.k0) {
            dre.b(this.currentAccount).g();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.e().n(this, ex7.s5);
        ex7.e().n(this, ex7.o5);
        getNotificationCenter().n(this, ex7.p5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        zc4 zc4Var;
        super.onPause();
        yv8 yv8Var = this.Y;
        if (yv8Var != null && (zc4Var = yv8Var.d) != null) {
            zc4Var.setDialogVisible(true);
        }
        c5b c5bVar = this.Z;
        if (c5bVar != null) {
            c5bVar.setPaused(true);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        zc4 zc4Var;
        super.onResume();
        yv8 yv8Var = this.Y;
        if (yv8Var != null && (zc4Var = yv8Var.d) != null) {
            zc4Var.setPaused(false);
            this.Y.d.setDialogVisible(false);
        }
        this.Z.setPaused(false);
        setBulletinDelegate(new tz(this, (byte) 18));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        int themedColor = getThemedColor(yle.b5);
        Drawable drawable = this.M;
        if (drawable != null && (drawable != this.G0 || themedColor != this.H0)) {
            this.G0 = drawable;
            this.H0 = themedColor;
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        try {
            c5b c5bVar = this.Z;
            if (c5bVar == null || c5bVar.a == null || this.h0 == null) {
                return;
            }
            H0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        Dialog showDialog = super.showDialog(dialog);
        I0(showDialog != null);
        return showDialog;
    }

    public final void v0() {
        ju3 ju3Var;
        if (Build.VERSION.SDK_INT < 31 || (ju3Var = this.A0) == null) {
            return;
        }
        this.F0.set(0.0f, (this.fragmentView.getMeasuredHeight() - this.s0.d) - nm.M(132.0f), this.fragmentView.getMeasuredWidth(), nm.M(48.0f) + this.fragmentView.getMeasuredHeight());
        ju3Var.g(1, this.E0);
        ju3Var.e(this.D0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    public PremiumPreviewFragment() {
        this(0, "link");
    }
}

// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.time.LocalDate;
import j$.time.Period;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e99 extends to9 {
    public final Context c;
    public final HashMap d = new HashMap();
    public final /* synthetic */ ProfileActivity e;

    public e99(ProfileActivity profileActivity, Context context) {
        this.e = profileActivity;
        this.c = context;
    }

    @Override // zo9
    public final void A(vp9 vp9Var) {
        int b = vp9Var.b();
        ProfileActivity profileActivity = this.e;
        if (b == profileActivity.S2) {
            profileActivity.Q2 = null;
        }
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        ProfileActivity profileActivity = this.e;
        if (profileActivity.j3 != -1) {
            int b = vp9Var.b();
            if (b != profileActivity.j3 && b != profileActivity.X2 && b != profileActivity.l3 && b != profileActivity.k3 && b != profileActivity.Z2 && b != profileActivity.a3 && b != profileActivity.D3 && b != profileActivity.m3 && b != profileActivity.n3 && b != profileActivity.u3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.q3 && b != profileActivity.v3 && b != profileActivity.w3 && b != profileActivity.z3 && b != profileActivity.A3 && b != profileActivity.B3 && b != profileActivity.C3 && b != profileActivity.S2 && b != profileActivity.g4 && b != profileActivity.i4 && b != profileActivity.m4 && b != profileActivity.l4 && b != profileActivity.p3 && b != profileActivity.Y2 && b != profileActivity.U2 && b != profileActivity.j4 && b != profileActivity.k4 && b != profileActivity.w4) {
                return false;
            }
        } else {
            View view = vp9Var.a;
            if (view instanceof ewc) {
                Object currentObject = ((ewc) view).getCurrentObject();
                if ((currentObject instanceof TLRPC.User) && uwc.D((TLRPC.User) currentObject)) {
                    return false;
                }
            }
            int i = vp9Var.f;
            if (i == 1 || i == 5 || i == 7 || i == 11 || i == 31 || i == 28 || i == 12 || i == 13 || i == 9 || i == 10 || i == 25 || i == 34 || i == 32) {
                return false;
            }
        }
        return true;
    }

    public final CharSequence E(String str, ArrayList arrayList, String str2) {
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            int i = 0;
            while (i < arrayList2.size()) {
                if (!((TLRPC.TL_username) arrayList2.get(i)).active || (str != null && str.equals(((TLRPC.TL_username) arrayList2.get(i)).username))) {
                    arrayList2.remove(i);
                    i--;
                }
                i++;
            }
            if (arrayList2.size() > 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList2.get(i2);
                    SpannableString spannableString = new SpannableString(y50.i("@", tL_username.username));
                    HashMap hashMap = this.d;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                    if (clickableSpan == null) {
                        w89 w89Var = new w89(this, tL_username, tL_username.username);
                        hashMap.put(tL_username, w89Var);
                        clickableSpan = w89Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new fx4(l8c.Rc, this.e.D0), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = xo6.M0(2131743114, null);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf("%1$s");
                if (indexOf >= 0) {
                    spannableStringBuilder2.replace(indexOf, indexOf + 4, (CharSequence) spannableStringBuilder);
                }
                return spannableStringBuilder2;
            }
        }
        return str2;
    }

    @Override // zo9
    public final int b() {
        return this.e.R2;
    }

    @Override // zo9
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        ProfileActivity profileActivity = this.e;
        if (i == profileActivity.H3 || i == profileActivity.E4 || i == profileActivity.i3 || i == profileActivity.W2 || i == profileActivity.t3 || i == profileActivity.y3 || i == profileActivity.y4) {
            return 1;
        }
        if (i == profileActivity.K3 || i == profileActivity.M3 || i == profileActivity.X2 || i == profileActivity.Y2) {
            return 2;
        }
        if (i == profileActivity.P3 || i == profileActivity.Z2) {
            return 19;
        }
        if (i == profileActivity.L3) {
            return 30;
        }
        if (i == profileActivity.N3 || i == profileActivity.O3 || i == profileActivity.a3) {
            return 3;
        }
        if (i == profileActivity.B4 || i == profileActivity.C4 || i == profileActivity.Z3 || i == profileActivity.b4 || i == profileActivity.a4 || i == profileActivity.I4 || i == profileActivity.J4 || i == profileActivity.K4 || i == profileActivity.L4 || i == profileActivity.R4 || i == profileActivity.H4 || i == profileActivity.X4 || i == profileActivity.W4 || i == profileActivity.Y3 || i == profileActivity.j3 || i == profileActivity.l3 || i == profileActivity.k3 || i == profileActivity.m3 || i == profileActivity.n3 || i == profileActivity.u3 || i == profileActivity.r3 || i == profileActivity.o3 || i == profileActivity.q3 || i == profileActivity.v3 || i == profileActivity.w3 || i == profileActivity.z3 || i == profileActivity.A3 || i == profileActivity.B3 || i == profileActivity.C3 || i == profileActivity.S2 || i == profileActivity.g4 || i == profileActivity.e4 || i == profileActivity.d4 || i == profileActivity.p3 || i == profileActivity.m4 || i == profileActivity.l4 || i == profileActivity.M4 || i == profileActivity.N4 || i == profileActivity.O4) {
            return 4;
        }
        i2 = profileActivity.botPermissionLocation;
        if (i == i2) {
            return 4;
        }
        i3 = profileActivity.botPermissionBiometry;
        if (i == i3) {
            return 4;
        }
        i4 = profileActivity.botPermissionEmojiStatus;
        if (i == i4 || i == profileActivity.k4) {
            return 4;
        }
        if (i == profileActivity.Q3) {
            return 5;
        }
        if (i == profileActivity.R3) {
            return 6;
        }
        if (i == profileActivity.U3) {
            return 20;
        }
        if (i == profileActivity.Y4 || i == profileActivity.S4 || i == profileActivity.x4 || i == profileActivity.D4 || i == profileActivity.h3 || i == profileActivity.s3 || i == profileActivity.x3 || i == profileActivity.T2 || i == profileActivity.f3 || i == profileActivity.b3 || i == profileActivity.n4 || i == profileActivity.c4 || i == profileActivity.f4 || i == profileActivity.V2 || i == profileActivity.d3 || i == profileActivity.Q4 || i == profileActivity.A4 || i == profileActivity.P4 || i == profileActivity.v4) {
            return 7;
        }
        if (i >= profileActivity.F4 && i < profileActivity.G4) {
            return 8;
        }
        if (i == profileActivity.E3) {
            return 11;
        }
        if (i == profileActivity.F3) {
            return 31;
        }
        if (i == profileActivity.G3) {
            return 12;
        }
        if (i == profileActivity.V4) {
            return 13;
        }
        if (i == profileActivity.D3) {
            return 14;
        }
        if (i == profileActivity.g3 || i == profileActivity.e3 || i == profileActivity.c3) {
            return 15;
        }
        if (i == profileActivity.h4) {
            return 17;
        }
        if (i == profileActivity.i4) {
            return 18;
        }
        if (i == profileActivity.j4) {
            return 24;
        }
        if (i == profileActivity.T3) {
            return 21;
        }
        if (i == profileActivity.S3) {
            return 22;
        }
        if (i == profileActivity.U2) {
            return 23;
        }
        if (i == profileActivity.o4) {
            return 25;
        }
        if (i == profileActivity.p4) {
            return 34;
        }
        if (i >= profileActivity.q4 && i < profileActivity.r4) {
            return 35;
        }
        if (i == profileActivity.s4) {
            return 4;
        }
        if (i == profileActivity.V3 || i == profileActivity.X3 || i == profileActivity.t4) {
            return 26;
        }
        if (i == profileActivity.u4) {
            return 32;
        }
        if (i == profileActivity.w4) {
            return 33;
        }
        if (i == profileActivity.W3) {
            return 27;
        }
        return (i == profileActivity.I3 || i == profileActivity.J3) ? 28 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:310:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x1068  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x106c  */
    /* JADX WARN: Removed duplicated region for block: B:763:0x1108  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x111c  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x1145  */
    /* JADX WARN: Removed duplicated region for block: B:807:0x1176  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x110e  */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        int i2;
        String L0;
        CharSequence charSequence;
        String str;
        int i3;
        String str2;
        boolean z;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z2;
        TLRPC.TL_username tL_username;
        String str7;
        int i4;
        CharSequence i0;
        String L02;
        String str8;
        byte b;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z4;
        String L03;
        boolean z5;
        String str9;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        TL_payments.starRefProgram starrefprogram;
        TL_payments.starRefProgram starrefprogram2;
        TL_bots.BotVerification botVerification;
        TLRPC.User a2;
        TL_payments.starRefProgram starrefprogram3;
        TLRPC.User a22;
        int i18;
        int i19;
        ProfileActivity profileActivity = this.e;
        ArrayList arrayList = profileActivity.d5;
        HashSet hashSet = profileActivity.w5;
        int i20 = vp9Var.f;
        View view = vp9Var.a;
        String str10 = "";
        String str11 = null;
        r11 = null;
        String str12 = null;
        TLRPC.ChatParticipant chatParticipant = null;
        final byte b2 = 0;
        switch (i20) {
            case 1:
                xr5 xr5Var = (xr5) view;
                if (i == profileActivity.H3) {
                    if (!hh2.T(profileActivity.I2) || profileActivity.I2.megagroup || profileActivity.O3 == -1) {
                        xr5Var.setText(xo6.L0(2131748836));
                    } else {
                        xr5Var.setText(xo6.L0(2131745787));
                    }
                } else if (i == profileActivity.E4) {
                    xr5Var.setText(xo6.L0(2131752308));
                } else if (i == profileActivity.i3) {
                    xr5Var.setText(xo6.L0(2131745542));
                } else if (i == profileActivity.W2) {
                    xr5Var.setText(xo6.L0(2131754705));
                } else if (i == profileActivity.t3) {
                    xr5Var.setText(xo6.L0(2131745032));
                } else if (i == profileActivity.y3) {
                    xr5Var.setText(xo6.L0(2131745039));
                } else if (i == profileActivity.y4) {
                    xr5Var.setText(xo6.L0(2131752951));
                }
                int themedColor = profileActivity.getThemedColor(l8c.F6);
                RectF rectF = ProfileActivity.o7;
                xr5Var.setTextColor(themedColor);
                break;
            case 2:
            case 19:
            case j38.S /* 30 */:
                m5c m5cVar = (m5c) view;
                if (i == profileActivity.Y2) {
                    TLRPC.UserFull b22 = profileActivity.getMessagesController().b2(profileActivity.h1);
                    if (b22 != null && b22.birthday != null) {
                        boolean d = km0.d(b22);
                        TL_account.TL_birthday tL_birthday = b22.birthday;
                        boolean z12 = (tL_birthday.flags & 1) != 0;
                        int years = z12 ? Period.between(LocalDate.of(tL_birthday.year, tL_birthday.month, tL_birthday.day), LocalDate.now()).getYears() : -1;
                        String k0 = UserInfoActivity.k0(b22.birthday);
                        m5cVar.c(u24.q(z12 ? xo6.G(years, d ? "ProfileBirthdayTodayValueYear" : "ProfileBirthdayValueYear", k0) : xo6.Z(d ? 2131746284 : 2131746281, k0), m5cVar.a, new s89(this, vp9Var, i, b2)), xo6.L0(d ? 2131746285 : 2131746287), (!profileActivity.t1 && profileActivity.S3 == -1 && profileActivity.T3 == -1) ? false : true);
                        if (!profileActivity.v1 && d && !profileActivity.getMessagesController().S3()) {
                            b = 1;
                            z = false;
                            b2 = b;
                        }
                    }
                    b = 0;
                    z = false;
                    b2 = b;
                } else {
                    if (i == profileActivity.K3) {
                        TLRPC.User a23 = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1));
                        if (a23 != null) {
                            if (!TextUtils.isEmpty(profileActivity.r5)) {
                                L02 = xyb.j(new StringBuilder("+"), profileActivity.r5, ao8.g());
                                str8 = profileActivity.r5;
                            } else if (!TextUtils.isEmpty(a23.phone)) {
                                String j = xyb.j(new StringBuilder("+"), a23.phone, ao8.g());
                                str8 = a23.phone;
                                L02 = j;
                            }
                            boolean z13 = str8 == null && str8.matches("888\\d{8}");
                            profileActivity.p5 = z13;
                            m5cVar.c(L02, xo6.L0(!z13 ? 2131754204 : 2131746853), false);
                        }
                        L02 = xo6.L0(2131746856);
                        str8 = null;
                        if (str8 == null) {
                        }
                        profileActivity.p5 = z13;
                        m5cVar.c(L02, xo6.L0(!z13 ? 2131754204 : 2131746853), false);
                    } else if (i == profileActivity.L3) {
                        TLRPC.UserFull b23 = profileActivity.getMessagesController().b2(profileActivity.h1);
                        if (b23 != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = b23.note;
                            i4 = ((e) profileActivity).currentAccount;
                            if (hwc.h(i4).p()) {
                                i0 = fi7.i0(tL_textWithEntities, false);
                                if (!(i0 instanceof SpannableStringBuilder)) {
                                    i0 = new SpannableStringBuilder(i0);
                                }
                                cn.c((SpannableStringBuilder) i0, 1, false, false);
                            } else {
                                i0 = fi7.i0(fi7.L5(tL_textWithEntities), false);
                            }
                            m5cVar.d(i0, xo6.L0(2131746211), xo6.L0(2131746210));
                        }
                    } else if (i == profileActivity.P3) {
                        ArrayList arrayList2 = new ArrayList();
                        if (profileActivity.h1 != 0) {
                            TLRPC.User a24 = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1));
                            if (a24 != null) {
                                arrayList2.addAll(a24.usernames);
                                if (!TextUtils.isEmpty(a24.username)) {
                                    tL_username = km3.b(a24.username, arrayList2);
                                    str5 = a24.username;
                                    ArrayList arrayList3 = a24 != null ? new ArrayList() : new ArrayList(a24.usernames);
                                    if (TextUtils.isEmpty(str5)) {
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < arrayList3.size()) {
                                                TLRPC.TL_username tL_username2 = (TLRPC.TL_username) arrayList3.get(i21);
                                                if (tL_username2 == null || !tL_username2.active || TextUtils.isEmpty(tL_username2.username)) {
                                                    i21++;
                                                } else {
                                                    str5 = tL_username2.username;
                                                    tL_username = tL_username2;
                                                }
                                            }
                                        }
                                    }
                                    String L04 = xo6.L0(2131743120);
                                    if (str5 == null) {
                                        String concat = "@".concat(str5);
                                        if (tL_username == null || tL_username.editable) {
                                            str7 = concat;
                                        } else {
                                            SpannableString spannableString = new SpannableString(concat);
                                            HashMap hashMap = this.d;
                                            ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                                            if (clickableSpan == null) {
                                                w89 w89Var = new w89(this, tL_username, tL_username.username);
                                                hashMap.put(tL_username, w89Var);
                                                clickableSpan = w89Var;
                                            }
                                            spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                                            str7 = spannableString;
                                        }
                                    } else {
                                        str7 = "—";
                                    }
                                    z = !profileActivity.v1;
                                    ArrayList arrayList4 = arrayList3;
                                    str3 = str7;
                                    arrayList2 = arrayList4;
                                    str4 = L04;
                                }
                            }
                            tL_username = null;
                            str5 = null;
                            if (a24 != null) {
                            }
                            if (TextUtils.isEmpty(str5)) {
                            }
                            String L042 = xo6.L0(2131743120);
                            if (str5 == null) {
                            }
                            z = !profileActivity.v1;
                            ArrayList arrayList42 = arrayList3;
                            str3 = str7;
                            arrayList2 = arrayList42;
                            str4 = L042;
                        } else if (profileActivity.I2 != null) {
                            TLRPC.Chat N0 = profileActivity.getMessagesController().N0(Long.valueOf(profileActivity.i1));
                            String K = hh2.K(N0, false);
                            if (N0 != null) {
                                arrayList2.addAll(N0.usernames);
                            }
                            if (hh2.t0(N0)) {
                                z2 = !profileActivity.v1;
                                StringBuilder sb = new StringBuilder();
                                j19.A(profileActivity.getMessagesController().S2, "/", K, sb);
                                String str13 = str10;
                                if (profileActivity.j1 != 0) {
                                    str13 = "/" + profileActivity.j1;
                                }
                                sb.append(str13);
                                str6 = sb.toString();
                                str4 = xo6.L0(2131748788);
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(profileActivity.getMessagesController().S2);
                                sb2.append("/c/");
                                sb2.append(profileActivity.i1);
                                String str14 = str10;
                                if (profileActivity.j1 != 0) {
                                    str14 = "/" + profileActivity.j1;
                                }
                                sb2.append(str14);
                                String sb3 = sb2.toString();
                                str4 = xo6.L0(2131748784);
                                str6 = sb3;
                                z2 = false;
                            }
                            str5 = K;
                            z = z2;
                            str3 = str6;
                        } else {
                            arrayList2 = new ArrayList();
                            z = false;
                            str3 = "";
                            str4 = str3;
                            str5 = null;
                        }
                        m5cVar.c(str3, E(str5, arrayList2, str4), profileActivity.J3 == -1 && !(!profileActivity.t1 && profileActivity.S3 == -1 && profileActivity.T3 == -1) && profileActivity.Y2 < 0);
                    } else if (i == profileActivity.M3) {
                        TLRPC.ChatFull chatFull = profileActivity.y2;
                        if (chatFull != null) {
                            TLRPC.ChannelLocation channelLocation = chatFull.location;
                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                m5cVar.c(((TLRPC.TL_channelLocation) channelLocation).address, xo6.L0(2131753914), false);
                            }
                        }
                    } else if (i == profileActivity.X2) {
                        i3 = ((e) profileActivity).currentAccount;
                        TLRPC.User f = hwc.h(i3).f();
                        m5cVar.c((f == null || (str2 = f.phone) == null || str2.length() == 0) ? xo6.L0(2131747394) : xyb.j(new StringBuilder("+"), f.phone, ao8.g()), xo6.L0(2131743706), true);
                        m5cVar.setContentDescriptionValueFirst(false);
                    } else if (i == profileActivity.Z2) {
                        i2 = ((e) profileActivity).currentAccount;
                        TLRPC.User f2 = hwc.h(i2).f();
                        String L05 = xo6.L0(2131743120);
                        if (f2 == null || f2.usernames.size() <= 0) {
                            String p = uwc.p(f2);
                            if (f2 == null || TextUtils.isEmpty(p)) {
                                L0 = xo6.L0(2131743107);
                                charSequence = L05;
                            } else {
                                L0 = y50.i("@", p);
                                charSequence = L05;
                            }
                        } else {
                            int i22 = 0;
                            while (true) {
                                if (i22 < f2.usernames.size()) {
                                    TLRPC.TL_username tL_username3 = f2.usernames.get(i22);
                                    if (tL_username3 == null || !tL_username3.active || TextUtils.isEmpty(tL_username3.username)) {
                                        i22++;
                                    } else {
                                        str = tL_username3.username;
                                    }
                                } else {
                                    str = null;
                                }
                            }
                            if (str == null) {
                                str = f2.username;
                            }
                            L0 = (str == null || TextUtils.isEmpty(str)) ? xo6.L0(2131743107) : "@".concat(str);
                            charSequence = E(str, f2.usernames, L05);
                        }
                        m5cVar.c(L0, charSequence, true);
                        m5cVar.setContentDescriptionValueFirst(true);
                    }
                    z = false;
                }
                if (b2 != 0) {
                    Drawable drawable = m5cVar.getContext().getDrawable(R.drawable.msg_input_gift);
                    int themedColor2 = profileActivity.getThemedColor(l8c.P6);
                    RectF rectF2 = ProfileActivity.o7;
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    profileActivity.j7 = drawable;
                    if (uwc.c(profileActivity.z2)) {
                        m5cVar.setImage(null);
                        m5cVar.setImageClickListener(null);
                    } else {
                        m5cVar.b(drawable, xo6.L0(2131749366));
                        m5cVar.setImageClickListener(new k69(profileActivity, (byte) 12));
                    }
                } else if (z) {
                    Drawable drawable2 = m5cVar.getContext().getDrawable(R.drawable.header_qr_24);
                    int themedColor3 = profileActivity.getThemedColor(l8c.p8);
                    RectF rectF3 = ProfileActivity.o7;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
                    profileActivity.k7 = drawable2;
                    m5cVar.b(drawable2, xo6.L0(2131750353));
                    m5cVar.setImageClickListener(new k69(profileActivity, (byte) 12));
                } else {
                    m5cVar.setImage(null);
                    m5cVar.setImageClickListener(null);
                }
                m5cVar.setTag(Integer.valueOf(i));
                m5cVar.a.setLoading(profileActivity.x5);
                m5cVar.b.setLoading(profileActivity.x5);
                break;
            case 3:
                s1 s1Var = (s1) view;
                if (i == profileActivity.N3) {
                    TLRPC.User user = profileActivity.z2.user;
                    if (user == null) {
                        user = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.z2.id));
                    }
                    s1Var.f(profileActivity.z2.about, xo6.L0(2131743211), profileActivity.v2 || !(user == null || !user.premium || profileActivity.z2.about == null));
                    break;
                } else if (i == profileActivity.O3) {
                    String str15 = profileActivity.y2.about;
                    while (str15.contains("\n\n\n")) {
                        str15 = str15.replace("\n\n\n", "\n\n");
                    }
                    s1Var.f(str15, xo6.L0(2131751382), hh2.T(profileActivity.I2) && !profileActivity.I2.megagroup);
                    break;
                } else if (i == profileActivity.a3) {
                    TLRPC.UserFull userFull = profileActivity.z2;
                    if (userFull == null || !TextUtils.isEmpty(userFull.about)) {
                        TLRPC.UserFull userFull2 = profileActivity.z2;
                        s1Var.f(userFull2 == null ? xo6.L0(2131748415) : userFull2.about, xo6.L0(2131743211), profileActivity.getUserConfig().p());
                        TLRPC.UserFull userFull3 = profileActivity.z2;
                        profileActivity.D2 = userFull3 != null ? userFull3.about : null;
                    } else {
                        s1Var.f(xo6.L0(2131743211), xo6.L0(2131743210), false);
                        profileActivity.D2 = null;
                    }
                    s1Var.setMoreButtonDisabled(true);
                    break;
                }
                break;
            case 4:
            case 18:
            case 24:
                c5c c5cVar = (c5c) view;
                int i23 = l8c.g6;
                int i24 = l8c.A6;
                c5cVar.g(i23, i24);
                c5cVar.setTag(Integer.valueOf(i24));
                if (i == profileActivity.B4) {
                    int i25 = profileActivity.getMessagesController().b1(Integer.valueOf(km3.h(profileActivity.l1))).ttl;
                    c5cVar.q(xo6.L0(2131748223), i25 == 0 ? xo6.L0(2131744914) : xo6.c0(i25), false, false);
                } else if (i == profileActivity.W4) {
                    c5cVar.k(xo6.L0(2131743357), false);
                    c5cVar.g(-1, l8c.j7);
                } else if (i == profileActivity.C4) {
                    my5 my5Var = new my5();
                    TLRPC.EncryptedChat b1 = profileActivity.getMessagesController().b1(Integer.valueOf(km3.h(profileActivity.l1)));
                    byte[] bArr = b1.key_hash;
                    my5Var.a = bArr;
                    if (bArr == null) {
                        byte[] bArr2 = b1.auth_key;
                        Typeface typeface = cn.a;
                        byte[] bArr3 = new byte[16];
                        System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                        my5Var.a = bArr3;
                        b1.key_hash = bArr3;
                    }
                    my5Var.invalidateSelf();
                    c5cVar.v(xo6.L0(2131751055), my5Var, false);
                    c5cVar.setValueImageAlignedToValue(true);
                } else if (i == profileActivity.X4) {
                    c5cVar.g(-1, l8c.i6);
                    if (profileActivity.I2.megagroup) {
                        c5cVar.k(xo6.L0(2131746222), false);
                    } else {
                        c5cVar.k(xo6.L0(2131746223), false);
                    }
                } else if (i == profileActivity.I4) {
                    TLRPC.ChatFull chatFull2 = profileActivity.y2;
                    TLRPC.Chat chat = profileActivity.I2;
                    if (chatFull2 != null) {
                        if (!hh2.T(chat) || profileActivity.I2.megagroup) {
                            c5cVar.s(xo6.L0(2131752308), xo6.E(profileActivity.y2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.S4 + (-1));
                        } else {
                            c5cVar.s(xo6.L0(2131752214), xo6.E(profileActivity.y2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.S4 + (-1));
                        }
                    } else if (!hh2.T(chat) || profileActivity.I2.megagroup) {
                        c5cVar.o(R.drawable.msg_groups, xo6.L0(2131752308), i != profileActivity.S4 + (-1));
                    } else {
                        c5cVar.o(R.drawable.msg_groups, xo6.L0(2131752214), i != profileActivity.S4 + (-1));
                    }
                } else if (i == profileActivity.J4) {
                    if (profileActivity.y2 != null) {
                        c5cVar.s(xo6.L0(2131743882), String.format("%d", Integer.valueOf(profileActivity.y2.requests_pending)), R.drawable.msg_requests, i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.K4) {
                    if (profileActivity.y2 != null) {
                        c5cVar.s(xo6.L0(2131752454), String.format("%d", Integer.valueOf(profileActivity.y2.admins_count)), R.drawable.msg_admins, i != profileActivity.S4 - 1);
                    } else {
                        c5cVar.o(R.drawable.msg_admins, xo6.L0(2131752454), i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.L4) {
                    c5cVar.o(R.drawable.msg_customize, xo6.L0(2131752456), i != profileActivity.S4 - 1);
                } else if (i == profileActivity.O4) {
                    i15 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c = gw0.g(i15).c(-profileActivity.i1);
                    i16 = ((e) profileActivity).currentAccount;
                    long i26 = gw0.g(i16).i(-profileActivity.i1);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i26 > 0) {
                        double d2 = i26 / 1.0E9d;
                        if (d2 > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) cn.p0((int) d2, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d2));
                        }
                    }
                    if (c.amount > 0) {
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append((CharSequence) " ");
                        }
                        spannableStringBuilder.append((CharSequence) "XTR ").append((CharSequence) djb.Q0(c, 0.777f, ' '));
                    }
                    c5cVar.s(xo6.L0(2131752215), pm1.L(djb.j1(false, spannableStringBuilder, 0.7f, null), c5cVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_feature_paid, true);
                } else if (i == profileActivity.s4) {
                    c5cVar.g(l8c.p6, l8c.o6);
                    c5cVar.o(R.drawable.ai_model_add, xo6.L0(2131754291), false);
                    c5cVar.y = 17;
                    c5cVar.s = 61;
                } else if (i == profileActivity.M4) {
                    i14 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c2 = gw0.g(i14).c(profileActivity.h1);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (c2.amount > 0) {
                        spannableStringBuilder2.append((CharSequence) "XTR ").append((CharSequence) djb.Q0(c2, 0.777f, ' '));
                    }
                    c5cVar.s(xo6.L0(2131753066), pm1.L(djb.j1(false, spannableStringBuilder2, 0.7f, null), c5cVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_premium_main, true);
                } else if (i == profileActivity.N4) {
                    i13 = ((e) profileActivity).currentAccount;
                    long i27 = gw0.g(i13).i(profileActivity.h1);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    if (i27 > 0) {
                        double d3 = i27 / 1.0E9d;
                        if (d3 > 1000.0d) {
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) cn.p0((int) d3, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols2 = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols2.setDecimalSeparator('.');
                            DecimalFormat decimalFormat2 = new DecimalFormat("#.##", decimalFormatSymbols2);
                            decimalFormat2.setMinimumFractionDigits(2);
                            decimalFormat2.setMaximumFractionDigits(3);
                            decimalFormat2.setGroupingUsed(false);
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) decimalFormat2.format(d3));
                        }
                    }
                    c5cVar.s(xo6.L0(2131753065), pm1.L(djb.j1(false, spannableStringBuilder3, 0.7f, null), c5cVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.outline_gram_24, true);
                } else if (i == profileActivity.R4) {
                    if (profileActivity.y2 != null) {
                        String L06 = xo6.L0(2131752389);
                        TLRPC.ChatFull chatFull3 = profileActivity.y2;
                        c5cVar.s(L06, String.format("%d", Integer.valueOf(Math.max(chatFull3.banned_count, chatFull3.kicked_count))), R.drawable.msg_user_remove, i != profileActivity.S4 - 1);
                    } else {
                        c5cVar.o(R.drawable.msg_user_remove, xo6.L0(2131752389), i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.H4) {
                    c5cVar.g(i23, i24);
                    int i28 = i + 1;
                    c5cVar.o(R.drawable.msg_contact_add, xo6.L0(2131754394), profileActivity.S4 == -1 || (i28 >= profileActivity.F4 && i28 < profileActivity.G4));
                } else if (i == profileActivity.Y3) {
                    c5cVar.k(xo6.L0(2131745152), true);
                } else if (i == profileActivity.d4) {
                    c5cVar.o(R.drawable.msg_contact_add, xo6.L0(2131754370), false);
                    c5cVar.g(i23, i24);
                } else if (i == profileActivity.a4) {
                    c5cVar.o(R.drawable.menu_reaction_delete_24, xo6.L0(2131751430), false);
                    c5cVar.g(l8c.k7, l8c.j7);
                } else if (i == profileActivity.b4) {
                    TLRPC.Chat N02 = profileActivity.getMessagesController().N0(Long.valueOf(-profileActivity.o5));
                    if (N02 == null || !hh2.w(2, N02)) {
                        c5cVar.o(R.drawable.msg_report, xo6.L0(2131745770), false);
                    } else {
                        c5cVar.o(R.drawable.msg_block2, xo6.L0(2131745769), false);
                    }
                    c5cVar.g(l8c.k7, l8c.j7);
                } else if (i == profileActivity.Z3) {
                    c5cVar.k(xo6.L0(2131745745), false);
                    int i29 = l8c.j7;
                    c5cVar.g(-1, i29);
                    c5cVar.g(-1, i29);
                } else if (i == profileActivity.k3) {
                    c5cVar.u(xo6.L0(2131748693), xo6.j0(), false, R.drawable.msg2_language, false);
                    c5cVar.setImageLeft(23);
                } else if (i == profileActivity.j3) {
                    c5cVar.o(R.drawable.msg2_notifications, xo6.L0(2131747484), true);
                } else if (i == profileActivity.l3) {
                    c5cVar.o(R.drawable.msg2_secret, xo6.L0(2131746334), true);
                } else if (i == profileActivity.m3) {
                    c5cVar.o(R.drawable.msg2_data, xo6.L0(2131751600), true);
                } else if (i == profileActivity.n3) {
                    c5cVar.o(R.drawable.msg2_discussion, xo6.L0(2131752134), true);
                } else if (i == profileActivity.o3) {
                    c5cVar.o(R.drawable.msg2_folder, xo6.L0(2131750614), true);
                } else if (i == profileActivity.q3) {
                    c5cVar.o(R.drawable.msg2_sticker, xo6.L0(2131744307), true);
                } else if (i == profileActivity.p3) {
                    c5cVar.o(R.drawable.msg2_battery, xo6.L0(2131746629), true);
                } else if (i == profileActivity.u3) {
                    c5cVar.o(R.drawable.msg2_ask_question, xo6.L0(2131753939), true);
                } else if (i == profileActivity.v3) {
                    c5cVar.o(R.drawable.msg2_help, xo6.L0(2131743688), true);
                } else if (i == profileActivity.w3) {
                    c5cVar.o(R.drawable.msg2_policy, xo6.L0(2131746346), false);
                } else if (i == profileActivity.z3) {
                    c5cVar.k(xo6.L0(2131751536), true);
                } else if (i == profileActivity.A3) {
                    c5cVar.k(xo6.L0(2131751537), true);
                } else if (i == profileActivity.B3) {
                    c5cVar.k(xo6.L0(2131751573), profileActivity.C3 != -1);
                } else if (i == profileActivity.C3) {
                    c5cVar.k("Switch Backend", false);
                } else if (i == profileActivity.r3) {
                    c5cVar.o(R.drawable.msg2_devices, xo6.L0(2131751378), true);
                } else if (i == profileActivity.S2) {
                    profileActivity.Z.L(86);
                    profileActivity.Z.H();
                    c5cVar.p(xo6.L0(2131745069), profileActivity.Z, false);
                    c5cVar.g(l8c.p6, l8c.o6);
                    c5cVar.getImageView().setPadding(0, 0, 0, cn.M(8.0f));
                    c5cVar.setImageLeft(12);
                    profileActivity.Q2 = c5cVar;
                } else if (i == profileActivity.e4) {
                    c5cVar.o(R.drawable.msg_contact_add, xo6.L0(2131753006), false);
                    c5cVar.g(l8c.p6, l8c.o6);
                } else if (i == profileActivity.g4) {
                    c5cVar.o(R.drawable.msg_groups_create, xo6.L0(2131754365), false);
                } else if (i == profileActivity.i4) {
                    c5cVar.p(xo6.L0(2131743677), new qn(cn.M(24.0f), cn.M(24.0f), d29.d().f), true);
                    c5cVar.setImageLeft(23);
                } else if (i == profileActivity.j4) {
                    i12 = ((e) profileActivity).currentAccount;
                    ygb t = ygb.t(i12);
                    long j2 = t.m().amount;
                    String L07 = xo6.L0(2131748240);
                    CharSequence charSequence2 = str10;
                    if (t.e) {
                        charSequence2 = str10;
                        if (j2 > 0) {
                            charSequence2 = djb.P0(t.m(), 0.85f, ' ');
                        }
                    }
                    c5cVar.t(L07, charSequence2, new qn(cn.M(24.0f), cn.M(24.0f), d29.d().h), true);
                    c5cVar.setImageLeft(23);
                } else if (i == profileActivity.k4) {
                    i11 = ((e) profileActivity).currentAccount;
                    ygb I = ygb.I(i11);
                    long j3 = I.m().amount;
                    String L08 = xo6.L0(2131747931);
                    CharSequence charSequence3 = str10;
                    if (I.e) {
                        charSequence3 = str10;
                        if (j3 > 0) {
                            charSequence3 = djb.P0(I.m(), 0.85f, ' ');
                        }
                    }
                    c5cVar.s(L08, charSequence3, R.drawable.settings_gram_24, true);
                    c5cVar.setImageLeft(23);
                } else if (i == profileActivity.l4) {
                    c5cVar.o(R.drawable.menu_shop, xo6.L0(2131743698), true);
                    c5cVar.setImageLeft(23);
                } else if (i == profileActivity.m4) {
                    c5cVar.o(R.drawable.menu_gift, xo6.L0(2131745192), false);
                    c5cVar.setImageLeft(23);
                } else {
                    i5 = profileActivity.botPermissionLocation;
                    if (i == i5) {
                        String L09 = xo6.L0(2131752952);
                        st0 st0Var = profileActivity.w2;
                        boolean z14 = st0Var != null && st0Var.f();
                        int themedColor4 = profileActivity.getThemedColor(l8c.dk);
                        i10 = profileActivity.botPermissionBiometry;
                        c5cVar.m(L09, z14, R.drawable.filled_access_location, themedColor4, i10 != -1);
                    } else {
                        i6 = profileActivity.botPermissionBiometry;
                        if (i == i6) {
                            String L010 = xo6.L0(2131752954);
                            tr0 tr0Var = profileActivity.x2;
                            c5cVar.m(L010, tr0Var != null && tr0Var.e, R.drawable.filled_access_fingerprint, profileActivity.getThemedColor(l8c.gk), false);
                        } else {
                            i7 = profileActivity.botPermissionEmojiStatus;
                            if (i == i7) {
                                String L011 = xo6.L0(2131752953);
                                TLRPC.UserFull userFull4 = profileActivity.z2;
                                boolean z15 = userFull4 != null && userFull4.bot_can_manage_emoji_status;
                                int themedColor5 = profileActivity.getThemedColor(l8c.bk);
                                i8 = profileActivity.botPermissionLocation;
                                if (i8 == -1) {
                                    i9 = profileActivity.botPermissionBiometry;
                                    if (i9 == -1) {
                                        z3 = false;
                                        c5cVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                                    }
                                }
                                z3 = true;
                                c5cVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                            }
                        }
                    }
                }
                n9c.U(c5cVar.c, l8c.C6, profileActivity.D0);
                break;
            case 6:
                u48 u48Var = (u48) view;
                if (i == profileActivity.R3) {
                    i17 = ((e) profileActivity).currentAccount;
                    SharedPreferences z1 = pq7.z1(i17);
                    long j4 = profileActivity.l1;
                    if (j4 == 0) {
                        j4 = profileActivity.h1;
                        if (j4 == 0) {
                            j4 = -profileActivity.i1;
                        }
                    }
                    String p2 = h58.p(j4, profileActivity.j1, false);
                    boolean z16 = z1.getBoolean("custom_" + p2, false);
                    boolean contains = z1.contains("notify2_" + p2);
                    int f3 = yz6.f("notify2_", p2, z1, 0);
                    int f4 = yz6.f("notifyuntil_", p2, z1, 0);
                    if (f3 == 3 && f4 != Integer.MAX_VALUE) {
                        int currentTime = f4 - profileActivity.getConnectionsManager().getCurrentTime();
                        if (currentTime <= 0) {
                            str11 = z16 ? xo6.L0(2131747480) : xo6.L0(2131747454);
                            z5 = true;
                        } else {
                            if (currentTime < 3600) {
                                str11 = xo6.Y(2131742208, "WillUnmuteIn", xo6.G(currentTime / 60, "Minutes", new Object[0]));
                            } else if (currentTime < 86400) {
                                str11 = xo6.Y(2131742208, "WillUnmuteIn", xo6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                            } else if (currentTime < 31536000) {
                                str11 = xo6.Y(2131742208, "WillUnmuteIn", xo6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                            }
                            z5 = false;
                        }
                    } else if (f3 == 0) {
                        if (!contains) {
                            z4 = profileActivity.getNotificationsController().w(j4);
                            if (z4) {
                                L03 = xo6.L0(2131747456);
                            } else if (z16) {
                                str11 = xo6.L0(2131747480);
                                z5 = z4;
                            } else {
                                L03 = xo6.L0(2131747454);
                            }
                            str11 = L03;
                            z5 = z4;
                        }
                        z4 = true;
                        if (z4) {
                        }
                        str11 = L03;
                        z5 = z4;
                    } else {
                        if (f3 != 1) {
                            z4 = false;
                            if (z4) {
                            }
                            str11 = L03;
                            z5 = z4;
                        }
                        z4 = true;
                        if (z4) {
                        }
                        str11 = L03;
                        z5 = z4;
                    }
                    if (str11 == null) {
                        str11 = xo6.L0(2131747456);
                    }
                    if (hashSet != null && !hashSet.isEmpty()) {
                        str11 = String.format(Locale.US, xo6.J0(hashSet.size(), "NotificationTopicExceptionsDesctription"), str11, Integer.valueOf(hashSet.size()));
                    }
                    String str16 = str11;
                    u48Var.setAnimationsEnabled(profileActivity.A5);
                    u48Var.b(xo6.L0(2131747486), str16, 0, z5, 0, false, profileActivity.o4 >= 0, false);
                    break;
                }
                break;
            case 7:
                view.setTag(Integer.valueOf(i));
                break;
            case 8:
                ewc ewcVar = (ewc) view;
                try {
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = profileActivity.c5;
                    chatParticipant = !isEmpty ? (TLRPC.ChatParticipant) arrayList5.get(((Integer) arrayList.get(i - profileActivity.F4)).intValue()) : (TLRPC.ChatParticipant) arrayList5.get(i - profileActivity.F4);
                } catch (Exception e) {
                    tk4.f(e);
                }
                if (chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str17 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = xo6.L0(2131752356);
                            }
                            z9 = false;
                            z10 = true;
                            z11 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = xo6.L0(2131752457);
                            }
                            z9 = channelParticipant.promoted_by == profileActivity.getUserConfig().e();
                            z11 = false;
                            z10 = true;
                        } else {
                            z9 = false;
                            z10 = false;
                            z11 = false;
                        }
                        z6 = z9;
                        z7 = z10;
                        z8 = z11;
                        str9 = str17;
                    } else {
                        String str18 = chatParticipant.rank;
                        if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = xo6.L0(2131752356);
                            }
                            str9 = str18;
                            z6 = false;
                            z7 = true;
                            z8 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = xo6.L0(2131752457);
                            }
                            z6 = chatParticipant.inviter_id == profileActivity.getUserConfig().e();
                            str9 = str18;
                            z8 = false;
                            z7 = true;
                        } else {
                            str9 = str18;
                            z6 = false;
                            z7 = false;
                            z8 = false;
                        }
                    }
                    TLRPC.User a25 = profileActivity.getMessagesController().a2(Long.valueOf(chatParticipant.user_id));
                    ewcVar.a(str9, z7, z8, uwc.D(a25) && hh2.h(profileActivity.getMessagesController().N0(Long.valueOf(profileActivity.i1))), new q56(this, a25, str9, z7, z8, z6, (byte) 1));
                    ewcVar.e(a25, i != profileActivity.G4 + (-1));
                    break;
                }
                break;
            case 12:
                view.requestLayout();
                break;
            case 15:
                eva evaVar = (eva) view;
                if (i == profileActivity.g3) {
                    evaVar.setType(1);
                    break;
                } else if (i == profileActivity.e3) {
                    evaVar.setType(0);
                    break;
                } else if (i == profileActivity.c3) {
                    evaVar.setType(2);
                    break;
                }
                break;
            case 17:
                ((s5c) view).setText(xo6.L0(2131753109));
                break;
            case 20:
                ((g5c) view).f(xo6.L0(2131747486), !profileActivity.getMessagesController().r2(profileActivity.a(), profileActivity.j1), false);
                break;
            case 21:
                fc9 fc9Var = (fc9) view;
                TLRPC.UserFull userFull5 = profileActivity.z2;
                fc9Var.a(userFull5 != null ? userFull5.business_location : null, profileActivity.Q3 < 0 && !profileActivity.v1);
                break;
            case 22:
                ac9 ac9Var = (ac9) view;
                ac9Var.setOnTimezoneSwitchClick(new r89(this, (byte) 2));
                TLRPC.UserFull userFull6 = profileActivity.z2;
                ac9Var.a(userFull6 != null ? userFull6.business_work_hours : null, profileActivity.Z4, profileActivity.a5, (profileActivity.Q3 < 0 && !profileActivity.v1) || profileActivity.T3 >= 0);
                break;
            case 23:
                fa9 fa9Var = (fa9) view;
                TLRPC.Chat N03 = profileActivity.getMessagesController().N0(Long.valueOf(profileActivity.z2.personal_channel_id));
                ea9 ea9Var = profileActivity.A2;
                fa9Var.a(ea9Var != null ? ea9Var.d : null, N03);
                break;
            case 26:
                s5c s5cVar = (s5c) view;
                s5cVar.setLinkTextRippleColor(null);
                int i30 = profileActivity.V3;
                if (i != i30 || profileActivity.p4 < 0) {
                    if (i == profileActivity.t4) {
                        s5cVar.setFixedSize(0);
                        s5cVar.setText(xo6.L0(2131754260));
                        break;
                    } else if (i == i30) {
                        profileActivity.getMessagesController().e2(profileActivity.a());
                        TLRPC.UserFull userFull7 = profileActivity.z2;
                        if (userFull7 != null) {
                            botVerification = userFull7.bot_verification;
                        } else {
                            TLRPC.ChatFull chatFull4 = profileActivity.y2;
                            botVerification = chatFull4 != null ? chatFull4.bot_verification : null;
                        }
                        Long valueOf = (userFull7 == null || !TLObject.hasFlag(userFull7.flags2, 33554432)) ? null : Long.valueOf(profileActivity.z2.bot_manager_id);
                        TLRPC.UserFull userFull8 = profileActivity.z2;
                        TLRPC.PeerSettings peerSettings = userFull8 != null ? userFull8.settings : null;
                        TLRPC.User a26 = (peerSettings == null || peerSettings.bot_inviter_id == 0) ? null : profileActivity.getMessagesController().a2(Long.valueOf(peerSettings.bot_inviter_id));
                        TLRPC.User a27 = (peerSettings == null || peerSettings.bot_owner_id == 0) ? null : profileActivity.getMessagesController().a2(Long.valueOf(peerSettings.bot_owner_id));
                        if (profileActivity.o4 >= 0 || botVerification != null || valueOf != null || a26 != null || a27 != null) {
                            s5cVar.setFixedSize(0);
                            TLRPC.User a28 = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1));
                            boolean z17 = a28 != null && a28.bot && a28.bot_can_edit;
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                            if (profileActivity.o4 >= 0) {
                                spannableStringBuilder4.append(cn.T2(xo6.L0(z17 ? 2131746266 : 2131746268), new ad8((byte) 5, (Object) this, z17)));
                                if (botVerification != null || valueOf != null) {
                                    spannableStringBuilder4.append("\n\n\n");
                                }
                            }
                            if (botVerification != null) {
                                spannableStringBuilder4.append("x");
                                spannableStringBuilder4.setSpan(new co(botVerification.icon, s5cVar.getTextView().getPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                spannableStringBuilder4.append(" ");
                                SpannableString spannableString2 = new SpannableString(fi7.i0(botVerification.description, false));
                                try {
                                    cn.c(spannableString2, 1, false, false);
                                    for (URLSpan uRLSpan : (URLSpan[]) spannableString2.getSpans(0, spannableString2.length(), URLSpan.class)) {
                                        int spanStart = spannableString2.getSpanStart(uRLSpan);
                                        int spanEnd = spannableString2.getSpanEnd(uRLSpan);
                                        String url = uRLSpan.getURL();
                                        spannableString2.removeSpan(uRLSpan);
                                        spannableString2.setSpan(new v89(this, url, url), spanStart, spanEnd, 33);
                                    }
                                } catch (Exception e2) {
                                    tk4.f(e2);
                                }
                                spannableStringBuilder4.append((CharSequence) spannableString2);
                            } else if (valueOf != null && (a2 = profileActivity.getMessagesController().a2(valueOf)) != null) {
                                int length = spannableStringBuilder4.length();
                                spannableStringBuilder4.append("</>");
                                spannableStringBuilder4.setSpan(new pr2(R.drawable.managed_bot), length, spannableStringBuilder4.length(), 33);
                                spannableStringBuilder4.append(" ");
                                spannableStringBuilder4.append(cn.Q2(xo6.Z(2131746270, uwc.p(a2)), l8c.Rc, profileActivity.D0, new l49(this, valueOf, (byte) 18), false));
                            }
                            if (a26 != null || a27 != null) {
                                if (spannableStringBuilder4.length() > 0) {
                                    spannableStringBuilder4.append("\n\n");
                                }
                                if (a26 != null) {
                                    final long j5 = a26.id;
                                    spannableStringBuilder4.append(cn.Q2(xo6.Z(2131746273, uwc.r(a26)), l8c.Rc, profileActivity.D0, new Runnable(this) { // from class: t89
                                        public final /* synthetic */ e99 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b2;
                                            long j6 = j5;
                                            e99 e99Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e99Var.e.presentFragment(ProfileActivity.m3(j6));
                                                    break;
                                                default:
                                                    e99Var.e.presentFragment(ProfileActivity.m3(j6));
                                                    break;
                                            }
                                        }
                                    }, false));
                                }
                                if (a27 != null) {
                                    if (a26 != null) {
                                        spannableStringBuilder4.append("\n");
                                    }
                                    final long j6 = a27.id;
                                    final byte b3 = 1;
                                    spannableStringBuilder4.append(cn.Q2(xo6.Z(2131746274, uwc.r(a27)), l8c.Rc, profileActivity.D0, new Runnable(this) { // from class: t89
                                        public final /* synthetic */ e99 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b32 = b3;
                                            long j62 = j6;
                                            e99 e99Var = this.b;
                                            switch (b32) {
                                                case 0:
                                                    e99Var.e.presentFragment(ProfileActivity.m3(j62));
                                                    break;
                                                default:
                                                    e99Var.e.presentFragment(ProfileActivity.m3(j62));
                                                    break;
                                            }
                                        }
                                    }, false));
                                }
                            }
                            s5cVar.setLinkTextRippleColor(Integer.valueOf(l8c.q1(0.2f, profileActivity.getThemedColor(l8c.v6))));
                            s5cVar.setText(spannableStringBuilder4);
                            break;
                        } else {
                            s5cVar.setFixedSize(14);
                            s5cVar.setText(null);
                            break;
                        }
                    } else if (i == profileActivity.X3) {
                        TLRPC.User a29 = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1));
                        if (a29 == null || !a29.bot || !a29.bot_can_edit) {
                            s5cVar.setFixedSize(0);
                            String r = uwc.r(a29);
                            TLRPC.UserFull userFull9 = profileActivity.z2;
                            s5cVar.setText(xo6.Z(2131746276, r, fc.R0((userFull9 == null || (starrefprogram = userFull9.starref_program) == null) ? 0 : starrefprogram.commission_permille)));
                            break;
                        } else {
                            s5cVar.setFixedSize(0);
                            String r2 = uwc.r(a29);
                            TLRPC.UserFull userFull10 = profileActivity.z2;
                            s5cVar.setText(xo6.Z(2131746275, r2, fc.R0((userFull10 == null || (starrefprogram2 = userFull10.starref_program) == null) ? 0 : starrefprogram2.commission_permille)));
                            break;
                        }
                    }
                } else {
                    s5cVar.setFixedSize(0);
                    s5cVar.setText(xo6.L0(2131754261));
                    break;
                }
                break;
            case 27:
                cc ccVar = (cc) view;
                ccVar.a(profileActivity.getThemedColor(l8c.dk), R.drawable.filled_affiliate, xo6.L0(2131746277), null);
                TLRPC.UserFull userFull11 = profileActivity.z2;
                if (userFull11 != null && (starrefprogram3 = userFull11.starref_program) != null) {
                    str12 = fc.R0(starrefprogram3.commission_permille);
                }
                ccVar.setPercent(str12);
                break;
            case 32:
                TextView textView = (TextView) view;
                textView.setPadding(cn.M(16.0f), cn.M(10.0f), cn.M(16.0f), cn.M(10.0f));
                if (i == profileActivity.u4) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("⚠️");
                    pr2 pr2Var = new pr2(R.drawable.round_warn);
                    pr2Var.d(cn.M(1.0f));
                    pr2Var.y = l8c.u0(l8c.fk, profileActivity.D0);
                    profileActivity.m7 = pr2Var;
                    spannableStringBuilder5.setSpan(pr2Var, 0, spannableStringBuilder5.length(), 33);
                    spannableStringBuilder5.append((CharSequence) " ");
                    spannableStringBuilder5.append((CharSequence) xo6.Z(2131746182, uwc.l(profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1)))));
                    textView.setText(spannableStringBuilder5);
                    break;
                }
                break;
            case 33:
                ts2 ts2Var = (ts2) view;
                if (profileActivity.I2 != null) {
                    i19 = ((e) profileActivity).currentAccount;
                    ts2Var.a(i19, profileActivity.getMessagesController().N0(Long.valueOf(profileActivity.I2.linked_community_id)));
                    break;
                } else if (profileActivity.h1 != 0 && (a22 = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1))) != null) {
                    i18 = ((e) profileActivity).currentAccount;
                    ts2Var.a(i18, profileActivity.getMessagesController().N0(Long.valueOf(a22.linked_community_id)));
                    break;
                }
                break;
            case 35:
                qc D0 = profileActivity.getMessagesController().D0();
                int i31 = i - profileActivity.q4;
                TL_agent.settings settingsVar = D0.d;
                if (settingsVar != null && i31 >= 0 && i31 < settingsVar.keys.size()) {
                    String str19 = D0.d.keys.get(i31).provider;
                    ((hd) view).a(D0.d(str19), str19, true, TextUtils.equals(str19, D0.d.active_provider), false, true);
                    break;
                }
                break;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View xr5Var;
        View a99Var;
        View view;
        int i2;
        byte b = 0;
        Context context = this.c;
        ProfileActivity profileActivity = this.e;
        switch (i) {
            case 1:
                xr5Var = new xr5(this.c, l8c.F6, 18, 7, false, profileActivity.D0);
                break;
            case 2:
            case 19:
            case j38.S /* 30 */:
                x89 x89Var = new x89(18, profileActivity.D0, this.c, i == 30, i == 19);
                x89Var.setContentDescriptionValueFirst(true);
                xr5Var = x89Var;
                break;
            case 3:
                y89 y89Var = new y89(this, context, profileActivity, profileActivity.D0);
                profileActivity.x6 = y89Var;
                view = y89Var;
                xr5Var = view;
                break;
            case 4:
                view = new gd2(this, context, profileActivity.D0);
                xr5Var = view;
                break;
            case 5:
                View dw3Var = new dw3(context, profileActivity.D0);
                dw3Var.setPadding(cn.M(20.0f), cn.M(4.0f), 0, 0);
                xr5Var = dw3Var;
                break;
            case 6:
                xr5Var = new z89(18, 70, profileActivity.D0, context, false);
                break;
            case 7:
                xr5Var = new qva(context, (dg9) null);
                break;
            case 8:
                xr5Var = new ewc(profileActivity.H4 == -1 ? 9 : 6, 0, profileActivity.D0, this.c, true, false);
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                s5c s5cVar = new s5c(10, profileActivity.D0, context);
                s5cVar.getTextView().setGravity(1);
                n9c.X(s5cVar.getTextView(), l8c.u6, profileActivity.D0);
                s5cVar.getTextView().setMovementMethod(null);
                s5cVar.setText(cn.E0());
                s5cVar.getTextView().setPadding(0, cn.M(14.0f), 0, cn.M(14.0f));
                xr5Var = s5cVar;
                break;
            case 11:
            case 31:
                a99Var = new a99(context, cn.M(i == 31 ? 12.0f : 6.0f));
                a99Var.setTag(-33024);
                xr5Var = a99Var;
                break;
            case 12:
                a99Var = new b99(this, context);
                a99Var.setBackground(new ColorDrawable(0));
                a99Var.setTag(-33024);
                xr5Var = a99Var;
                break;
            case 13:
                if (profileActivity.R.getParent() != null) {
                    ((ViewGroup) profileActivity.R.getParent()).removeView(profileActivity.R);
                }
                View view2 = profileActivity.R;
                view2.setTag(-33024);
                xr5Var = view2;
                break;
            case 15:
                view = new d99(this, context, profileActivity.D0);
                xr5Var = view;
                break;
            case 17:
                xr5Var = new s5c(context, profileActivity.D0);
                break;
            case 18:
            case 24:
                xr5Var = new sc9(i == 18 ? (byte) 0 : (byte) 1, profileActivity.D0, context);
                break;
            case 20:
                xr5Var = new g5c(18, profileActivity.D0, context, false);
                break;
            case 21:
                xr5Var = new fc9(context, profileActivity.D0);
                break;
            case 22:
                xr5Var = new c99(context, profileActivity.D0);
                break;
            case 23:
                xr5Var = new u89(profileActivity);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                f81 f81Var = new f81(profileActivity.D0, context, true);
                f81Var.f();
                f81Var.i(xo6.M0(2131746269, null), false, true);
                f81Var.setOnClickListener(new r89(this, r6));
                frameLayout.addView(f81Var, mgf.d(-1, 48.0f, j38.D1, 18.0f, 14.0f, 18.0f, 14.0f));
                view = frameLayout;
                xr5Var = view;
                break;
            case 26:
                xr5Var = new s5c(context, profileActivity.D0);
                break;
            case 27:
                xr5Var = new cc(context, profileActivity.D0);
                break;
            case 28:
                View na2Var = new na2(context, (byte) 21);
                na2Var.setTag(-33024);
                xr5Var = na2Var;
                break;
            case 32:
                xr5Var = new s99(profileActivity, context);
                break;
            case 33:
                xr5Var = new ts2(context, profileActivity.D0);
                break;
            case 34:
                FrameLayout frameLayout2 = new FrameLayout(context);
                f81 f81Var2 = new f81(profileActivity.D0, context, true);
                f81Var2.f();
                f81Var2.i(xo6.M0(2131754290, null), false, true);
                f81Var2.setOnClickListener(new r89(this, b));
                frameLayout2.addView(f81Var2, mgf.d(-1, 48.0f, j38.D1, 18.0f, 10.0f, 18.0f, 10.0f));
                view = frameLayout2;
                xr5Var = view;
                break;
            case 35:
                i2 = ((e) profileActivity).currentAccount;
                xr5Var = new hd(i2, profileActivity.D0, context);
                break;
        }
        if (i != 13) {
            xr5Var.setLayoutParams(new hp9(-1, -2));
        }
        return new eo9(xr5Var);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        View view = vp9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.R) {
            profileActivity.T = true;
        }
        if (view instanceof m5c) {
            ((m5c) view).a.setLoading(profileActivity.x5);
            ((m5c) view).b.setLoading(profileActivity.x5);
        }
    }

    @Override // zo9
    public final void z(vp9 vp9Var) {
        View view = vp9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.R) {
            profileActivity.T = false;
        }
    }
}

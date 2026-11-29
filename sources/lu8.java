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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lu8 extends t99 {
    public final Context c;
    public final HashMap d = new HashMap();
    public final /* synthetic */ ProfileActivity e;

    public lu8(ProfileActivity profileActivity, Context context) {
        this.e = profileActivity;
        this.c = context;
    }

    @Override // aa9
    public final void A(xa9 xa9Var) {
        int b = xa9Var.b();
        ProfileActivity profileActivity = this.e;
        if (b == profileActivity.P2) {
            profileActivity.N2 = null;
        }
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        ProfileActivity profileActivity = this.e;
        if (profileActivity.g3 != -1) {
            int b = xa9Var.b();
            if (b != profileActivity.g3 && b != profileActivity.U2 && b != profileActivity.i3 && b != profileActivity.h3 && b != profileActivity.W2 && b != profileActivity.X2 && b != profileActivity.A3 && b != profileActivity.j3 && b != profileActivity.k3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.l3 && b != profileActivity.n3 && b != profileActivity.s3 && b != profileActivity.t3 && b != profileActivity.w3 && b != profileActivity.x3 && b != profileActivity.y3 && b != profileActivity.z3 && b != profileActivity.P2 && b != profileActivity.d4 && b != profileActivity.f4 && b != profileActivity.j4 && b != profileActivity.i4 && b != profileActivity.m3 && b != profileActivity.V2 && b != profileActivity.R2 && b != profileActivity.g4 && b != profileActivity.h4 && b != profileActivity.t4) {
                return false;
            }
        } else {
            View view = xa9Var.a;
            if (view instanceof xdc) {
                Object currentObject = ((xdc) view).getCurrentObject();
                if ((currentObject instanceof TLRPC.User) && nec.D((TLRPC.User) currentObject)) {
                    return false;
                }
            }
            int i = xa9Var.f;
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
                    SpannableString spannableString = new SpannableString(b10.i("@", tL_username.username));
                    HashMap hashMap = this.d;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                    if (clickableSpan == null) {
                        du8 du8Var = new du8(this, tL_username, tL_username.username);
                        hashMap.put(tL_username, du8Var);
                        clickableSpan = du8Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new kp4(brb.Xc, this.e.A0), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = nd6.M0(2131743291, null);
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

    @Override // aa9
    public final int b() {
        return this.e.O2;
    }

    @Override // aa9
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        ProfileActivity profileActivity = this.e;
        if (i == profileActivity.E3 || i == profileActivity.B4 || i == profileActivity.f3 || i == profileActivity.T2 || i == profileActivity.q3 || i == profileActivity.v3 || i == profileActivity.v4) {
            return 1;
        }
        if (i == profileActivity.H3 || i == profileActivity.J3 || i == profileActivity.U2 || i == profileActivity.V2) {
            return 2;
        }
        if (i == profileActivity.M3 || i == profileActivity.W2) {
            return 19;
        }
        if (i == profileActivity.I3) {
            return 30;
        }
        if (i == profileActivity.K3 || i == profileActivity.L3 || i == profileActivity.X2) {
            return 3;
        }
        if (i == profileActivity.y4 || i == profileActivity.z4 || i == profileActivity.W3 || i == profileActivity.Y3 || i == profileActivity.X3 || i == profileActivity.F4 || i == profileActivity.G4 || i == profileActivity.H4 || i == profileActivity.I4 || i == profileActivity.O4 || i == profileActivity.E4 || i == profileActivity.U4 || i == profileActivity.T4 || i == profileActivity.V3 || i == profileActivity.g3 || i == profileActivity.i3 || i == profileActivity.h3 || i == profileActivity.j3 || i == profileActivity.k3 || i == profileActivity.r3 || i == profileActivity.o3 || i == profileActivity.l3 || i == profileActivity.n3 || i == profileActivity.s3 || i == profileActivity.t3 || i == profileActivity.w3 || i == profileActivity.x3 || i == profileActivity.y3 || i == profileActivity.z3 || i == profileActivity.P2 || i == profileActivity.d4 || i == profileActivity.b4 || i == profileActivity.a4 || i == profileActivity.m3 || i == profileActivity.j4 || i == profileActivity.i4 || i == profileActivity.J4 || i == profileActivity.K4 || i == profileActivity.L4) {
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
        if (i == i4 || i == profileActivity.h4) {
            return 4;
        }
        if (i == profileActivity.N3) {
            return 5;
        }
        if (i == profileActivity.O3) {
            return 6;
        }
        if (i == profileActivity.R3) {
            return 20;
        }
        if (i == profileActivity.V4 || i == profileActivity.P4 || i == profileActivity.u4 || i == profileActivity.A4 || i == profileActivity.e3 || i == profileActivity.p3 || i == profileActivity.u3 || i == profileActivity.Q2 || i == profileActivity.c3 || i == profileActivity.Y2 || i == profileActivity.k4 || i == profileActivity.Z3 || i == profileActivity.c4 || i == profileActivity.S2 || i == profileActivity.a3 || i == profileActivity.N4 || i == profileActivity.x4 || i == profileActivity.M4 || i == profileActivity.s4) {
            return 7;
        }
        if (i >= profileActivity.C4 && i < profileActivity.D4) {
            return 8;
        }
        if (i == profileActivity.B3) {
            return 11;
        }
        if (i == profileActivity.C3) {
            return 31;
        }
        if (i == profileActivity.D3) {
            return 12;
        }
        if (i == profileActivity.S4) {
            return 13;
        }
        if (i == profileActivity.A3) {
            return 14;
        }
        if (i == profileActivity.d3 || i == profileActivity.b3 || i == profileActivity.Z2) {
            return 15;
        }
        if (i == profileActivity.e4) {
            return 17;
        }
        if (i == profileActivity.f4) {
            return 18;
        }
        if (i == profileActivity.g4) {
            return 24;
        }
        if (i == profileActivity.Q3) {
            return 21;
        }
        if (i == profileActivity.P3) {
            return 22;
        }
        if (i == profileActivity.R2) {
            return 23;
        }
        if (i == profileActivity.l4) {
            return 25;
        }
        if (i == profileActivity.m4) {
            return 34;
        }
        if (i >= profileActivity.n4 && i < profileActivity.o4) {
            return 35;
        }
        if (i == profileActivity.p4) {
            return 4;
        }
        if (i == profileActivity.S3 || i == profileActivity.U3 || i == profileActivity.q4) {
            return 26;
        }
        if (i == profileActivity.r4) {
            return 32;
        }
        if (i == profileActivity.t4) {
            return 33;
        }
        if (i == profileActivity.T3) {
            return 27;
        }
        return (i == profileActivity.F3 || i == profileActivity.G3) ? 28 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:310:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x1066  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x106a  */
    /* JADX WARN: Removed duplicated region for block: B:763:0x1106  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x111a  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x1143  */
    /* JADX WARN: Removed duplicated region for block: B:807:0x1174  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x110c  */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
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
        CharSequence h0;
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
        TLRPC.User Y1;
        TL_payments.starRefProgram starrefprogram3;
        TLRPC.User Y12;
        int i18;
        int i19;
        ProfileActivity profileActivity = this.e;
        ArrayList arrayList = profileActivity.a5;
        HashSet hashSet = profileActivity.s5;
        int i20 = xa9Var.f;
        View view = xa9Var.a;
        String str10 = "";
        String str11 = null;
        r11 = null;
        String str12 = null;
        TLRPC.ChatParticipant chatParticipant = null;
        final byte b2 = 0;
        switch (i20) {
            case 1:
                fh5 fh5Var = (fh5) view;
                if (i == profileActivity.E3) {
                    if (!de2.T(profileActivity.F2) || profileActivity.F2.megagroup || profileActivity.L3 == -1) {
                        fh5Var.setText(nd6.L0(2131748919));
                    } else {
                        fh5Var.setText(nd6.L0(2131745923));
                    }
                } else if (i == profileActivity.B4) {
                    fh5Var.setText(nd6.L0(2131752317));
                } else if (i == profileActivity.f3) {
                    fh5Var.setText(nd6.L0(2131745679));
                } else if (i == profileActivity.T2) {
                    fh5Var.setText(nd6.L0(2131754705));
                } else if (i == profileActivity.q3) {
                    fh5Var.setText(nd6.L0(2131745175));
                } else if (i == profileActivity.v3) {
                    fh5Var.setText(nd6.L0(2131745182));
                } else if (i == profileActivity.v4) {
                    fh5Var.setText(nd6.L0(2131752957));
                }
                int themedColor = profileActivity.getThemedColor(brb.L6);
                RectF rectF = ProfileActivity.e7;
                fh5Var.setTextColor(themedColor);
                break;
            case 2:
            case 19:
            case op7.S /* 30 */:
                dob dobVar = (dob) view;
                if (i == profileActivity.V2) {
                    TLRPC.UserFull Z1 = profileActivity.getMessagesController().Z1(profileActivity.e1);
                    if (Z1 != null && Z1.birthday != null) {
                        boolean d = pk0.d(Z1);
                        TL_account.TL_birthday tL_birthday = Z1.birthday;
                        boolean z12 = (tL_birthday.flags & 1) != 0;
                        int years = z12 ? Period.between(LocalDate.of(tL_birthday.year, tL_birthday.month, tL_birthday.day), LocalDate.now()).getYears() : -1;
                        String d0 = UserInfoActivity.d0(Z1.birthday);
                        dobVar.c(uw3.p(z12 ? nd6.G(years, d ? "ProfileBirthdayTodayValueYear" : "ProfileBirthdayValueYear", d0) : nd6.Z(d ? 2131746418 : 2131746415, d0), dobVar.a, new d85((Object) this, (Object) xa9Var, i, (byte) 27)), nd6.L0(d ? 2131746419 : 2131746421), (!profileActivity.q1 && profileActivity.P3 == -1 && profileActivity.Q3 == -1) ? false : true);
                        if (!profileActivity.s1 && d && !profileActivity.getMessagesController().O3()) {
                            b = 1;
                            z = false;
                            b2 = b;
                        }
                    }
                    b = 0;
                    z = false;
                    b2 = b;
                } else {
                    if (i == profileActivity.H3) {
                        TLRPC.User Y13 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1));
                        if (Y13 != null) {
                            if (!TextUtils.isEmpty(profileActivity.n5)) {
                                L02 = yqb.k(new StringBuilder("+"), profileActivity.n5, o98.f());
                                str8 = profileActivity.n5;
                            } else if (!TextUtils.isEmpty(Y13.phone)) {
                                String k = yqb.k(new StringBuilder("+"), Y13.phone, o98.f());
                                str8 = Y13.phone;
                                L02 = k;
                            }
                            boolean z13 = str8 == null && str8.matches("888\\d{8}");
                            profileActivity.l5 = z13;
                            dobVar.c(L02, nd6.L0(!z13 ? 2131754212 : 2131746986), false);
                        }
                        L02 = nd6.L0(2131746989);
                        str8 = null;
                        if (str8 == null) {
                        }
                        profileActivity.l5 = z13;
                        dobVar.c(L02, nd6.L0(!z13 ? 2131754212 : 2131746986), false);
                    } else if (i == profileActivity.I3) {
                        TLRPC.UserFull Z12 = profileActivity.getMessagesController().Z1(profileActivity.e1);
                        if (Z12 != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = Z12.note;
                            i4 = ((e) profileActivity).currentAccount;
                            if (aec.h(i4).p()) {
                                h0 = s67.h0(tL_textWithEntities, false);
                                if (!(h0 instanceof SpannableStringBuilder)) {
                                    h0 = new SpannableStringBuilder(h0);
                                }
                                hm.c((SpannableStringBuilder) h0, 1, false, false);
                            } else {
                                h0 = s67.h0(s67.w5(tL_textWithEntities), false);
                            }
                            dobVar.d(h0, nd6.L0(2131746345), nd6.L0(2131746344));
                        }
                    } else if (i == profileActivity.M3) {
                        ArrayList arrayList2 = new ArrayList();
                        if (profileActivity.e1 != 0) {
                            TLRPC.User Y14 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1));
                            if (Y14 != null) {
                                arrayList2.addAll(Y14.usernames);
                                if (!TextUtils.isEmpty(Y14.username)) {
                                    tL_username = fh3.b(Y14.username, arrayList2);
                                    str5 = Y14.username;
                                    ArrayList arrayList3 = Y14 != null ? new ArrayList() : new ArrayList(Y14.usernames);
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
                                    String L04 = nd6.L0(2131743297);
                                    if (str5 == null) {
                                        String concat = "@".concat(str5);
                                        if (tL_username == null || tL_username.editable) {
                                            str7 = concat;
                                        } else {
                                            SpannableString spannableString = new SpannableString(concat);
                                            HashMap hashMap = this.d;
                                            ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                                            if (clickableSpan == null) {
                                                du8 du8Var = new du8(this, tL_username, tL_username.username);
                                                hashMap.put(tL_username, du8Var);
                                                clickableSpan = du8Var;
                                            }
                                            spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                                            str7 = spannableString;
                                        }
                                    } else {
                                        str7 = "—";
                                    }
                                    z = !profileActivity.s1;
                                    ArrayList arrayList4 = arrayList3;
                                    str3 = str7;
                                    arrayList2 = arrayList4;
                                    str4 = L04;
                                }
                            }
                            tL_username = null;
                            str5 = null;
                            if (Y14 != null) {
                            }
                            if (TextUtils.isEmpty(str5)) {
                            }
                            String L042 = nd6.L0(2131743297);
                            if (str5 == null) {
                            }
                            z = !profileActivity.s1;
                            ArrayList arrayList42 = arrayList3;
                            str3 = str7;
                            arrayList2 = arrayList42;
                            str4 = L042;
                        } else if (profileActivity.F2 != null) {
                            TLRPC.Chat N0 = profileActivity.getMessagesController().N0(Long.valueOf(profileActivity.f1));
                            String K = de2.K(N0, false);
                            if (N0 != null) {
                                arrayList2.addAll(N0.usernames);
                            }
                            if (de2.t0(N0)) {
                                z2 = !profileActivity.s1;
                                StringBuilder sb = new StringBuilder();
                                um8.z(profileActivity.getMessagesController().N2, "/", K, sb);
                                String str13 = str10;
                                if (profileActivity.g1 != 0) {
                                    str13 = "/" + profileActivity.g1;
                                }
                                sb.append(str13);
                                str6 = sb.toString();
                                str4 = nd6.L0(2131748871);
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(profileActivity.getMessagesController().N2);
                                sb2.append("/c/");
                                sb2.append(profileActivity.f1);
                                String str14 = str10;
                                if (profileActivity.g1 != 0) {
                                    str14 = "/" + profileActivity.g1;
                                }
                                sb2.append(str14);
                                String sb3 = sb2.toString();
                                str4 = nd6.L0(2131748867);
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
                        dobVar.c(str3, E(str5, arrayList2, str4), profileActivity.G3 == -1 && !(!profileActivity.q1 && profileActivity.P3 == -1 && profileActivity.Q3 == -1) && profileActivity.V2 < 0);
                    } else if (i == profileActivity.J3) {
                        TLRPC.ChatFull chatFull = profileActivity.v2;
                        if (chatFull != null) {
                            TLRPC.ChannelLocation channelLocation = chatFull.location;
                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                dobVar.c(((TLRPC.TL_channelLocation) channelLocation).address, nd6.L0(2131753922), false);
                            }
                        }
                    } else if (i == profileActivity.U2) {
                        i3 = ((e) profileActivity).currentAccount;
                        TLRPC.User f = aec.h(i3).f();
                        dobVar.c((f == null || (str2 = f.phone) == null || str2.length() == 0) ? nd6.L0(2131747527) : yqb.k(new StringBuilder("+"), f.phone, o98.f()), nd6.L0(2131743881), true);
                        dobVar.setContentDescriptionValueFirst(false);
                    } else if (i == profileActivity.W2) {
                        i2 = ((e) profileActivity).currentAccount;
                        TLRPC.User f2 = aec.h(i2).f();
                        String L05 = nd6.L0(2131743297);
                        if (f2 == null || f2.usernames.size() <= 0) {
                            String p = nec.p(f2);
                            if (f2 == null || TextUtils.isEmpty(p)) {
                                L0 = nd6.L0(2131743284);
                                charSequence = L05;
                            } else {
                                L0 = b10.i("@", p);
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
                            L0 = (str == null || TextUtils.isEmpty(str)) ? nd6.L0(2131743284) : "@".concat(str);
                            charSequence = E(str, f2.usernames, L05);
                        }
                        dobVar.c(L0, charSequence, true);
                        dobVar.setContentDescriptionValueFirst(true);
                    }
                    z = false;
                }
                if (b2 != 0) {
                    Drawable drawable = dobVar.getContext().getDrawable(R.drawable.msg_input_gift);
                    int themedColor2 = profileActivity.getThemedColor(brb.V6);
                    RectF rectF2 = ProfileActivity.e7;
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    profileActivity.Z6 = drawable;
                    if (nec.c(profileActivity.w2)) {
                        dobVar.setImage(null);
                        dobVar.setImageClickListener(null);
                    } else {
                        dobVar.b(drawable, nd6.L0(2131749437));
                        dobVar.setImageClickListener(new ur8(profileActivity, (byte) 12));
                    }
                } else if (z) {
                    Drawable drawable2 = dobVar.getContext().getDrawable(R.drawable.header_qr_24);
                    int themedColor3 = profileActivity.getThemedColor(brb.v8);
                    RectF rectF3 = ProfileActivity.e7;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
                    profileActivity.a7 = drawable2;
                    dobVar.b(drawable2, nd6.L0(2131750401));
                    dobVar.setImageClickListener(new ur8(profileActivity, (byte) 12));
                } else {
                    dobVar.setImage(null);
                    dobVar.setImageClickListener(null);
                }
                dobVar.setTag(Integer.valueOf(i));
                dobVar.a.setLoading(profileActivity.t5);
                dobVar.b.setLoading(profileActivity.t5);
                break;
            case 3:
                t1 t1Var = (t1) view;
                if (i == profileActivity.K3) {
                    TLRPC.User user = profileActivity.w2.user;
                    if (user == null) {
                        user = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.w2.id));
                    }
                    t1Var.f(profileActivity.w2.about, nd6.L0(2131743388), profileActivity.s2 || !(user == null || !user.premium || profileActivity.w2.about == null));
                    break;
                } else if (i == profileActivity.L3) {
                    String str15 = profileActivity.v2.about;
                    while (str15.contains("\n\n\n")) {
                        str15 = str15.replace("\n\n\n", "\n\n");
                    }
                    t1Var.f(str15, nd6.L0(2131751392), de2.T(profileActivity.F2) && !profileActivity.F2.megagroup);
                    break;
                } else if (i == profileActivity.X2) {
                    TLRPC.UserFull userFull = profileActivity.w2;
                    if (userFull == null || !TextUtils.isEmpty(userFull.about)) {
                        TLRPC.UserFull userFull2 = profileActivity.w2;
                        t1Var.f(userFull2 == null ? nd6.L0(2131748501) : userFull2.about, nd6.L0(2131743388), profileActivity.getUserConfig().p());
                        TLRPC.UserFull userFull3 = profileActivity.w2;
                        profileActivity.A2 = userFull3 != null ? userFull3.about : null;
                    } else {
                        t1Var.f(nd6.L0(2131743388), nd6.L0(2131743387), false);
                        profileActivity.A2 = null;
                    }
                    t1Var.setMoreButtonDisabled(true);
                    break;
                }
                break;
            case 4:
            case 18:
            case 24:
                tnb tnbVar = (tnb) view;
                int i23 = brb.m6;
                int i24 = brb.G6;
                tnbVar.g(i23, i24);
                tnbVar.setTag(Integer.valueOf(i24));
                if (i == profileActivity.y4) {
                    int i25 = profileActivity.getMessagesController().b1(Integer.valueOf(fh3.h(profileActivity.i1))).ttl;
                    tnbVar.q(nd6.L0(2131748309), i25 == 0 ? nd6.L0(2131745057) : nd6.c0(i25), false, false);
                } else if (i == profileActivity.T4) {
                    tnbVar.k(nd6.L0(2131743534), false);
                    tnbVar.g(-1, brb.p7);
                } else if (i == profileActivity.z4) {
                    vn5 vn5Var = new vn5();
                    TLRPC.EncryptedChat b1 = profileActivity.getMessagesController().b1(Integer.valueOf(fh3.h(profileActivity.i1)));
                    byte[] bArr = b1.key_hash;
                    vn5Var.a = bArr;
                    if (bArr == null) {
                        byte[] bArr2 = b1.auth_key;
                        Typeface typeface = hm.a;
                        byte[] bArr3 = new byte[16];
                        System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                        vn5Var.a = bArr3;
                        b1.key_hash = bArr3;
                    }
                    vn5Var.invalidateSelf();
                    tnbVar.v(nd6.L0(2131751065), vn5Var, false);
                } else if (i == profileActivity.U4) {
                    tnbVar.g(-1, brb.o6);
                    if (profileActivity.F2.megagroup) {
                        tnbVar.k(nd6.L0(2131746356), false);
                    } else {
                        tnbVar.k(nd6.L0(2131746357), false);
                    }
                } else if (i == profileActivity.F4) {
                    TLRPC.ChatFull chatFull2 = profileActivity.v2;
                    TLRPC.Chat chat = profileActivity.F2;
                    if (chatFull2 != null) {
                        if (!de2.T(chat) || profileActivity.F2.megagroup) {
                            tnbVar.s(nd6.L0(2131752317), nd6.E(profileActivity.v2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.P4 + (-1));
                        } else {
                            tnbVar.s(nd6.L0(2131752223), nd6.E(profileActivity.v2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.P4 + (-1));
                        }
                    } else if (!de2.T(chat) || profileActivity.F2.megagroup) {
                        tnbVar.o(R.drawable.msg_groups, nd6.L0(2131752317), i != profileActivity.P4 + (-1));
                    } else {
                        tnbVar.o(R.drawable.msg_groups, nd6.L0(2131752223), i != profileActivity.P4 + (-1));
                    }
                } else if (i == profileActivity.G4) {
                    if (profileActivity.v2 != null) {
                        tnbVar.s(nd6.L0(2131744057), String.format("%d", Integer.valueOf(profileActivity.v2.requests_pending)), R.drawable.msg_requests, i != profileActivity.P4 - 1);
                    }
                } else if (i == profileActivity.H4) {
                    if (profileActivity.v2 != null) {
                        tnbVar.s(nd6.L0(2131752460), String.format("%d", Integer.valueOf(profileActivity.v2.admins_count)), R.drawable.msg_admins, i != profileActivity.P4 - 1);
                    } else {
                        tnbVar.o(R.drawable.msg_admins, nd6.L0(2131752460), i != profileActivity.P4 - 1);
                    }
                } else if (i == profileActivity.I4) {
                    tnbVar.o(R.drawable.msg_customize, nd6.L0(2131752462), i != profileActivity.P4 - 1);
                } else if (i == profileActivity.L4) {
                    i15 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c = ku0.g(i15).c(-profileActivity.f1);
                    i16 = ((e) profileActivity).currentAccount;
                    long i26 = ku0.g(i16).i(-profileActivity.f1);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i26 > 0) {
                        double d2 = i26 / 1.0E9d;
                        if (d2 > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) hm.o0((int) d2, 0));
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
                        spannableStringBuilder.append((CharSequence) "XTR ").append((CharSequence) h2b.I0(c, 0.777f, ' '));
                    }
                    tnbVar.s(nd6.L0(2131752224), jk1.L(h2b.b1(false, spannableStringBuilder, 0.7f, null), tnbVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_feature_paid, true);
                } else if (i == profileActivity.p4) {
                    tnbVar.g(brb.v6, brb.u6);
                    tnbVar.o(R.drawable.ai_model_add, nd6.L0(2131754299), false);
                    tnbVar.x = 17;
                    tnbVar.s = 61;
                } else if (i == profileActivity.J4) {
                    i14 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c2 = ku0.g(i14).c(profileActivity.e1);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (c2.amount > 0) {
                        spannableStringBuilder2.append((CharSequence) "XTR ").append((CharSequence) h2b.I0(c2, 0.777f, ' '));
                    }
                    tnbVar.s(nd6.L0(2131753072), jk1.L(h2b.b1(false, spannableStringBuilder2, 0.7f, null), tnbVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_premium_main, true);
                } else if (i == profileActivity.K4) {
                    i13 = ((e) profileActivity).currentAccount;
                    long i27 = ku0.g(i13).i(profileActivity.e1);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    if (i27 > 0) {
                        double d3 = i27 / 1.0E9d;
                        if (d3 > 1000.0d) {
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) hm.o0((int) d3, 0));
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
                    tnbVar.s(nd6.L0(2131753071), jk1.L(h2b.b1(false, spannableStringBuilder3, 0.7f, null), tnbVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.outline_gram_24, true);
                } else if (i == profileActivity.O4) {
                    if (profileActivity.v2 != null) {
                        String L06 = nd6.L0(2131752395);
                        TLRPC.ChatFull chatFull3 = profileActivity.v2;
                        tnbVar.s(L06, String.format("%d", Integer.valueOf(Math.max(chatFull3.banned_count, chatFull3.kicked_count))), R.drawable.msg_user_remove, i != profileActivity.P4 - 1);
                    } else {
                        tnbVar.o(R.drawable.msg_user_remove, nd6.L0(2131752395), i != profileActivity.P4 - 1);
                    }
                } else if (i == profileActivity.E4) {
                    tnbVar.g(i23, i24);
                    int i28 = i + 1;
                    tnbVar.o(R.drawable.msg_contact_add, nd6.L0(2131754394), profileActivity.P4 == -1 || (i28 >= profileActivity.C4 && i28 < profileActivity.D4));
                } else if (i == profileActivity.V3) {
                    tnbVar.k(nd6.L0(2131745295), true);
                } else if (i == profileActivity.a4) {
                    tnbVar.o(R.drawable.msg_contact_add, nd6.L0(2131754370), false);
                    tnbVar.g(i23, i24);
                } else if (i == profileActivity.X3) {
                    tnbVar.o(R.drawable.menu_reaction_delete_24, nd6.L0(2131751440), false);
                    tnbVar.g(brb.q7, brb.p7);
                } else if (i == profileActivity.Y3) {
                    TLRPC.Chat N02 = profileActivity.getMessagesController().N0(Long.valueOf(-profileActivity.k5));
                    if (N02 == null || !de2.w(2, N02)) {
                        tnbVar.o(R.drawable.msg_report, nd6.L0(2131745906), false);
                    } else {
                        tnbVar.o(R.drawable.msg_block2, nd6.L0(2131745905), false);
                    }
                    tnbVar.g(brb.q7, brb.p7);
                } else if (i == profileActivity.W3) {
                    tnbVar.k(nd6.L0(2131745881), false);
                    int i29 = brb.p7;
                    tnbVar.g(-1, i29);
                    tnbVar.g(-1, i29);
                } else if (i == profileActivity.h3) {
                    tnbVar.u(nd6.L0(2131748776), nd6.j0(), false, R.drawable.msg2_language, false);
                    tnbVar.setImageLeft(23);
                } else if (i == profileActivity.g3) {
                    tnbVar.o(R.drawable.msg2_notifications, nd6.L0(2131747617), true);
                } else if (i == profileActivity.i3) {
                    tnbVar.o(R.drawable.msg2_secret, nd6.L0(2131746468), true);
                } else if (i == profileActivity.j3) {
                    tnbVar.o(R.drawable.msg2_data, nd6.L0(2131751610), true);
                } else if (i == profileActivity.k3) {
                    tnbVar.o(R.drawable.msg2_discussion, nd6.L0(2131752143), true);
                } else if (i == profileActivity.l3) {
                    tnbVar.o(R.drawable.msg2_folder, nd6.L0(2131750624), true);
                } else if (i == profileActivity.n3) {
                    tnbVar.o(R.drawable.msg2_sticker, nd6.L0(2131744482), true);
                } else if (i == profileActivity.m3) {
                    tnbVar.o(R.drawable.msg2_battery, nd6.L0(2131746763), true);
                } else if (i == profileActivity.r3) {
                    tnbVar.o(R.drawable.msg2_ask_question, nd6.L0(2131753947), true);
                } else if (i == profileActivity.s3) {
                    tnbVar.o(R.drawable.msg2_help, nd6.L0(2131743863), true);
                } else if (i == profileActivity.t3) {
                    tnbVar.o(R.drawable.msg2_policy, nd6.L0(2131746480), false);
                } else if (i == profileActivity.w3) {
                    tnbVar.k(nd6.L0(2131751546), true);
                } else if (i == profileActivity.x3) {
                    tnbVar.k(nd6.L0(2131751547), true);
                } else if (i == profileActivity.y3) {
                    tnbVar.k(nd6.L0(2131751583), profileActivity.z3 != -1);
                } else if (i == profileActivity.z3) {
                    tnbVar.k("Switch Backend", false);
                } else if (i == profileActivity.o3) {
                    tnbVar.o(R.drawable.msg2_devices, nd6.L0(2131751388), true);
                } else if (i == profileActivity.P2) {
                    profileActivity.W.K(86);
                    profileActivity.W.G();
                    tnbVar.p(nd6.L0(2131745212), profileActivity.W, false);
                    tnbVar.g(brb.v6, brb.u6);
                    tnbVar.getImageView().setPadding(0, 0, 0, hm.L(8.0f));
                    tnbVar.setImageLeft(12);
                    profileActivity.N2 = tnbVar;
                } else if (i == profileActivity.b4) {
                    tnbVar.o(R.drawable.msg_contact_add, nd6.L0(2131753012), false);
                    tnbVar.g(brb.v6, brb.u6);
                } else if (i == profileActivity.d4) {
                    tnbVar.o(R.drawable.msg_groups_create, nd6.L0(2131754365), false);
                } else if (i == profileActivity.f4) {
                    tnbVar.p(nd6.L0(2131743852), new vm(hm.L(24.0f), hm.L(24.0f), nn8.d().f), true);
                    tnbVar.setImageLeft(23);
                } else if (i == profileActivity.g4) {
                    i12 = ((e) profileActivity).currentAccount;
                    e0b t = e0b.t(i12);
                    long j = t.m().amount;
                    String L07 = nd6.L0(2131748326);
                    CharSequence charSequence2 = str10;
                    if (t.e) {
                        charSequence2 = str10;
                        if (j > 0) {
                            charSequence2 = h2b.H0(t.m(), 0.85f, ' ');
                        }
                    }
                    tnbVar.t(L07, charSequence2, new vm(hm.L(24.0f), hm.L(24.0f), nn8.d().h), true);
                    tnbVar.setImageLeft(23);
                } else if (i == profileActivity.h4) {
                    i11 = ((e) profileActivity).currentAccount;
                    e0b I = e0b.I(i11);
                    long j2 = I.m().amount;
                    String L08 = nd6.L0(2131748022);
                    CharSequence charSequence3 = str10;
                    if (I.e) {
                        charSequence3 = str10;
                        if (j2 > 0) {
                            charSequence3 = h2b.H0(I.m(), 0.85f, ' ');
                        }
                    }
                    tnbVar.s(L08, charSequence3, R.drawable.settings_gram_24, true);
                    tnbVar.setImageLeft(23);
                } else if (i == profileActivity.i4) {
                    tnbVar.o(R.drawable.menu_shop, nd6.L0(2131743873), true);
                    tnbVar.setImageLeft(23);
                } else if (i == profileActivity.j4) {
                    tnbVar.o(R.drawable.menu_gift, nd6.L0(2131745335), false);
                    tnbVar.setImageLeft(23);
                } else {
                    i5 = profileActivity.botPermissionLocation;
                    if (i == i5) {
                        String L09 = nd6.L0(2131752958);
                        tr0 tr0Var = profileActivity.t2;
                        boolean z14 = tr0Var != null && tr0Var.f();
                        int themedColor4 = profileActivity.getThemedColor(brb.lk);
                        i10 = profileActivity.botPermissionBiometry;
                        tnbVar.m(L09, z14, R.drawable.filled_access_location, themedColor4, i10 != -1);
                    } else {
                        i6 = profileActivity.botPermissionBiometry;
                        if (i == i6) {
                            String L010 = nd6.L0(2131752960);
                            up0 up0Var = profileActivity.u2;
                            tnbVar.m(L010, up0Var != null && up0Var.e, R.drawable.filled_access_fingerprint, profileActivity.getThemedColor(brb.ok), false);
                        } else {
                            i7 = profileActivity.botPermissionEmojiStatus;
                            if (i == i7) {
                                String L011 = nd6.L0(2131752959);
                                TLRPC.UserFull userFull4 = profileActivity.w2;
                                boolean z15 = userFull4 != null && userFull4.bot_can_manage_emoji_status;
                                int themedColor5 = profileActivity.getThemedColor(brb.jk);
                                i8 = profileActivity.botPermissionLocation;
                                if (i8 == -1) {
                                    i9 = profileActivity.botPermissionBiometry;
                                    if (i9 == -1) {
                                        z3 = false;
                                        tnbVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                                    }
                                }
                                z3 = true;
                                tnbVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                            }
                        }
                    }
                }
                asb.U(tnbVar.c, brb.I6, profileActivity.A0);
                break;
            case 6:
                zq7 zq7Var = (zq7) view;
                if (i == profileActivity.O3) {
                    i17 = ((e) profileActivity).currentAccount;
                    SharedPreferences x1 = ye7.x1(i17);
                    long j3 = profileActivity.i1;
                    if (j3 == 0) {
                        j3 = profileActivity.e1;
                        if (j3 == 0) {
                            j3 = -profileActivity.f1;
                        }
                    }
                    String p2 = nr7.p(j3, profileActivity.g1, false);
                    boolean z16 = x1.getBoolean("custom_" + p2, false);
                    boolean contains = x1.contains("notify2_" + p2);
                    int g = ow6.g("notify2_", p2, x1, 0);
                    int g2 = ow6.g("notifyuntil_", p2, x1, 0);
                    if (g == 3 && g2 != Integer.MAX_VALUE) {
                        int currentTime = g2 - profileActivity.getConnectionsManager().getCurrentTime();
                        if (currentTime <= 0) {
                            str11 = z16 ? nd6.L0(2131747613) : nd6.L0(2131747587);
                            z5 = true;
                        } else {
                            if (currentTime < 3600) {
                                str11 = nd6.Y(2131742464, "WillUnmuteIn", nd6.G(currentTime / 60, "Minutes", new Object[0]));
                            } else if (currentTime < 86400) {
                                str11 = nd6.Y(2131742464, "WillUnmuteIn", nd6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                            } else if (currentTime < 31536000) {
                                str11 = nd6.Y(2131742464, "WillUnmuteIn", nd6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                            }
                            z5 = false;
                        }
                    } else if (g == 0) {
                        if (!contains) {
                            z4 = profileActivity.getNotificationsController().w(j3);
                            if (z4) {
                                L03 = nd6.L0(2131747589);
                            } else if (z16) {
                                str11 = nd6.L0(2131747613);
                                z5 = z4;
                            } else {
                                L03 = nd6.L0(2131747587);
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
                        if (g != 1) {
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
                        str11 = nd6.L0(2131747589);
                    }
                    if (hashSet != null && !hashSet.isEmpty()) {
                        str11 = String.format(Locale.US, nd6.J0(hashSet.size(), "NotificationTopicExceptionsDesctription"), str11, Integer.valueOf(hashSet.size()));
                    }
                    String str16 = str11;
                    zq7Var.setAnimationsEnabled(profileActivity.w5);
                    zq7Var.b(nd6.L0(2131747619), str16, 0, z5, 0, false, profileActivity.l4 >= 0, false);
                    break;
                }
                break;
            case 7:
                view.setTag(Integer.valueOf(i));
                break;
            case 8:
                xdc xdcVar = (xdc) view;
                try {
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = profileActivity.Z4;
                    chatParticipant = !isEmpty ? (TLRPC.ChatParticipant) arrayList5.get(((Integer) arrayList.get(i - profileActivity.C4)).intValue()) : (TLRPC.ChatParticipant) arrayList5.get(i - profileActivity.C4);
                } catch (Exception e) {
                    fd4.f(e);
                }
                if (chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str17 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = nd6.L0(2131752365);
                            }
                            z9 = false;
                            z10 = true;
                            z11 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = nd6.L0(2131752463);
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
                                str18 = nd6.L0(2131752365);
                            }
                            str9 = str18;
                            z6 = false;
                            z7 = true;
                            z8 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = nd6.L0(2131752463);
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
                    TLRPC.User Y15 = profileActivity.getMessagesController().Y1(Long.valueOf(chatParticipant.user_id));
                    xdcVar.a(str9, z7, z8, nec.D(Y15) && de2.h(profileActivity.getMessagesController().N0(Long.valueOf(profileActivity.f1))), new mu5(this, Y15, str9, z7, z8, z6, (byte) 1));
                    xdcVar.e(Y15, i != profileActivity.D4 + (-1));
                    break;
                }
                break;
            case 12:
                view.requestLayout();
                break;
            case 15:
                zea zeaVar = (zea) view;
                if (i == profileActivity.d3) {
                    zeaVar.setType(1);
                    break;
                } else if (i == profileActivity.b3) {
                    zeaVar.setType(0);
                    break;
                } else if (i == profileActivity.Z2) {
                    zeaVar.setType(2);
                    break;
                }
                break;
            case 17:
                ((job) view).setText(nd6.L0(2131753115));
                break;
            case 20:
                ((xnb) view).f(nd6.L0(2131747619), !profileActivity.getMessagesController().p2(profileActivity.a(), profileActivity.g1), false);
                break;
            case 21:
                gx8 gx8Var = (gx8) view;
                TLRPC.UserFull userFull5 = profileActivity.w2;
                gx8Var.a(userFull5 != null ? userFull5.business_location : null, profileActivity.N3 < 0 && !profileActivity.s1);
                break;
            case 22:
                bx8 bx8Var = (bx8) view;
                bx8Var.setOnTimezoneSwitchClick(new zt8(this, (byte) 2));
                TLRPC.UserFull userFull6 = profileActivity.w2;
                bx8Var.a(userFull6 != null ? userFull6.business_work_hours : null, profileActivity.W4, profileActivity.X4, (profileActivity.N3 < 0 && !profileActivity.s1) || profileActivity.Q3 >= 0);
                break;
            case 23:
                jv8 jv8Var = (jv8) view;
                TLRPC.Chat N03 = profileActivity.getMessagesController().N0(Long.valueOf(profileActivity.w2.personal_channel_id));
                iv8 iv8Var = profileActivity.x2;
                jv8Var.a(iv8Var != null ? iv8Var.d : null, N03);
                break;
            case 26:
                job jobVar = (job) view;
                jobVar.setLinkTextRippleColor(null);
                int i30 = profileActivity.S3;
                if (i != i30 || profileActivity.m4 < 0) {
                    if (i == profileActivity.q4) {
                        jobVar.setFixedSize(0);
                        jobVar.setText(nd6.L0(2131754268));
                        break;
                    } else if (i == i30) {
                        profileActivity.getMessagesController().c2(profileActivity.a());
                        TLRPC.UserFull userFull7 = profileActivity.w2;
                        if (userFull7 != null) {
                            botVerification = userFull7.bot_verification;
                        } else {
                            TLRPC.ChatFull chatFull4 = profileActivity.v2;
                            botVerification = chatFull4 != null ? chatFull4.bot_verification : null;
                        }
                        Long valueOf = (userFull7 == null || !TLObject.hasFlag(userFull7.flags2, 33554432)) ? null : Long.valueOf(profileActivity.w2.bot_manager_id);
                        TLRPC.UserFull userFull8 = profileActivity.w2;
                        TLRPC.PeerSettings peerSettings = userFull8 != null ? userFull8.settings : null;
                        TLRPC.User Y16 = (peerSettings == null || peerSettings.bot_inviter_id == 0) ? null : profileActivity.getMessagesController().Y1(Long.valueOf(peerSettings.bot_inviter_id));
                        TLRPC.User Y17 = (peerSettings == null || peerSettings.bot_owner_id == 0) ? null : profileActivity.getMessagesController().Y1(Long.valueOf(peerSettings.bot_owner_id));
                        if (profileActivity.l4 >= 0 || botVerification != null || valueOf != null || Y16 != null || Y17 != null) {
                            jobVar.setFixedSize(0);
                            TLRPC.User Y18 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1));
                            boolean z17 = Y18 != null && Y18.bot && Y18.bot_can_edit;
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                            if (profileActivity.l4 >= 0) {
                                spannableStringBuilder4.append(hm.P2(nd6.L0(z17 ? 2131746400 : 2131746402), new z58((byte) 4, (Object) this, z17)));
                                if (botVerification != null || valueOf != null) {
                                    spannableStringBuilder4.append("\n\n\n");
                                }
                            }
                            if (botVerification != null) {
                                spannableStringBuilder4.append("x");
                                spannableStringBuilder4.setSpan(new hn(botVerification.icon, jobVar.getTextView().getPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                spannableStringBuilder4.append(" ");
                                SpannableString spannableString2 = new SpannableString(s67.h0(botVerification.description, false));
                                try {
                                    hm.c(spannableString2, 1, false, false);
                                    for (URLSpan uRLSpan : (URLSpan[]) spannableString2.getSpans(0, spannableString2.length(), URLSpan.class)) {
                                        int spanStart = spannableString2.getSpanStart(uRLSpan);
                                        int spanEnd = spannableString2.getSpanEnd(uRLSpan);
                                        String url = uRLSpan.getURL();
                                        spannableString2.removeSpan(uRLSpan);
                                        spannableString2.setSpan(new cu8(this, url, url), spanStart, spanEnd, 33);
                                    }
                                } catch (Exception e2) {
                                    fd4.f(e2);
                                }
                                spannableStringBuilder4.append((CharSequence) spannableString2);
                            } else if (valueOf != null && (Y1 = profileActivity.getMessagesController().Y1(valueOf)) != null) {
                                int length = spannableStringBuilder4.length();
                                spannableStringBuilder4.append("</>");
                                spannableStringBuilder4.setSpan(new do2(R.drawable.managed_bot), length, spannableStringBuilder4.length(), 33);
                                spannableStringBuilder4.append(" ");
                                spannableStringBuilder4.append(hm.M2(nd6.Z(2131746404, nec.p(Y1)), brb.Xc, profileActivity.A0, new lr8(this, valueOf, (byte) 13), false));
                            }
                            if (Y16 != null || Y17 != null) {
                                if (spannableStringBuilder4.length() > 0) {
                                    spannableStringBuilder4.append("\n\n");
                                }
                                if (Y16 != null) {
                                    final long j4 = Y16.id;
                                    spannableStringBuilder4.append(hm.M2(nd6.Z(2131746407, nec.r(Y16)), brb.Xc, profileActivity.A0, new Runnable(this) { // from class: au8
                                        public final /* synthetic */ lu8 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b2;
                                            long j5 = j4;
                                            lu8 lu8Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    lu8Var.e.presentFragment(ProfileActivity.S2(j5));
                                                    break;
                                                default:
                                                    lu8Var.e.presentFragment(ProfileActivity.S2(j5));
                                                    break;
                                            }
                                        }
                                    }, false));
                                }
                                if (Y17 != null) {
                                    if (Y16 != null) {
                                        spannableStringBuilder4.append("\n");
                                    }
                                    final long j5 = Y17.id;
                                    final byte b3 = 1;
                                    spannableStringBuilder4.append(hm.M2(nd6.Z(2131746408, nec.r(Y17)), brb.Xc, profileActivity.A0, new Runnable(this) { // from class: au8
                                        public final /* synthetic */ lu8 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b32 = b3;
                                            long j52 = j5;
                                            lu8 lu8Var = this.b;
                                            switch (b32) {
                                                case 0:
                                                    lu8Var.e.presentFragment(ProfileActivity.S2(j52));
                                                    break;
                                                default:
                                                    lu8Var.e.presentFragment(ProfileActivity.S2(j52));
                                                    break;
                                            }
                                        }
                                    }, false));
                                }
                            }
                            jobVar.setLinkTextRippleColor(Integer.valueOf(brb.p1(0.2f, profileActivity.getThemedColor(brb.B6))));
                            jobVar.setText(spannableStringBuilder4);
                            break;
                        } else {
                            jobVar.setFixedSize(14);
                            jobVar.setText(null);
                            break;
                        }
                    } else if (i == profileActivity.U3) {
                        TLRPC.User Y19 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1));
                        if (Y19 == null || !Y19.bot || !Y19.bot_can_edit) {
                            jobVar.setFixedSize(0);
                            String r = nec.r(Y19);
                            TLRPC.UserFull userFull9 = profileActivity.w2;
                            jobVar.setText(nd6.Z(2131746410, r, cc.J0((userFull9 == null || (starrefprogram = userFull9.starref_program) == null) ? 0 : starrefprogram.commission_permille)));
                            break;
                        } else {
                            jobVar.setFixedSize(0);
                            String r2 = nec.r(Y19);
                            TLRPC.UserFull userFull10 = profileActivity.w2;
                            jobVar.setText(nd6.Z(2131746409, r2, cc.J0((userFull10 == null || (starrefprogram2 = userFull10.starref_program) == null) ? 0 : starrefprogram2.commission_permille)));
                            break;
                        }
                    }
                } else {
                    jobVar.setFixedSize(0);
                    jobVar.setText(nd6.L0(2131754269));
                    break;
                }
                break;
            case 27:
                zb zbVar = (zb) view;
                zbVar.a(profileActivity.getThemedColor(brb.lk), R.drawable.filled_affiliate, nd6.L0(2131746411), null);
                TLRPC.UserFull userFull11 = profileActivity.w2;
                if (userFull11 != null && (starrefprogram3 = userFull11.starref_program) != null) {
                    str12 = cc.J0(starrefprogram3.commission_permille);
                }
                zbVar.setPercent(str12);
                break;
            case 32:
                TextView textView = (TextView) view;
                textView.setPadding(hm.L(16.0f), hm.L(10.0f), hm.L(16.0f), hm.L(10.0f));
                if (i == profileActivity.r4) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("⚠️");
                    do2 do2Var = new do2(R.drawable.round_warn);
                    do2Var.d(hm.L(1.0f));
                    do2Var.y = brb.v0(brb.nk, profileActivity.A0);
                    profileActivity.c7 = do2Var;
                    spannableStringBuilder5.setSpan(do2Var, 0, spannableStringBuilder5.length(), 33);
                    spannableStringBuilder5.append((CharSequence) " ");
                    spannableStringBuilder5.append((CharSequence) nd6.Z(2131746316, nec.l(profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1)))));
                    textView.setText(spannableStringBuilder5);
                    break;
                }
                break;
            case 33:
                gp2 gp2Var = (gp2) view;
                if (profileActivity.F2 != null) {
                    i19 = ((e) profileActivity).currentAccount;
                    gp2Var.a(i19, profileActivity.getMessagesController().N0(Long.valueOf(profileActivity.F2.linked_community_id)));
                    break;
                } else if (profileActivity.e1 != 0 && (Y12 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1))) != null) {
                    i18 = ((e) profileActivity).currentAccount;
                    gp2Var.a(i18, profileActivity.getMessagesController().N0(Long.valueOf(Y12.linked_community_id)));
                    break;
                }
                break;
            case 35:
                nc D0 = profileActivity.getMessagesController().D0();
                int i31 = i - profileActivity.n4;
                TL_agent.settings settingsVar = D0.d;
                if (settingsVar != null && i31 >= 0 && i31 < settingsVar.keys.size()) {
                    String str19 = D0.d.keys.get(i31).provider;
                    ((dd) view).a(D0.d(str19), str19, true, TextUtils.equals(str19, D0.d.active_provider), false, true);
                    break;
                }
                break;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View fh5Var;
        View view;
        View hu8Var;
        View view2;
        int i2;
        byte b = 0;
        Context context = this.c;
        ProfileActivity profileActivity = this.e;
        switch (i) {
            case 1:
                fh5Var = new fh5(this.c, brb.L6, 18, 7, false, profileActivity.A0);
                break;
            case 2:
            case 19:
            case op7.S /* 30 */:
                eu8 eu8Var = new eu8(18, profileActivity.A0, this.c, i == 30, i == 19);
                eu8Var.setContentDescriptionValueFirst(true);
                view = eu8Var;
                fh5Var = view;
                break;
            case 3:
                fu8 fu8Var = new fu8(this, context, profileActivity, profileActivity.A0);
                profileActivity.o6 = fu8Var;
                view2 = fu8Var;
                fh5Var = view2;
                break;
            case 4:
                view2 = new ha2(this, context, profileActivity.A0);
                fh5Var = view2;
                break;
            case 5:
                View oq3Var = new oq3(context, profileActivity.A0);
                oq3Var.setPadding(hm.L(20.0f), hm.L(4.0f), 0, 0);
                fh5Var = oq3Var;
                break;
            case 6:
                fh5Var = new gu8(context, 18, 70, false, profileActivity.A0);
                break;
            case 7:
                fh5Var = new kfa(context, (mk9) null);
                break;
            case 8:
                view = new xdc(profileActivity.E4 == -1 ? 9 : 6, 0, profileActivity.A0, this.c, true, false);
                fh5Var = view;
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                job jobVar = new job(10, profileActivity.A0, context);
                jobVar.getTextView().setGravity(1);
                asb.X(jobVar.getTextView(), brb.A6, profileActivity.A0);
                jobVar.getTextView().setMovementMethod(null);
                jobVar.setText(hm.C0());
                jobVar.getTextView().setPadding(0, hm.L(14.0f), 0, hm.L(14.0f));
                fh5Var = jobVar;
                break;
            case 11:
            case 31:
                hu8Var = new hu8(context, hm.L(i == 31 ? 12.0f : 6.0f));
                hu8Var.setTag(-33024);
                fh5Var = hu8Var;
                break;
            case 12:
                hu8Var = new iu8(this, context);
                hu8Var.setBackground(new ColorDrawable(0));
                hu8Var.setTag(-33024);
                fh5Var = hu8Var;
                break;
            case 13:
                if (profileActivity.O.getParent() != null) {
                    ((ViewGroup) profileActivity.O.getParent()).removeView(profileActivity.O);
                }
                View view3 = profileActivity.O;
                view3.setTag(-33024);
                fh5Var = view3;
                break;
            case 15:
                view2 = new ku8(this, context, profileActivity.A0);
                fh5Var = view2;
                break;
            case 17:
                fh5Var = new job(context, profileActivity.A0);
                break;
            case 18:
            case 24:
                View qx8Var = new qx8(i == 18 ? (byte) 0 : (byte) 1, profileActivity.A0, context);
                asb.h(brb.d6, profileActivity.A0, qx8Var);
                fh5Var = qx8Var;
                break;
            case 20:
                fh5Var = new xnb(18, profileActivity.A0, context, false);
                break;
            case 21:
                View gx8Var = new gx8(context, profileActivity.A0);
                asb.h(brb.d6, profileActivity.A0, gx8Var);
                fh5Var = gx8Var;
                break;
            case 22:
                View ju8Var = new ju8(context, profileActivity.A0);
                asb.h(brb.d6, profileActivity.A0, ju8Var);
                fh5Var = ju8Var;
                break;
            case 23:
                fh5Var = new bu8(profileActivity);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                c61 c61Var = new c61(profileActivity.A0, context, true);
                c61Var.f();
                c61Var.i(nd6.M0(2131746403, null), false, true);
                c61Var.setOnClickListener(new zt8(this, r6));
                frameLayout.addView(c61Var, dve.d(-1, 48.0f, op7.D1, 18.0f, 14.0f, 18.0f, 14.0f));
                asb.h(brb.d6, profileActivity.A0, frameLayout);
                view2 = frameLayout;
                fh5Var = view2;
                break;
            case 26:
                fh5Var = new job(context, profileActivity.A0);
                break;
            case 27:
                fh5Var = new zb(context, profileActivity.A0);
                break;
            case 28:
                View w72Var = new w72(context, (byte) 21);
                w72Var.setTag(-33024);
                fh5Var = w72Var;
                break;
            case 32:
                fh5Var = new wu8(profileActivity, context);
                break;
            case 33:
                fh5Var = new gp2(context, profileActivity.A0);
                break;
            case 34:
                FrameLayout frameLayout2 = new FrameLayout(context);
                c61 c61Var2 = new c61(profileActivity.A0, context, true);
                c61Var2.f();
                c61Var2.i(nd6.M0(2131754298, null), false, true);
                c61Var2.setOnClickListener(new zt8(this, b));
                frameLayout2.addView(c61Var2, dve.d(-1, 48.0f, op7.D1, 18.0f, 10.0f, 18.0f, 10.0f));
                frameLayout2.setBackgroundColor(brb.v0(brb.d6, profileActivity.A0));
                view2 = frameLayout2;
                fh5Var = view2;
                break;
            case 35:
                i2 = ((e) profileActivity).currentAccount;
                fh5Var = new dd(i2, profileActivity.A0, context);
                break;
        }
        if (i != 13) {
            fh5Var.setLayoutParams(new ja9(-1, -2));
        }
        return new e99(fh5Var);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        View view = xa9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.O) {
            profileActivity.Q = true;
        }
        if (view instanceof dob) {
            ((dob) view).a.setLoading(profileActivity.t5);
            ((dob) view).b.setLoading(profileActivity.t5);
        }
    }

    @Override // aa9
    public final void z(xa9 xa9Var) {
        View view = xa9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.O) {
            profileActivity.Q = false;
        }
    }
}

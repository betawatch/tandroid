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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lv8 extends qa9 {
    public final Context c;
    public final HashMap d = new HashMap();
    public final /* synthetic */ ProfileActivity e;

    public lv8(ProfileActivity profileActivity, Context context) {
        this.e = profileActivity;
        this.c = context;
    }

    @Override // xa9
    public final void A(ub9 ub9Var) {
        int b = ub9Var.b();
        ProfileActivity profileActivity = this.e;
        if (b == profileActivity.P2) {
            profileActivity.N2 = null;
        }
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        ProfileActivity profileActivity = this.e;
        if (profileActivity.g3 != -1) {
            int b = ub9Var.b();
            if (b != profileActivity.g3 && b != profileActivity.U2 && b != profileActivity.i3 && b != profileActivity.h3 && b != profileActivity.W2 && b != profileActivity.X2 && b != profileActivity.A3 && b != profileActivity.j3 && b != profileActivity.k3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.l3 && b != profileActivity.n3 && b != profileActivity.s3 && b != profileActivity.t3 && b != profileActivity.w3 && b != profileActivity.x3 && b != profileActivity.y3 && b != profileActivity.z3 && b != profileActivity.P2 && b != profileActivity.d4 && b != profileActivity.f4 && b != profileActivity.j4 && b != profileActivity.i4 && b != profileActivity.m3 && b != profileActivity.V2 && b != profileActivity.R2 && b != profileActivity.g4 && b != profileActivity.h4 && b != profileActivity.o4) {
                return false;
            }
        } else {
            View view = ub9Var.a;
            if (view instanceof tec) {
                Object currentObject = ((tec) view).getCurrentObject();
                if ((currentObject instanceof TLRPC.User) && jfc.D((TLRPC.User) currentObject)) {
                    return false;
                }
            }
            int i = ub9Var.f;
            if (i == 1 || i == 5 || i == 7 || i == 11 || i == 31 || i == 28 || i == 12 || i == 13 || i == 9 || i == 10 || i == 25 || i == 32) {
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
                    SpannableString spannableString = new SpannableString(b00.i("@", tL_username.username));
                    HashMap hashMap = this.d;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                    if (clickableSpan == null) {
                        dv8 dv8Var = new dv8(this, tL_username, tL_username.username);
                        hashMap.put(tL_username, dv8Var);
                        clickableSpan = dv8Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new kp4(xrb.Xc, this.e.A0), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = xd6.M0(2131743315, null);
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

    @Override // xa9
    public final int b() {
        return this.e.O2;
    }

    @Override // xa9
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        ProfileActivity profileActivity = this.e;
        if (i == profileActivity.E3 || i == profileActivity.w4 || i == profileActivity.f3 || i == profileActivity.T2 || i == profileActivity.q3 || i == profileActivity.v3 || i == profileActivity.q4) {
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
        if (i == profileActivity.t4 || i == profileActivity.u4 || i == profileActivity.W3 || i == profileActivity.Y3 || i == profileActivity.X3 || i == profileActivity.A4 || i == profileActivity.B4 || i == profileActivity.C4 || i == profileActivity.D4 || i == profileActivity.J4 || i == profileActivity.z4 || i == profileActivity.P4 || i == profileActivity.O4 || i == profileActivity.V3 || i == profileActivity.g3 || i == profileActivity.i3 || i == profileActivity.h3 || i == profileActivity.j3 || i == profileActivity.k3 || i == profileActivity.r3 || i == profileActivity.o3 || i == profileActivity.l3 || i == profileActivity.n3 || i == profileActivity.s3 || i == profileActivity.t3 || i == profileActivity.w3 || i == profileActivity.x3 || i == profileActivity.y3 || i == profileActivity.z3 || i == profileActivity.P2 || i == profileActivity.d4 || i == profileActivity.b4 || i == profileActivity.a4 || i == profileActivity.m3 || i == profileActivity.j4 || i == profileActivity.i4 || i == profileActivity.E4 || i == profileActivity.F4 || i == profileActivity.G4) {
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
        if (i == profileActivity.Q4 || i == profileActivity.K4 || i == profileActivity.p4 || i == profileActivity.v4 || i == profileActivity.e3 || i == profileActivity.p3 || i == profileActivity.u3 || i == profileActivity.Q2 || i == profileActivity.c3 || i == profileActivity.Y2 || i == profileActivity.k4 || i == profileActivity.Z3 || i == profileActivity.c4 || i == profileActivity.S2 || i == profileActivity.a3 || i == profileActivity.I4 || i == profileActivity.s4 || i == profileActivity.H4 || i == profileActivity.n4) {
            return 7;
        }
        if (i >= profileActivity.x4 && i < profileActivity.y4) {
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
        if (i == profileActivity.N4) {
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
        if (i == profileActivity.S3 || i == profileActivity.U3) {
            return 26;
        }
        if (i == profileActivity.m4) {
            return 32;
        }
        if (i == profileActivity.o4) {
            return 33;
        }
        if (i == profileActivity.T3) {
            return 27;
        }
        return (i == profileActivity.F3 || i == profileActivity.G3) ? 28 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:292:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x100a  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x100e  */
    /* JADX WARN: Removed duplicated region for block: B:745:0x10ae  */
    /* JADX WARN: Removed duplicated region for block: B:748:0x10c2  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x10eb  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x111d  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x10b4  */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        int i2;
        String L0;
        CharSequence charSequence;
        String str;
        int i3;
        String str2;
        String str3;
        String str4;
        boolean z2;
        String str5;
        String str6;
        boolean z3;
        boolean z4;
        boolean z5;
        TLRPC.TL_username tL_username;
        String str7;
        int i4;
        CharSequence h0;
        String L02;
        String str8;
        boolean z6;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z7;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z8;
        int i14;
        int i15;
        int i16;
        boolean z9;
        int i17;
        boolean z10;
        String L03;
        boolean z11;
        String str9;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        TL_payments.starRefProgram starrefprogram;
        TL_payments.starRefProgram starrefprogram2;
        TL_bots.BotVerification botVerification;
        boolean z18;
        TLRPC.User user;
        TLRPC.User X1;
        TL_payments.starRefProgram starrefprogram3;
        TLRPC.User X12;
        int i18;
        int i19;
        ProfileActivity profileActivity = this.e;
        ArrayList arrayList = profileActivity.V4;
        HashSet hashSet = profileActivity.n5;
        int i20 = ub9Var.f;
        View view = ub9Var.a;
        String str10 = "";
        String str11 = null;
        r12 = null;
        String str12 = null;
        TLRPC.ChatParticipant chatParticipant = null;
        switch (i20) {
            case 1:
                oh5 oh5Var = (oh5) view;
                if (i == profileActivity.E3) {
                    if (!gd2.T(profileActivity.F2) || profileActivity.F2.megagroup || profileActivity.L3 == -1) {
                        oh5Var.setText(xd6.L0(2131748943));
                    } else {
                        oh5Var.setText(xd6.L0(2131745947));
                    }
                } else if (i == profileActivity.w4) {
                    oh5Var.setText(xd6.L0(2131752341));
                } else if (i == profileActivity.f3) {
                    oh5Var.setText(xd6.L0(2131745703));
                } else if (i == profileActivity.T2) {
                    oh5Var.setText(xd6.L0(2131754705));
                } else if (i == profileActivity.q3) {
                    oh5Var.setText(xd6.L0(2131745199));
                } else if (i == profileActivity.v3) {
                    oh5Var.setText(xd6.L0(2131745206));
                } else if (i == profileActivity.q4) {
                    oh5Var.setText(xd6.L0(2131752981));
                }
                int themedColor = profileActivity.getThemedColor(xrb.L6);
                RectF rectF = ProfileActivity.Z6;
                oh5Var.setTextColor(themedColor);
                break;
            case 2:
            case 19:
            case lq7.S /* 30 */:
                zob zobVar = (zob) view;
                if (i == profileActivity.V2) {
                    TLRPC.UserFull Y1 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                    if (Y1 != null && Y1.birthday != null) {
                        boolean d = pj0.d(Y1);
                        TL_account.TL_birthday tL_birthday = Y1.birthday;
                        boolean z19 = (tL_birthday.flags & 1) != 0;
                        int years = z19 ? Period.between(LocalDate.of(tL_birthday.year, tL_birthday.month, tL_birthday.day), LocalDate.now()).getYears() : -1;
                        String c0 = UserInfoActivity.c0(Y1.birthday);
                        zobVar.c(bw3.p(z19 ? xd6.G(years, d ? "ProfileBirthdayTodayValueYear" : "ProfileBirthdayValueYear", c0) : xd6.Z(d ? 2131746442 : 2131746439, c0), zobVar.a, new m85((Object) this, (Object) ub9Var, i, (byte) 27)), xd6.L0(d ? 2131746443 : 2131746445), (!profileActivity.q1 && profileActivity.P3 == -1 && profileActivity.Q3 == -1) ? false : true);
                        if (!profileActivity.s1 && d && !profileActivity.getMessagesController().N3()) {
                            z6 = true;
                            z5 = z6;
                            z4 = false;
                        }
                    }
                    z6 = false;
                    z5 = z6;
                    z4 = false;
                } else {
                    if (i == profileActivity.H3) {
                        TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                        if (X13 != null) {
                            if (!TextUtils.isEmpty(profileActivity.i5)) {
                                L02 = irb.l(new StringBuilder("+"), profileActivity.i5, ka8.f());
                                str8 = profileActivity.i5;
                            } else if (!TextUtils.isEmpty(X13.phone)) {
                                String l = irb.l(new StringBuilder("+"), X13.phone, ka8.f());
                                str8 = X13.phone;
                                L02 = l;
                            }
                            boolean z20 = str8 == null && str8.matches("888\\d{8}");
                            profileActivity.g5 = z20;
                            z = false;
                            zobVar.c(L02, xd6.L0(!z20 ? 2131754236 : 2131747010), false);
                        }
                        L02 = xd6.L0(2131747013);
                        str8 = null;
                        if (str8 == null) {
                        }
                        profileActivity.g5 = z20;
                        z = false;
                        zobVar.c(L02, xd6.L0(!z20 ? 2131754236 : 2131747010), false);
                    } else {
                        if (i == profileActivity.I3) {
                            TLRPC.UserFull Y12 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                            if (Y12 != null) {
                                TLRPC.TL_textWithEntities tL_textWithEntities = Y12.note;
                                i4 = ((e) profileActivity).currentAccount;
                                if (wec.h(i4).p()) {
                                    h0 = a77.h0(tL_textWithEntities, false);
                                    if (!(h0 instanceof SpannableStringBuilder)) {
                                        h0 = new SpannableStringBuilder(h0);
                                    }
                                    hl.c((SpannableStringBuilder) h0, 1, false, false);
                                } else {
                                    h0 = a77.h0(a77.w5(tL_textWithEntities), false);
                                }
                                zobVar.d(h0, xd6.L0(2131746369), xd6.L0(2131746368));
                            }
                        } else if (i == profileActivity.M3) {
                            ArrayList arrayList2 = new ArrayList();
                            if (profileActivity.e1 != 0) {
                                TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                                if (X14 != null) {
                                    arrayList2.addAll(X14.usernames);
                                    if (!TextUtils.isEmpty(X14.username)) {
                                        tL_username = ig3.b(X14.username, arrayList2);
                                        str5 = X14.username;
                                        ArrayList arrayList3 = X14 != null ? new ArrayList() : new ArrayList(X14.usernames);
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
                                        String L04 = xd6.L0(2131743321);
                                        if (str5 == null) {
                                            String concat = "@".concat(str5);
                                            if (tL_username == null || tL_username.editable) {
                                                str7 = concat;
                                            } else {
                                                SpannableString spannableString = new SpannableString(concat);
                                                HashMap hashMap = this.d;
                                                ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                                                if (clickableSpan == null) {
                                                    dv8 dv8Var = new dv8(this, tL_username, tL_username.username);
                                                    hashMap.put(tL_username, dv8Var);
                                                    clickableSpan = dv8Var;
                                                }
                                                spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                                                str7 = spannableString;
                                            }
                                        } else {
                                            str7 = "—";
                                        }
                                        z2 = !profileActivity.s1;
                                        ArrayList arrayList4 = arrayList3;
                                        str3 = str7;
                                        arrayList2 = arrayList4;
                                        str4 = L04;
                                    }
                                }
                                tL_username = null;
                                str5 = null;
                                if (X14 != null) {
                                }
                                if (TextUtils.isEmpty(str5)) {
                                }
                                String L042 = xd6.L0(2131743321);
                                if (str5 == null) {
                                }
                                z2 = !profileActivity.s1;
                                ArrayList arrayList42 = arrayList3;
                                str3 = str7;
                                arrayList2 = arrayList42;
                                str4 = L042;
                            } else if (profileActivity.F2 != null) {
                                TLRPC.Chat M0 = profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1));
                                String K = gd2.K(M0, false);
                                if (M0 != null) {
                                    arrayList2.addAll(M0.usernames);
                                }
                                if (gd2.t0(M0)) {
                                    z3 = !profileActivity.s1;
                                    StringBuilder sb = new StringBuilder();
                                    tn8.z(profileActivity.getMessagesController().N2, "/", K, sb);
                                    String str13 = str10;
                                    if (profileActivity.g1 != 0) {
                                        str13 = "/" + profileActivity.g1;
                                    }
                                    sb.append(str13);
                                    str6 = sb.toString();
                                    str4 = xd6.L0(2131748895);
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
                                    str4 = xd6.L0(2131748891);
                                    str6 = sb3;
                                    z3 = false;
                                }
                                str5 = K;
                                z2 = z3;
                                str3 = str6;
                            } else {
                                arrayList2 = new ArrayList();
                                str3 = "";
                                str4 = str3;
                                z2 = false;
                                str5 = null;
                            }
                            zobVar.c(str3, E(str5, arrayList2, str4), profileActivity.G3 == -1 && !(!profileActivity.q1 && profileActivity.P3 == -1 && profileActivity.Q3 == -1) && profileActivity.V2 < 0);
                            z4 = z2;
                            z5 = false;
                        } else if (i == profileActivity.J3) {
                            TLRPC.ChatFull chatFull = profileActivity.v2;
                            if (chatFull != null) {
                                TLRPC.ChannelLocation channelLocation = chatFull.location;
                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                    z = false;
                                    zobVar.c(((TLRPC.TL_channelLocation) channelLocation).address, xd6.L0(2131753946), false);
                                }
                            }
                        } else if (i == profileActivity.U2) {
                            i3 = ((e) profileActivity).currentAccount;
                            TLRPC.User f = wec.h(i3).f();
                            zobVar.c((f == null || (str2 = f.phone) == null || str2.length() == 0) ? xd6.L0(2131747551) : irb.l(new StringBuilder("+"), f.phone, ka8.f()), xd6.L0(2131743905), true);
                            z = false;
                            zobVar.setContentDescriptionValueFirst(false);
                        } else {
                            z = false;
                            if (i == profileActivity.W2) {
                                i2 = ((e) profileActivity).currentAccount;
                                TLRPC.User f2 = wec.h(i2).f();
                                String L05 = xd6.L0(2131743321);
                                if (f2 == null || f2.usernames.size() <= 0) {
                                    String p = jfc.p(f2);
                                    if (f2 == null || TextUtils.isEmpty(p)) {
                                        L0 = xd6.L0(2131743308);
                                        charSequence = L05;
                                    } else {
                                        L0 = b00.i("@", p);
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
                                    L0 = (str == null || TextUtils.isEmpty(str)) ? xd6.L0(2131743308) : "@".concat(str);
                                    charSequence = E(str, f2.usernames, L05);
                                }
                                zobVar.c(L0, charSequence, true);
                                zobVar.setContentDescriptionValueFirst(true);
                            }
                        }
                        z = false;
                    }
                    z5 = z;
                    z4 = z5;
                }
                if (z5) {
                    Drawable drawable = zobVar.getContext().getDrawable(R.drawable.msg_input_gift);
                    int themedColor2 = profileActivity.getThemedColor(xrb.V6);
                    RectF rectF2 = ProfileActivity.Z6;
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    profileActivity.U6 = drawable;
                    if (jfc.c(profileActivity.w2)) {
                        zobVar.setImage(null);
                        zobVar.setImageClickListener(null);
                    } else {
                        zobVar.b(drawable, xd6.L0(2131749461));
                        zobVar.setImageClickListener(new us8(profileActivity, (byte) 12));
                    }
                } else if (z4) {
                    Drawable drawable2 = zobVar.getContext().getDrawable(R.drawable.header_qr_24);
                    int themedColor3 = profileActivity.getThemedColor(xrb.v8);
                    RectF rectF3 = ProfileActivity.Z6;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
                    profileActivity.V6 = drawable2;
                    zobVar.b(drawable2, xd6.L0(2131750425));
                    zobVar.setImageClickListener(new us8(profileActivity, (byte) 12));
                } else {
                    zobVar.setImage(null);
                    zobVar.setImageClickListener(null);
                }
                zobVar.setTag(Integer.valueOf(i));
                zobVar.a.setLoading(profileActivity.o5);
                zobVar.b.setLoading(profileActivity.o5);
                break;
            case 3:
                t1 t1Var = (t1) view;
                if (i == profileActivity.K3) {
                    TLRPC.User user2 = profileActivity.w2.user;
                    if (user2 == null) {
                        user2 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.w2.id));
                    }
                    t1Var.f(profileActivity.w2.about, xd6.L0(2131743412), profileActivity.s2 || !(user2 == null || !user2.premium || profileActivity.w2.about == null));
                    break;
                } else if (i == profileActivity.L3) {
                    String str15 = profileActivity.v2.about;
                    while (str15.contains("\n\n\n")) {
                        str15 = str15.replace("\n\n\n", "\n\n");
                    }
                    t1Var.f(str15, xd6.L0(2131751416), gd2.T(profileActivity.F2) && !profileActivity.F2.megagroup);
                    break;
                } else if (i == profileActivity.X2) {
                    TLRPC.UserFull userFull = profileActivity.w2;
                    if (userFull == null || !TextUtils.isEmpty(userFull.about)) {
                        TLRPC.UserFull userFull2 = profileActivity.w2;
                        t1Var.f(userFull2 == null ? xd6.L0(2131748525) : userFull2.about, xd6.L0(2131743412), profileActivity.getUserConfig().p());
                        TLRPC.UserFull userFull3 = profileActivity.w2;
                        profileActivity.A2 = userFull3 != null ? userFull3.about : null;
                    } else {
                        t1Var.f(xd6.L0(2131743412), xd6.L0(2131743411), false);
                        profileActivity.A2 = null;
                    }
                    t1Var.setMoreButtonDisabled(true);
                    break;
                }
                break;
            case 4:
            case 18:
            case 24:
                pob pobVar = (pob) view;
                int i23 = xrb.m6;
                int i24 = xrb.G6;
                pobVar.g(i23, i24);
                pobVar.setTag(Integer.valueOf(i24));
                if (i == profileActivity.t4) {
                    int i25 = profileActivity.getMessagesController().a1(Integer.valueOf(ig3.h(profileActivity.i1))).ttl;
                    pobVar.q(xd6.L0(2131748333), i25 == 0 ? xd6.L0(2131745081) : xd6.c0(i25), false, false);
                } else if (i == profileActivity.O4) {
                    pobVar.k(xd6.L0(2131743558), false);
                    pobVar.g(-1, xrb.p7);
                } else if (i == profileActivity.u4) {
                    eo5 eo5Var = new eo5();
                    TLRPC.EncryptedChat a1 = profileActivity.getMessagesController().a1(Integer.valueOf(ig3.h(profileActivity.i1)));
                    byte[] bArr = a1.key_hash;
                    eo5Var.a = bArr;
                    if (bArr == null) {
                        byte[] bArr2 = a1.auth_key;
                        Typeface typeface = hl.a;
                        byte[] bArr3 = new byte[16];
                        z9 = false;
                        System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                        eo5Var.a = bArr3;
                        a1.key_hash = bArr3;
                    } else {
                        z9 = false;
                    }
                    eo5Var.invalidateSelf();
                    pobVar.v(xd6.L0(2131751089), eo5Var, z9);
                } else if (i == profileActivity.P4) {
                    pobVar.g(-1, xrb.o6);
                    if (profileActivity.F2.megagroup) {
                        pobVar.k(xd6.L0(2131746380), false);
                    } else {
                        pobVar.k(xd6.L0(2131746381), false);
                    }
                } else if (i == profileActivity.A4) {
                    TLRPC.ChatFull chatFull2 = profileActivity.v2;
                    TLRPC.Chat chat = profileActivity.F2;
                    if (chatFull2 != null) {
                        if (!gd2.T(chat) || profileActivity.F2.megagroup) {
                            pobVar.s(xd6.L0(2131752341), xd6.E(profileActivity.v2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.K4 + (-1));
                        } else {
                            pobVar.s(xd6.L0(2131752247), xd6.E(profileActivity.v2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.K4 + (-1));
                        }
                    } else if (!gd2.T(chat) || profileActivity.F2.megagroup) {
                        pobVar.o(R.drawable.msg_groups, xd6.L0(2131752341), i != profileActivity.K4 + (-1));
                    } else {
                        pobVar.o(R.drawable.msg_groups, xd6.L0(2131752247), i != profileActivity.K4 + (-1));
                    }
                } else if (i == profileActivity.B4) {
                    if (profileActivity.v2 != null) {
                        pobVar.s(xd6.L0(2131744081), String.format("%d", Integer.valueOf(profileActivity.v2.requests_pending)), R.drawable.msg_requests, i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.C4) {
                    if (profileActivity.v2 != null) {
                        pobVar.s(xd6.L0(2131752484), String.format("%d", Integer.valueOf(profileActivity.v2.admins_count)), R.drawable.msg_admins, i != profileActivity.K4 - 1);
                    } else {
                        pobVar.o(R.drawable.msg_admins, xd6.L0(2131752484), i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.D4) {
                    pobVar.o(R.drawable.msg_customize, xd6.L0(2131752486), i != profileActivity.K4 - 1);
                } else if (i == profileActivity.G4) {
                    i15 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c = kt0.g(i15).c(-profileActivity.f1);
                    i16 = ((e) profileActivity).currentAccount;
                    long i26 = kt0.g(i16).i(-profileActivity.f1);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i26 > 0) {
                        double d2 = i26 / 1.0E9d;
                        if (d2 > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) hl.p0((int) d2, 0));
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
                        spannableStringBuilder.append((CharSequence) "XTR ").append((CharSequence) h3b.H0(c, 0.777f, ' '));
                    }
                    pobVar.s(xd6.L0(2131752248), kj1.L(h3b.a1(false, spannableStringBuilder, 0.7f, null), pobVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_feature_paid, true);
                } else if (i == profileActivity.E4) {
                    i14 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c2 = kt0.g(i14).c(profileActivity.e1);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (c2.amount > 0) {
                        spannableStringBuilder2.append((CharSequence) "XTR ").append((CharSequence) h3b.H0(c2, 0.777f, ' '));
                    }
                    pobVar.s(xd6.L0(2131753096), kj1.L(h3b.a1(false, spannableStringBuilder2, 0.7f, null), pobVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_premium_main, true);
                } else if (i == profileActivity.F4) {
                    i13 = ((e) profileActivity).currentAccount;
                    long i27 = kt0.g(i13).i(profileActivity.e1);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    if (i27 > 0) {
                        double d3 = i27 / 1.0E9d;
                        if (d3 > 1000.0d) {
                            z8 = false;
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) hl.p0((int) d3, 0));
                        } else {
                            z8 = false;
                            DecimalFormatSymbols decimalFormatSymbols2 = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols2.setDecimalSeparator('.');
                            DecimalFormat decimalFormat2 = new DecimalFormat("#.##", decimalFormatSymbols2);
                            decimalFormat2.setMinimumFractionDigits(2);
                            decimalFormat2.setMaximumFractionDigits(3);
                            decimalFormat2.setGroupingUsed(false);
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) decimalFormat2.format(d3));
                        }
                    } else {
                        z8 = false;
                    }
                    pobVar.s(xd6.L0(2131753095), kj1.L(h3b.a1(z8, spannableStringBuilder3, 0.7f, null), pobVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.outline_gram_24, true);
                } else if (i == profileActivity.J4) {
                    if (profileActivity.v2 != null) {
                        String L06 = xd6.L0(2131752419);
                        TLRPC.ChatFull chatFull3 = profileActivity.v2;
                        pobVar.s(L06, String.format("%d", Integer.valueOf(Math.max(chatFull3.banned_count, chatFull3.kicked_count))), R.drawable.msg_user_remove, i != profileActivity.K4 - 1);
                    } else {
                        pobVar.o(R.drawable.msg_user_remove, xd6.L0(2131752419), i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.z4) {
                    pobVar.g(i23, i24);
                    int i28 = i + 1;
                    pobVar.o(R.drawable.msg_contact_add, xd6.L0(2131754394), profileActivity.K4 == -1 || (i28 >= profileActivity.x4 && i28 < profileActivity.y4));
                } else if (i == profileActivity.V3) {
                    pobVar.k(xd6.L0(2131745319), true);
                } else if (i == profileActivity.a4) {
                    pobVar.o(R.drawable.msg_contact_add, xd6.L0(2131754370), false);
                    pobVar.g(i23, i24);
                } else if (i == profileActivity.X3) {
                    pobVar.o(R.drawable.menu_reaction_delete_24, xd6.L0(2131751464), false);
                    pobVar.g(xrb.q7, xrb.p7);
                } else if (i == profileActivity.Y3) {
                    TLRPC.Chat M02 = profileActivity.getMessagesController().M0(Long.valueOf(-profileActivity.f5));
                    if (M02 == null || !gd2.w(2, M02)) {
                        pobVar.o(R.drawable.msg_report, xd6.L0(2131745930), false);
                    } else {
                        pobVar.o(R.drawable.msg_block2, xd6.L0(2131745929), false);
                    }
                    pobVar.g(xrb.q7, xrb.p7);
                } else if (i == profileActivity.W3) {
                    pobVar.k(xd6.L0(2131745905), false);
                    int i29 = xrb.p7;
                    pobVar.g(-1, i29);
                    pobVar.g(-1, i29);
                } else if (i == profileActivity.h3) {
                    pobVar.u(xd6.L0(2131748800), xd6.j0(), false, R.drawable.msg2_language, false);
                    pobVar.setImageLeft(23);
                } else if (i == profileActivity.g3) {
                    pobVar.o(R.drawable.msg2_notifications, xd6.L0(2131747641), true);
                } else if (i == profileActivity.i3) {
                    pobVar.o(R.drawable.msg2_secret, xd6.L0(2131746492), true);
                } else if (i == profileActivity.j3) {
                    pobVar.o(R.drawable.msg2_data, xd6.L0(2131751634), true);
                } else if (i == profileActivity.k3) {
                    pobVar.o(R.drawable.msg2_discussion, xd6.L0(2131752167), true);
                } else if (i == profileActivity.l3) {
                    pobVar.o(R.drawable.msg2_folder, xd6.L0(2131750648), true);
                } else if (i == profileActivity.n3) {
                    pobVar.o(R.drawable.msg2_sticker, xd6.L0(2131744506), true);
                } else if (i == profileActivity.m3) {
                    pobVar.o(R.drawable.msg2_battery, xd6.L0(2131746787), true);
                } else if (i == profileActivity.r3) {
                    pobVar.o(R.drawable.msg2_ask_question, xd6.L0(2131753971), true);
                } else if (i == profileActivity.s3) {
                    pobVar.o(R.drawable.msg2_help, xd6.L0(2131743887), true);
                } else if (i == profileActivity.t3) {
                    pobVar.o(R.drawable.msg2_policy, xd6.L0(2131746504), false);
                } else if (i == profileActivity.w3) {
                    pobVar.k(xd6.L0(2131751570), true);
                } else if (i == profileActivity.x3) {
                    pobVar.k(xd6.L0(2131751571), true);
                } else if (i == profileActivity.y3) {
                    pobVar.k(xd6.L0(2131751607), profileActivity.z3 != -1);
                } else if (i == profileActivity.z3) {
                    pobVar.k("Switch Backend", false);
                } else if (i == profileActivity.o3) {
                    pobVar.o(R.drawable.msg2_devices, xd6.L0(2131751412), true);
                } else if (i == profileActivity.P2) {
                    profileActivity.W.K(86);
                    profileActivity.W.G();
                    pobVar.p(xd6.L0(2131745236), profileActivity.W, false);
                    pobVar.g(xrb.v6, xrb.u6);
                    pobVar.getImageView().setPadding(0, 0, 0, hl.M(8.0f));
                    pobVar.setImageLeft(12);
                    profileActivity.N2 = pobVar;
                } else if (i == profileActivity.b4) {
                    pobVar.o(R.drawable.msg_contact_add, xd6.L0(2131753036), false);
                    pobVar.g(xrb.v6, xrb.u6);
                } else if (i == profileActivity.d4) {
                    pobVar.o(R.drawable.msg_groups_create, xd6.L0(2131754365), false);
                } else if (i == profileActivity.f4) {
                    pobVar.p(xd6.L0(2131743876), new vl(hl.M(24.0f), hl.M(24.0f), mo8.d().f), true);
                    pobVar.setImageLeft(23);
                } else if (i == profileActivity.g4) {
                    i12 = ((e) profileActivity).currentAccount;
                    e1b t = e1b.t(i12);
                    long j = t.m().amount;
                    String L07 = xd6.L0(2131748350);
                    CharSequence charSequence2 = str10;
                    if (t.e) {
                        charSequence2 = str10;
                        if (j > 0) {
                            charSequence2 = h3b.G0(t.m(), 0.85f, ' ');
                        }
                    }
                    pobVar.t(L07, charSequence2, new vl(hl.M(24.0f), hl.M(24.0f), mo8.d().h), true);
                    pobVar.setImageLeft(23);
                } else if (i == profileActivity.h4) {
                    i11 = ((e) profileActivity).currentAccount;
                    e1b I = e1b.I(i11);
                    long j2 = I.m().amount;
                    String L08 = xd6.L0(2131748046);
                    CharSequence charSequence3 = str10;
                    if (I.e) {
                        charSequence3 = str10;
                        if (j2 > 0) {
                            charSequence3 = h3b.G0(I.m(), 0.85f, ' ');
                        }
                    }
                    pobVar.s(L08, charSequence3, R.drawable.settings_gram_24, true);
                    pobVar.setImageLeft(23);
                } else if (i == profileActivity.i4) {
                    pobVar.o(R.drawable.menu_shop, xd6.L0(2131743897), true);
                    pobVar.setImageLeft(23);
                } else if (i == profileActivity.j4) {
                    pobVar.o(R.drawable.menu_gift, xd6.L0(2131745359), false);
                    pobVar.setImageLeft(23);
                } else {
                    i5 = profileActivity.botPermissionLocation;
                    if (i == i5) {
                        String L09 = xd6.L0(2131752982);
                        tq0 tq0Var = profileActivity.t2;
                        boolean z21 = tq0Var != null && tq0Var.f();
                        int themedColor4 = profileActivity.getThemedColor(xrb.lk);
                        i10 = profileActivity.botPermissionBiometry;
                        pobVar.m(L09, z21, R.drawable.filled_access_location, themedColor4, i10 != -1);
                    } else {
                        i6 = profileActivity.botPermissionBiometry;
                        if (i == i6) {
                            String L010 = xd6.L0(2131752984);
                            uo0 uo0Var = profileActivity.u2;
                            pobVar.m(L010, uo0Var != null && uo0Var.e, R.drawable.filled_access_fingerprint, profileActivity.getThemedColor(xrb.ok), false);
                        } else {
                            i7 = profileActivity.botPermissionEmojiStatus;
                            if (i == i7) {
                                String L011 = xd6.L0(2131752983);
                                TLRPC.UserFull userFull4 = profileActivity.w2;
                                boolean z22 = userFull4 != null && userFull4.bot_can_manage_emoji_status;
                                int themedColor5 = profileActivity.getThemedColor(xrb.jk);
                                i8 = profileActivity.botPermissionLocation;
                                if (i8 == -1) {
                                    i9 = profileActivity.botPermissionBiometry;
                                    if (i9 == -1) {
                                        z7 = false;
                                        pobVar.m(L011, z22, R.drawable.filled_access_sleeping, themedColor5, z7);
                                    }
                                }
                                z7 = true;
                                pobVar.m(L011, z22, R.drawable.filled_access_sleeping, themedColor5, z7);
                            }
                        }
                    }
                }
                vsb.U(pobVar.c, xrb.I6, profileActivity.A0);
                break;
            case 6:
                wr7 wr7Var = (wr7) view;
                if (i == profileActivity.O3) {
                    i17 = ((e) profileActivity).currentAccount;
                    SharedPreferences w1 = ef7.w1(i17);
                    long j3 = profileActivity.i1;
                    if (j3 == 0) {
                        j3 = profileActivity.e1;
                        if (j3 == 0) {
                            j3 = -profileActivity.f1;
                        }
                    }
                    String p2 = ls7.p(j3, profileActivity.g1, false);
                    boolean z23 = w1.getBoolean("custom_" + p2, false);
                    boolean contains = w1.contains("notify2_" + p2);
                    int g = uv6.g("notify2_", p2, w1, 0);
                    int g2 = uv6.g("notifyuntil_", p2, w1, 0);
                    if (g == 3 && g2 != Integer.MAX_VALUE) {
                        int currentTime = g2 - profileActivity.getConnectionsManager().getCurrentTime();
                        if (currentTime <= 0) {
                            str11 = z23 ? xd6.L0(2131747637) : xd6.L0(2131747611);
                            z11 = true;
                        } else {
                            if (currentTime < 3600) {
                                str11 = xd6.Y(2131742415, "WillUnmuteIn", xd6.G(currentTime / 60, "Minutes", new Object[0]));
                            } else if (currentTime < 86400) {
                                str11 = xd6.Y(2131742415, "WillUnmuteIn", xd6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                            } else if (currentTime < 31536000) {
                                str11 = xd6.Y(2131742415, "WillUnmuteIn", xd6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                            }
                            z11 = false;
                        }
                    } else if (g == 0) {
                        if (!contains) {
                            z10 = profileActivity.getNotificationsController().w(j3);
                            if (z10) {
                                L03 = xd6.L0(2131747613);
                            } else if (z23) {
                                str11 = xd6.L0(2131747637);
                                z11 = z10;
                            } else {
                                L03 = xd6.L0(2131747611);
                            }
                            str11 = L03;
                            z11 = z10;
                        }
                        z10 = true;
                        if (z10) {
                        }
                        str11 = L03;
                        z11 = z10;
                    } else {
                        if (g != 1) {
                            z10 = false;
                            if (z10) {
                            }
                            str11 = L03;
                            z11 = z10;
                        }
                        z10 = true;
                        if (z10) {
                        }
                        str11 = L03;
                        z11 = z10;
                    }
                    if (str11 == null) {
                        str11 = xd6.L0(2131747613);
                    }
                    if (hashSet != null && !hashSet.isEmpty()) {
                        str11 = String.format(Locale.US, xd6.J0(hashSet.size(), "NotificationTopicExceptionsDesctription"), str11, Integer.valueOf(hashSet.size()));
                    }
                    String str16 = str11;
                    wr7Var.setAnimationsEnabled(profileActivity.r5);
                    wr7Var.b(xd6.L0(2131747643), str16, 0, z11, 0, false, profileActivity.l4 >= 0, false);
                    break;
                }
                break;
            case 7:
                view.setTag(Integer.valueOf(i));
                break;
            case 8:
                tec tecVar = (tec) view;
                try {
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = profileActivity.U4;
                    chatParticipant = !isEmpty ? (TLRPC.ChatParticipant) arrayList5.get(((Integer) arrayList.get(i - profileActivity.x4)).intValue()) : (TLRPC.ChatParticipant) arrayList5.get(i - profileActivity.x4);
                } catch (Exception e) {
                    ed4.f(e);
                }
                if (chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str17 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = xd6.L0(2131752389);
                            }
                            z15 = true;
                            z16 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = xd6.L0(2131752487);
                            }
                            z17 = channelParticipant.promoted_by == profileActivity.getUserConfig().e();
                            z15 = true;
                            z16 = false;
                            z14 = z16;
                            z13 = z17;
                            str9 = str17;
                            z12 = z15;
                        } else {
                            z15 = false;
                            z16 = false;
                        }
                        z17 = false;
                        z14 = z16;
                        z13 = z17;
                        str9 = str17;
                        z12 = z15;
                    } else {
                        String str18 = chatParticipant.rank;
                        if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = xd6.L0(2131752389);
                            }
                            str9 = str18;
                            z12 = true;
                            z13 = false;
                            z14 = true;
                        } else {
                            if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                                if (TextUtils.isEmpty(str18)) {
                                    str18 = xd6.L0(2131752487);
                                }
                                z13 = chatParticipant.inviter_id == profileActivity.getUserConfig().e();
                                str9 = str18;
                                z12 = true;
                            } else {
                                str9 = str18;
                                z12 = false;
                                z13 = false;
                            }
                            z14 = false;
                        }
                    }
                    TLRPC.User X15 = profileActivity.getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                    tecVar.a(str9, z12, z14, jfc.D(X15) && gd2.h(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1))), new uu5(this, X15, str9, z12, z14, z13, (byte) 1));
                    tecVar.e(X15, i != profileActivity.y4 + (-1));
                    break;
                }
                break;
            case 12:
                view.requestLayout();
                break;
            case 15:
                zfa zfaVar = (zfa) view;
                if (i == profileActivity.d3) {
                    zfaVar.setType(1);
                    break;
                } else if (i == profileActivity.b3) {
                    zfaVar.setType(0);
                    break;
                } else if (i == profileActivity.Z2) {
                    zfaVar.setType(2);
                    break;
                }
                break;
            case 17:
                ((fpb) view).setText(xd6.L0(2131753139));
                break;
            case 20:
                ((tob) view).f(xd6.L0(2131747643), !profileActivity.getMessagesController().o2(profileActivity.a(), profileActivity.g1), false);
                break;
            case 21:
                fy8 fy8Var = (fy8) view;
                TLRPC.UserFull userFull5 = profileActivity.w2;
                fy8Var.a(userFull5 != null ? userFull5.business_location : null, profileActivity.N3 < 0 && !profileActivity.s1);
                break;
            case 22:
                ay8 ay8Var = (ay8) view;
                ay8Var.setOnTimezoneSwitchClick(new zu8(this, (byte) 1));
                TLRPC.UserFull userFull6 = profileActivity.w2;
                ay8Var.a(userFull6 != null ? userFull6.business_work_hours : null, profileActivity.R4, profileActivity.S4, (profileActivity.N3 < 0 && !profileActivity.s1) || profileActivity.Q3 >= 0);
                break;
            case 23:
                jw8 jw8Var = (jw8) view;
                TLRPC.Chat M03 = profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.w2.personal_channel_id));
                iw8 iw8Var = profileActivity.x2;
                jw8Var.a(iw8Var != null ? iw8Var.d : null, M03);
                break;
            case 26:
                fpb fpbVar = (fpb) view;
                fpbVar.setLinkTextRippleColor(null);
                if (i == profileActivity.S3) {
                    profileActivity.getMessagesController().b2(profileActivity.a());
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
                    TLRPC.User X16 = (peerSettings == null || peerSettings.bot_inviter_id == 0) ? null : profileActivity.getMessagesController().X1(Long.valueOf(peerSettings.bot_inviter_id));
                    if (peerSettings == null || peerSettings.bot_owner_id == 0) {
                        z18 = true;
                        user = null;
                    } else {
                        z18 = true;
                        user = profileActivity.getMessagesController().X1(Long.valueOf(peerSettings.bot_owner_id));
                    }
                    if (profileActivity.l4 >= 0 || botVerification != null || valueOf != null || X16 != null || user != null) {
                        fpbVar.setFixedSize(0);
                        TLRPC.User X17 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                        boolean z24 = (X17 != null && X17.bot && X17.bot_can_edit) ? z18 : false;
                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                        if (profileActivity.l4 >= 0) {
                            spannableStringBuilder4.append(hl.Q2(xd6.L0(z24 ? 2131746424 : 2131746426), new x68((byte) 4, (Object) this, z24)));
                            if (botVerification != null || valueOf != null) {
                                spannableStringBuilder4.append("\n\n\n");
                            }
                        }
                        if (botVerification != null) {
                            spannableStringBuilder4.append("x");
                            spannableStringBuilder4.setSpan(new hm(botVerification.icon, fpbVar.getTextView().getPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                            spannableStringBuilder4.append(" ");
                            SpannableString spannableString2 = new SpannableString(a77.h0(botVerification.description, false));
                            try {
                                hl.c(spannableString2, z18 ? 1 : 0, false, false);
                                for (URLSpan uRLSpan : (URLSpan[]) spannableString2.getSpans(0, spannableString2.length(), URLSpan.class)) {
                                    int spanStart = spannableString2.getSpanStart(uRLSpan);
                                    int spanEnd = spannableString2.getSpanEnd(uRLSpan);
                                    String url = uRLSpan.getURL();
                                    spannableString2.removeSpan(uRLSpan);
                                    spannableString2.setSpan(new cv8(this, url, url), spanStart, spanEnd, 33);
                                }
                            } catch (Exception e2) {
                                ed4.f(e2);
                            }
                            spannableStringBuilder4.append((CharSequence) spannableString2);
                        } else if (valueOf != null && (X1 = profileActivity.getMessagesController().X1(valueOf)) != null) {
                            int length = spannableStringBuilder4.length();
                            spannableStringBuilder4.append("</>");
                            spannableStringBuilder4.setSpan(new gn2(R.drawable.managed_bot), length, spannableStringBuilder4.length(), 33);
                            spannableStringBuilder4.append(" ");
                            spannableStringBuilder4.append(hl.N2(xd6.Z(2131746428, jfc.p(X1)), xrb.Xc, profileActivity.A0, new er8(this, valueOf, (byte) 16), false));
                        }
                        if (X16 != null || user != null) {
                            if (spannableStringBuilder4.length() > 0) {
                                spannableStringBuilder4.append("\n\n");
                            }
                            if (X16 != null) {
                                final long j4 = X16.id;
                                final byte b = 0;
                                spannableStringBuilder4.append(hl.N2(xd6.Z(2131746431, jfc.r(X16)), xrb.Xc, profileActivity.A0, new Runnable(this) { // from class: av8
                                    public final /* synthetic */ lv8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b2 = b;
                                        long j5 = j4;
                                        lv8 lv8Var = this.b;
                                        switch (b2) {
                                            case 0:
                                                lv8Var.e.presentFragment(ProfileActivity.P2(j5));
                                                break;
                                            default:
                                                lv8Var.e.presentFragment(ProfileActivity.P2(j5));
                                                break;
                                        }
                                    }
                                }, false));
                            }
                            if (user != null) {
                                if (X16 != null) {
                                    spannableStringBuilder4.append("\n");
                                }
                                final long j5 = user.id;
                                final byte b2 = 1;
                                spannableStringBuilder4.append(hl.N2(xd6.Z(2131746432, jfc.r(user)), xrb.Xc, profileActivity.A0, new Runnable(this) { // from class: av8
                                    public final /* synthetic */ lv8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b22 = b2;
                                        long j52 = j5;
                                        lv8 lv8Var = this.b;
                                        switch (b22) {
                                            case 0:
                                                lv8Var.e.presentFragment(ProfileActivity.P2(j52));
                                                break;
                                            default:
                                                lv8Var.e.presentFragment(ProfileActivity.P2(j52));
                                                break;
                                        }
                                    }
                                }, false));
                            }
                        }
                        fpbVar.setLinkTextRippleColor(Integer.valueOf(xrb.p1(0.2f, profileActivity.getThemedColor(xrb.B6))));
                        fpbVar.setText(spannableStringBuilder4);
                        break;
                    } else {
                        fpbVar.setFixedSize(14);
                        fpbVar.setText(null);
                        break;
                    }
                } else if (i == profileActivity.U3) {
                    TLRPC.User X18 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                    if (X18 == null || !X18.bot || !X18.bot_can_edit) {
                        fpbVar.setFixedSize(0);
                        String r = jfc.r(X18);
                        TLRPC.UserFull userFull9 = profileActivity.w2;
                        fpbVar.setText(xd6.Z(2131746434, r, cc.I0((userFull9 == null || (starrefprogram = userFull9.starref_program) == null) ? 0 : starrefprogram.commission_permille)));
                        break;
                    } else {
                        fpbVar.setFixedSize(0);
                        String r2 = jfc.r(X18);
                        TLRPC.UserFull userFull10 = profileActivity.w2;
                        fpbVar.setText(xd6.Z(2131746433, r2, cc.I0((userFull10 == null || (starrefprogram2 = userFull10.starref_program) == null) ? 0 : starrefprogram2.commission_permille)));
                        break;
                    }
                }
                break;
            case 27:
                zb zbVar = (zb) view;
                zbVar.a(profileActivity.getThemedColor(xrb.lk), R.drawable.filled_affiliate, xd6.L0(2131746435), null);
                TLRPC.UserFull userFull11 = profileActivity.w2;
                if (userFull11 != null && (starrefprogram3 = userFull11.starref_program) != null) {
                    str12 = cc.I0(starrefprogram3.commission_permille);
                }
                zbVar.setPercent(str12);
                break;
            case 32:
                TextView textView = (TextView) view;
                textView.setPadding(hl.M(16.0f), hl.M(10.0f), hl.M(16.0f), hl.M(10.0f));
                if (i == profileActivity.m4) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("⚠️");
                    gn2 gn2Var = new gn2(R.drawable.round_warn);
                    gn2Var.d(hl.M(1.0f));
                    gn2Var.y = xrb.v0(xrb.nk, profileActivity.A0);
                    profileActivity.X6 = gn2Var;
                    spannableStringBuilder5.setSpan(gn2Var, 0, spannableStringBuilder5.length(), 33);
                    spannableStringBuilder5.append((CharSequence) " ");
                    spannableStringBuilder5.append((CharSequence) xd6.Z(2131746340, jfc.l(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)))));
                    textView.setText(spannableStringBuilder5);
                    break;
                }
                break;
            case 33:
                ko2 ko2Var = (ko2) view;
                if (profileActivity.F2 != null) {
                    i19 = ((e) profileActivity).currentAccount;
                    ko2Var.a(i19, profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.F2.linked_community_id)));
                    break;
                } else if (profileActivity.e1 != 0 && (X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1))) != null) {
                    i18 = ((e) profileActivity).currentAccount;
                    ko2Var.a(i18, profileActivity.getMessagesController().M0(Long.valueOf(X12.linked_community_id)));
                    break;
                }
                break;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View oh5Var;
        View view;
        View hv8Var;
        View view2;
        byte b = 0;
        Context context = this.c;
        ProfileActivity profileActivity = this.e;
        switch (i) {
            case 1:
                oh5Var = new oh5(this.c, xrb.L6, 18, 7, false, profileActivity.A0);
                break;
            case 2:
            case 19:
            case lq7.S /* 30 */:
                ev8 ev8Var = new ev8(18, profileActivity.A0, this.c, i == 30, i == 19);
                ev8Var.setContentDescriptionValueFirst(true);
                view = ev8Var;
                oh5Var = view;
                break;
            case 3:
                fv8 fv8Var = new fv8(this, context, profileActivity, profileActivity.A0);
                profileActivity.j6 = fv8Var;
                view2 = fv8Var;
                oh5Var = view2;
                break;
            case 4:
                view2 = new l92(this, context, profileActivity.A0);
                oh5Var = view2;
                break;
            case 5:
                View up3Var = new up3(context, profileActivity.A0);
                up3Var.setPadding(hl.M(20.0f), hl.M(4.0f), 0, 0);
                oh5Var = up3Var;
                break;
            case 6:
                oh5Var = new gv8(context, 18, 70, false, profileActivity.A0);
                break;
            case 7:
                oh5Var = new kga(context, (jl9) null);
                break;
            case 8:
                view = new tec(profileActivity.z4 == -1 ? 9 : 6, 0, profileActivity.A0, this.c, true, false);
                oh5Var = view;
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                fpb fpbVar = new fpb(10, profileActivity.A0, context);
                fpbVar.getTextView().setGravity(1);
                vsb.X(fpbVar.getTextView(), xrb.A6, profileActivity.A0);
                fpbVar.getTextView().setMovementMethod(null);
                fpbVar.setText(hl.D0());
                fpbVar.getTextView().setPadding(0, hl.M(14.0f), 0, hl.M(14.0f));
                oh5Var = fpbVar;
                break;
            case 11:
            case 31:
                hv8Var = new hv8(context, hl.M(i == 31 ? 12.0f : 6.0f));
                hv8Var.setTag(-33024);
                oh5Var = hv8Var;
                break;
            case 12:
                hv8Var = new iv8(this, context);
                hv8Var.setBackground(new ColorDrawable(0));
                hv8Var.setTag(-33024);
                oh5Var = hv8Var;
                break;
            case 13:
                if (profileActivity.O.getParent() != null) {
                    ((ViewGroup) profileActivity.O.getParent()).removeView(profileActivity.O);
                }
                View view3 = profileActivity.O;
                view3.setTag(-33024);
                oh5Var = view3;
                break;
            case 15:
                view2 = new kv8(this, context, profileActivity.A0);
                oh5Var = view2;
                break;
            case 17:
                oh5Var = new fpb(context, profileActivity.A0);
                break;
            case 18:
            case 24:
                View py8Var = new py8(i == 18 ? 0 : 1, profileActivity.A0, context);
                vsb.h(xrb.d6, profileActivity.A0, py8Var);
                oh5Var = py8Var;
                break;
            case 20:
                oh5Var = new tob(18, profileActivity.A0, context, false);
                break;
            case 21:
                View fy8Var = new fy8(context, profileActivity.A0);
                vsb.h(xrb.d6, profileActivity.A0, fy8Var);
                oh5Var = fy8Var;
                break;
            case 22:
                View jv8Var = new jv8(context, profileActivity.A0);
                vsb.h(xrb.d6, profileActivity.A0, jv8Var);
                oh5Var = jv8Var;
                break;
            case 23:
                oh5Var = new bv8(profileActivity);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                d51 d51Var = new d51(profileActivity.A0, context, true);
                d51Var.f();
                d51Var.i(xd6.M0(2131746427, null), false, true);
                d51Var.setOnClickListener(new zu8(this, b));
                frameLayout.addView(d51Var, rwe.d(-1, 48.0f, lq7.D1, 18.0f, 14.0f, 18.0f, 14.0f));
                vsb.h(xrb.d6, profileActivity.A0, frameLayout);
                view2 = frameLayout;
                oh5Var = view2;
                break;
            case 26:
                oh5Var = new fpb(context, profileActivity.A0);
                break;
            case 27:
                oh5Var = new zb(context, profileActivity.A0);
                break;
            case 28:
                View a72Var = new a72(context, (byte) 21);
                a72Var.setTag(-33024);
                oh5Var = a72Var;
                break;
            case 32:
                oh5Var = new wv8(profileActivity, context);
                break;
            case 33:
                oh5Var = new ko2(context, profileActivity.A0);
                break;
        }
        if (i != 13) {
            oh5Var.setLayoutParams(new gb9(-1, -2));
        }
        return new ba9(oh5Var);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        View view = ub9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.O) {
            profileActivity.Q = true;
        }
        if (view instanceof zob) {
            ((zob) view).a.setLoading(profileActivity.o5);
            ((zob) view).b.setLoading(profileActivity.o5);
        }
    }

    @Override // xa9
    public final void z(ub9 ub9Var) {
        View view = ub9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.O) {
            profileActivity.Q = false;
        }
    }
}

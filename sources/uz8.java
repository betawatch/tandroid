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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uz8 extends xe9 {
    public final ez8 c;
    public final Context d;
    public final HashMap e = new HashMap();
    public final /* synthetic */ ProfileActivity f;

    public uz8(ProfileActivity profileActivity, Context context) {
        this.f = profileActivity;
        this.c = profileActivity.O5;
        this.d = context;
    }

    @Override // df9
    public final void A(zf9 zf9Var) {
        int b = zf9Var.b();
        ProfileActivity profileActivity = this.f;
        if (b == profileActivity.P2) {
            profileActivity.N2 = null;
        }
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        ProfileActivity profileActivity = this.f;
        if (profileActivity.g3 != -1) {
            int b = zf9Var.b();
            if (b != profileActivity.g3 && b != profileActivity.U2 && b != profileActivity.i3 && b != profileActivity.h3 && b != profileActivity.W2 && b != profileActivity.X2 && b != profileActivity.A3 && b != profileActivity.j3 && b != profileActivity.k3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.l3 && b != profileActivity.n3 && b != profileActivity.s3 && b != profileActivity.t3 && b != profileActivity.w3 && b != profileActivity.x3 && b != profileActivity.y3 && b != profileActivity.z3 && b != profileActivity.P2 && b != profileActivity.d4 && b != profileActivity.f4 && b != profileActivity.j4 && b != profileActivity.i4 && b != profileActivity.m3 && b != profileActivity.V2 && b != profileActivity.R2 && b != profileActivity.g4 && b != profileActivity.h4 && b != profileActivity.o4) {
                return false;
            }
        } else {
            View view = zf9Var.a;
            if (view instanceof ajc) {
                Object currentObject = ((ajc) view).getCurrentObject();
                if ((currentObject instanceof TLRPC.User) && rjc.D((TLRPC.User) currentObject)) {
                    return false;
                }
            }
            int i = zf9Var.f;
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
                    SpannableString spannableString = new SpannableString(j10.i("@", tL_username.username));
                    HashMap hashMap = this.e;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                    if (clickableSpan == null) {
                        mz8 mz8Var = new mz8(this, tL_username, tL_username.username);
                        hashMap.put(tL_username, mz8Var);
                        clickableSpan = mz8Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new pr4(jwb.Xc, this.c), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = jh6.M0(2131743242, null);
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

    public final int F(int i) {
        return jwb.w0(i, this.f.O5);
    }

    @Override // df9
    public final int b() {
        return this.f.O2;
    }

    @Override // df9
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        ProfileActivity profileActivity = this.f;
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
    /* JADX WARN: Removed duplicated region for block: B:297:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x101d  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x1021  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x10be  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x10d2  */
    /* JADX WARN: Removed duplicated region for block: B:773:0x10fe  */
    /* JADX WARN: Removed duplicated region for block: B:796:0x1130  */
    /* JADX WARN: Removed duplicated region for block: B:797:0x10c4  */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        int i2;
        String L0;
        CharSequence charSequence;
        String str;
        int i3;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z2;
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
        byte b;
        String Z;
        int i5;
        int i6;
        int i7;
        String str9;
        boolean z7;
        int i8;
        boolean z8;
        int i9;
        String str10;
        boolean z9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z10;
        int i14;
        int i15;
        int i16;
        boolean z11;
        int i17;
        boolean z12;
        String L03;
        String str11;
        boolean z13;
        TLRPC.ChatParticipant chatParticipant;
        String str12;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        TL_payments.starRefProgram starrefprogram;
        TL_payments.starRefProgram starrefprogram2;
        TL_bots.BotVerification botVerification;
        boolean z20;
        CharSequence charSequence2;
        Long l;
        TLRPC.User X1;
        TL_payments.starRefProgram starrefprogram3;
        TLRPC.User X12;
        int i18;
        int i19;
        ProfileActivity profileActivity = this.f;
        ArrayList arrayList = profileActivity.V4;
        HashSet hashSet = profileActivity.n5;
        ez8 ez8Var = profileActivity.O5;
        int i20 = zf9Var.f;
        View view = zf9Var.a;
        ez8 ez8Var2 = this.c;
        String str13 = "";
        switch (i20) {
            case 1:
                yk5 yk5Var = (yk5) view;
                if (i == profileActivity.E3) {
                    if (!ve2.T(profileActivity.F2) || profileActivity.F2.megagroup || profileActivity.L3 == -1) {
                        yk5Var.setText(jh6.L0(2131748927));
                    } else {
                        yk5Var.setText(jh6.L0(2131745884));
                    }
                } else if (i == profileActivity.w4) {
                    yk5Var.setText(jh6.L0(2131752343));
                } else if (i == profileActivity.f3) {
                    yk5Var.setText(jh6.L0(2131745639));
                } else if (i == profileActivity.T2) {
                    yk5Var.setText(jh6.L0(2131754705));
                } else if (i == profileActivity.q3) {
                    yk5Var.setText(jh6.L0(2131745129));
                } else if (i == profileActivity.v3) {
                    yk5Var.setText(jh6.L0(2131745136));
                } else if (i == profileActivity.q4) {
                    yk5Var.setText(jh6.L0(2131752983));
                }
                int F = F(jwb.L6);
                RectF rectF = ProfileActivity.s7;
                yk5Var.setTextColor(F);
                break;
            case 2:
            case 19:
            case ru7.S /* 30 */:
                ltb ltbVar = (ltb) view;
                if (i == profileActivity.V2) {
                    TLRPC.UserFull Y1 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                    if (Y1 != null && Y1.birthday != null) {
                        boolean d = zk0.d(Y1);
                        TL_account.TL_birthday tL_birthday = Y1.birthday;
                        boolean z21 = (tL_birthday.flags & 1) != 0;
                        int years = z21 ? Period.between(LocalDate.of(tL_birthday.year, tL_birthday.month, tL_birthday.day), LocalDate.now()).getYears() : -1;
                        String e0 = UserInfoActivity.e0(Y1.birthday);
                        if (z21) {
                            b = 0;
                            Z = jh6.G(years, d ? "ProfileBirthdayTodayValueYear" : "ProfileBirthdayValueYear", e0);
                        } else {
                            b = 0;
                            Z = jh6.Z(d ? 2131746381 : 2131746378, e0);
                        }
                        ltbVar.c(ay3.p(Z, ltbVar.a, new hz8(this, zf9Var, i, b)), jh6.L0(d ? 2131746382 : 2131746384), (!profileActivity.q1 && profileActivity.P3 == -1 && profileActivity.Q3 == -1) ? false : true);
                        if (!profileActivity.s1 && d && !profileActivity.getMessagesController().O3()) {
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
                                L02 = gwb.k(new StringBuilder("+"), profileActivity.i5, qe8.g());
                                str8 = profileActivity.i5;
                            } else if (!TextUtils.isEmpty(X13.phone)) {
                                String k = gwb.k(new StringBuilder("+"), X13.phone, qe8.g());
                                str8 = X13.phone;
                                L02 = k;
                            }
                            boolean z22 = str8 == null && str8.matches("888\\d{8}");
                            profileActivity.g5 = z22;
                            z = false;
                            ltbVar.c(L02, jh6.L0(!z22 ? 2131754236 : 2131746949), false);
                        }
                        L02 = jh6.L0(2131746952);
                        str8 = null;
                        if (str8 == null) {
                        }
                        profileActivity.g5 = z22;
                        z = false;
                        ltbVar.c(L02, jh6.L0(!z22 ? 2131754236 : 2131746949), false);
                    } else {
                        if (i == profileActivity.I3) {
                            TLRPC.UserFull Y12 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                            if (Y12 != null) {
                                TLRPC.TL_textWithEntities tL_textWithEntities = Y12.note;
                                i4 = ((e) profileActivity).currentAccount;
                                if (djc.h(i4).p()) {
                                    h0 = ca7.h0(tL_textWithEntities, false);
                                    if (!(h0 instanceof SpannableStringBuilder)) {
                                        h0 = new SpannableStringBuilder(h0);
                                    }
                                    am.c((SpannableStringBuilder) h0, 1, false, false);
                                } else {
                                    h0 = ca7.h0(ca7.z5(tL_textWithEntities), false);
                                }
                                ltbVar.d(h0, jh6.L0(2131746308), jh6.L0(2131746307));
                            }
                        } else if (i == profileActivity.M3) {
                            ArrayList arrayList2 = new ArrayList();
                            if (profileActivity.e1 != 0) {
                                TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                                if (X14 != null) {
                                    arrayList2.addAll(X14.usernames);
                                    if (!TextUtils.isEmpty(X14.username)) {
                                        tL_username = fi3.b(X14.username, arrayList2);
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
                                        String L04 = jh6.L0(2131743248);
                                        if (str5 == null) {
                                            String concat = "@".concat(str5);
                                            if (tL_username == null || tL_username.editable) {
                                                str7 = concat;
                                            } else {
                                                SpannableString spannableString = new SpannableString(concat);
                                                HashMap hashMap = this.e;
                                                ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                                                if (clickableSpan == null) {
                                                    mz8 mz8Var = new mz8(this, tL_username, tL_username.username);
                                                    hashMap.put(tL_username, mz8Var);
                                                    clickableSpan = mz8Var;
                                                }
                                                spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                                                str7 = spannableString;
                                            }
                                        } else {
                                            str7 = "—";
                                        }
                                        ArrayList arrayList4 = arrayList3;
                                        str3 = str7;
                                        arrayList2 = arrayList4;
                                        z2 = !profileActivity.s1;
                                        str4 = L04;
                                    }
                                }
                                tL_username = null;
                                str5 = null;
                                if (X14 != null) {
                                }
                                if (TextUtils.isEmpty(str5)) {
                                }
                                String L042 = jh6.L0(2131743248);
                                if (str5 == null) {
                                }
                                ArrayList arrayList42 = arrayList3;
                                str3 = str7;
                                arrayList2 = arrayList42;
                                z2 = !profileActivity.s1;
                                str4 = L042;
                            } else if (profileActivity.F2 != null) {
                                TLRPC.Chat M0 = profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1));
                                str5 = ve2.K(M0, false);
                                if (M0 != null) {
                                    arrayList2.addAll(M0.usernames);
                                }
                                if (ve2.t0(M0)) {
                                    z3 = !profileActivity.s1;
                                    StringBuilder sb = new StringBuilder();
                                    zr8.z(profileActivity.getMessagesController().P2, "/", str5, sb);
                                    String str14 = str13;
                                    if (profileActivity.g1 != 0) {
                                        str14 = "/" + profileActivity.g1;
                                    }
                                    sb.append(str14);
                                    str6 = sb.toString();
                                    str4 = jh6.L0(2131748879);
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(profileActivity.getMessagesController().P2);
                                    sb2.append("/c/");
                                    sb2.append(profileActivity.f1);
                                    String str15 = str13;
                                    if (profileActivity.g1 != 0) {
                                        str15 = "/" + profileActivity.g1;
                                    }
                                    sb2.append(str15);
                                    String sb3 = sb2.toString();
                                    str4 = jh6.L0(2131748875);
                                    str6 = sb3;
                                    z3 = false;
                                }
                                z2 = z3;
                                str3 = str6;
                            } else {
                                arrayList2 = new ArrayList();
                                str3 = "";
                                str4 = str3;
                                str5 = null;
                                z2 = false;
                            }
                            ltbVar.c(str3, E(str5, arrayList2, str4), profileActivity.G3 == -1 && !(!profileActivity.q1 && profileActivity.P3 == -1 && profileActivity.Q3 == -1) && profileActivity.V2 < 0);
                            z4 = z2;
                            z5 = false;
                        } else if (i == profileActivity.J3) {
                            TLRPC.ChatFull chatFull = profileActivity.v2;
                            if (chatFull != null) {
                                TLRPC.ChannelLocation channelLocation = chatFull.location;
                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                    z = false;
                                    ltbVar.c(((TLRPC.TL_channelLocation) channelLocation).address, jh6.L0(2131753946), false);
                                }
                            }
                        } else if (i == profileActivity.U2) {
                            i3 = ((e) profileActivity).currentAccount;
                            TLRPC.User f = djc.h(i3).f();
                            ltbVar.c((f == null || (str2 = f.phone) == null || str2.length() == 0) ? jh6.L0(2131747490) : gwb.k(new StringBuilder("+"), f.phone, qe8.g()), jh6.L0(2131743832), true);
                            z = false;
                            ltbVar.setContentDescriptionValueFirst(false);
                        } else {
                            z = false;
                            if (i == profileActivity.W2) {
                                i2 = ((e) profileActivity).currentAccount;
                                TLRPC.User f2 = djc.h(i2).f();
                                String L05 = jh6.L0(2131743248);
                                if (f2 == null || f2.usernames.size() <= 0) {
                                    String p = rjc.p(f2);
                                    if (f2 == null || TextUtils.isEmpty(p)) {
                                        L0 = jh6.L0(2131743235);
                                        charSequence = L05;
                                    } else {
                                        L0 = j10.i("@", p);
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
                                    L0 = (str == null || TextUtils.isEmpty(str)) ? jh6.L0(2131743235) : "@".concat(str);
                                    charSequence = E(str, f2.usernames, L05);
                                }
                                ltbVar.c(L0, charSequence, true);
                                ltbVar.setContentDescriptionValueFirst(true);
                            }
                        }
                        z = false;
                    }
                    z5 = z;
                    z4 = z5;
                }
                if (z5) {
                    Drawable drawable = ltbVar.getContext().getDrawable(R.drawable.msg_input_gift);
                    int j2 = profileActivity.j2(jwb.V6);
                    RectF rectF2 = ProfileActivity.s7;
                    drawable.setColorFilter(new PorterDuffColorFilter(j2, PorterDuff.Mode.MULTIPLY));
                    profileActivity.n7 = drawable;
                    if (rjc.c(profileActivity.w2)) {
                        ltbVar.setImage(null);
                        ltbVar.setImageClickListener(null);
                    } else {
                        ltbVar.b(drawable, jh6.L0(2131749445));
                        ltbVar.setImageClickListener(new zw8(profileActivity, (byte) 12));
                    }
                } else if (z4) {
                    Drawable drawable2 = ltbVar.getContext().getDrawable(R.drawable.header_qr_24);
                    int j22 = profileActivity.j2(jwb.v8);
                    RectF rectF3 = ProfileActivity.s7;
                    drawable2.setColorFilter(new PorterDuffColorFilter(j22, PorterDuff.Mode.MULTIPLY));
                    profileActivity.o7 = drawable2;
                    ltbVar.b(drawable2, jh6.L0(2131750427));
                    ltbVar.setImageClickListener(new zw8(profileActivity, (byte) 12));
                } else {
                    ltbVar.setImage(null);
                    ltbVar.setImageClickListener(null);
                }
                ltbVar.setTag(Integer.valueOf(i));
                ltbVar.a.setLoading(profileActivity.o5);
                ltbVar.b.setLoading(profileActivity.o5);
                break;
            case 3:
                t1 t1Var = (t1) view;
                if (i == profileActivity.K3) {
                    TLRPC.User user = profileActivity.w2.user;
                    if (user == null) {
                        user = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.w2.id));
                    }
                    t1Var.f(profileActivity.w2.about, jh6.L0(2131743339), profileActivity.s2 || !(user == null || !user.premium || profileActivity.w2.about == null));
                    break;
                } else if (i == profileActivity.L3) {
                    String str16 = profileActivity.v2.about;
                    while (str16.contains("\n\n\n")) {
                        str16 = str16.replace("\n\n\n", "\n\n");
                    }
                    t1Var.f(str16, jh6.L0(2131751418), ve2.T(profileActivity.F2) && !profileActivity.F2.megagroup);
                    break;
                } else if (i == profileActivity.X2) {
                    TLRPC.UserFull userFull = profileActivity.w2;
                    if (userFull == null || !TextUtils.isEmpty(userFull.about)) {
                        TLRPC.UserFull userFull2 = profileActivity.w2;
                        t1Var.f(userFull2 == null ? jh6.L0(2131748506) : userFull2.about, jh6.L0(2131743339), profileActivity.getUserConfig().p());
                        TLRPC.UserFull userFull3 = profileActivity.w2;
                        profileActivity.A2 = userFull3 != null ? userFull3.about : null;
                    } else {
                        t1Var.f(jh6.L0(2131743339), jh6.L0(2131743338), false);
                        profileActivity.A2 = null;
                    }
                    t1Var.setMoreButtonDisabled(true);
                    break;
                }
                break;
            case 4:
            case 18:
            case 24:
                btb btbVar = (btb) view;
                int i23 = jwb.m6;
                int i24 = jwb.G6;
                btbVar.g(i23, i24);
                btbVar.setTag(Integer.valueOf(i24));
                if (i == profileActivity.t4) {
                    int i25 = profileActivity.getMessagesController().a1(Integer.valueOf(fi3.h(profileActivity.i1))).ttl;
                    btbVar.q(jh6.L0(2131748314), i25 == 0 ? jh6.L0(2131745011) : jh6.c0(i25), false, false);
                } else if (i == profileActivity.O4) {
                    btbVar.k(jh6.L0(2131743485), false);
                    btbVar.g(-1, jwb.p7);
                } else if (i == profileActivity.u4) {
                    nr5 nr5Var = new nr5();
                    TLRPC.EncryptedChat a1 = profileActivity.getMessagesController().a1(Integer.valueOf(fi3.h(profileActivity.i1)));
                    byte[] bArr = a1.key_hash;
                    nr5Var.a = bArr;
                    if (bArr == null) {
                        byte[] bArr2 = a1.auth_key;
                        Typeface typeface = am.a;
                        byte[] bArr3 = new byte[16];
                        z11 = false;
                        System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                        nr5Var.a = bArr3;
                        a1.key_hash = bArr3;
                    } else {
                        z11 = false;
                    }
                    nr5Var.invalidateSelf();
                    btbVar.v(jh6.L0(2131751091), nr5Var, z11);
                    btbVar.setValueImageAlignedToValue(true);
                } else if (i == profileActivity.P4) {
                    btbVar.g(-1, jwb.o6);
                    if (profileActivity.F2.megagroup) {
                        btbVar.k(jh6.L0(2131746319), false);
                    } else {
                        btbVar.k(jh6.L0(2131746320), false);
                    }
                } else if (i == profileActivity.A4) {
                    TLRPC.ChatFull chatFull2 = profileActivity.v2;
                    TLRPC.Chat chat = profileActivity.F2;
                    if (chatFull2 != null) {
                        if (!ve2.T(chat) || profileActivity.F2.megagroup) {
                            btbVar.s(jh6.L0(2131752343), jh6.E(profileActivity.v2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.K4 + (-1));
                        } else {
                            btbVar.s(jh6.L0(2131752249), jh6.E(profileActivity.v2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.K4 + (-1));
                        }
                    } else if (!ve2.T(chat) || profileActivity.F2.megagroup) {
                        btbVar.o(R.drawable.msg_groups, jh6.L0(2131752343), i != profileActivity.K4 + (-1));
                    } else {
                        btbVar.o(R.drawable.msg_groups, jh6.L0(2131752249), i != profileActivity.K4 + (-1));
                    }
                } else if (i == profileActivity.B4) {
                    if (profileActivity.v2 != null) {
                        btbVar.s(jh6.L0(2131744008), String.format("%d", Integer.valueOf(profileActivity.v2.requests_pending)), R.drawable.msg_requests, i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.C4) {
                    if (profileActivity.v2 != null) {
                        btbVar.s(jh6.L0(2131752486), String.format("%d", Integer.valueOf(profileActivity.v2.admins_count)), R.drawable.msg_admins, i != profileActivity.K4 - 1);
                    } else {
                        btbVar.o(R.drawable.msg_admins, jh6.L0(2131752486), i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.D4) {
                    btbVar.o(R.drawable.msg_customize, jh6.L0(2131752488), i != profileActivity.K4 - 1);
                } else if (i == profileActivity.G4) {
                    i15 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c = tu0.g(i15).c(-profileActivity.f1);
                    i16 = ((e) profileActivity).currentAccount;
                    long i26 = tu0.g(i16).i(-profileActivity.f1);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i26 > 0) {
                        double d2 = i26 / 1.0E9d;
                        if (d2 > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) am.p0((int) d2, 0));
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
                        spannableStringBuilder.append((CharSequence) "XTR ").append((CharSequence) t7b.J0(c, 0.777f, ' '));
                    }
                    btbVar.s(jh6.L0(2131752250), sk1.L(t7b.c1(false, spannableStringBuilder, 0.7f, null), btbVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_feature_paid, true);
                } else if (i == profileActivity.E4) {
                    i14 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c2 = tu0.g(i14).c(profileActivity.e1);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (c2.amount > 0) {
                        spannableStringBuilder2.append((CharSequence) "XTR ").append((CharSequence) t7b.J0(c2, 0.777f, ' '));
                    }
                    btbVar.s(jh6.L0(2131753098), sk1.L(t7b.c1(false, spannableStringBuilder2, 0.7f, null), btbVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_premium_main, true);
                } else if (i == profileActivity.F4) {
                    i13 = ((e) profileActivity).currentAccount;
                    long i27 = tu0.g(i13).i(profileActivity.e1);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    if (i27 > 0) {
                        double d3 = i27 / 1.0E9d;
                        if (d3 > 1000.0d) {
                            z10 = false;
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) am.p0((int) d3, 0));
                        } else {
                            z10 = false;
                            DecimalFormatSymbols decimalFormatSymbols2 = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols2.setDecimalSeparator('.');
                            DecimalFormat decimalFormat2 = new DecimalFormat("#.##", decimalFormatSymbols2);
                            decimalFormat2.setMinimumFractionDigits(2);
                            decimalFormat2.setMaximumFractionDigits(3);
                            decimalFormat2.setGroupingUsed(false);
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) decimalFormat2.format(d3));
                        }
                    } else {
                        z10 = false;
                    }
                    btbVar.s(jh6.L0(2131753097), sk1.L(t7b.c1(z10, spannableStringBuilder3, 0.7f, null), btbVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.outline_gram_24, true);
                } else if (i == profileActivity.J4) {
                    if (profileActivity.v2 != null) {
                        String L06 = jh6.L0(2131752421);
                        TLRPC.ChatFull chatFull3 = profileActivity.v2;
                        btbVar.s(L06, String.format("%d", Integer.valueOf(Math.max(chatFull3.banned_count, chatFull3.kicked_count))), R.drawable.msg_user_remove, i != profileActivity.K4 - 1);
                    } else {
                        btbVar.o(R.drawable.msg_user_remove, jh6.L0(2131752421), i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.z4) {
                    btbVar.g(i23, i24);
                    int i28 = i + 1;
                    btbVar.o(R.drawable.msg_contact_add, jh6.L0(2131754394), profileActivity.K4 == -1 || (i28 >= profileActivity.x4 && i28 < profileActivity.y4));
                } else if (i == profileActivity.V3) {
                    btbVar.k(jh6.L0(2131745249), true);
                } else if (i == profileActivity.a4) {
                    btbVar.o(R.drawable.msg_contact_add, jh6.L0(2131754370), false);
                    btbVar.g(i23, i24);
                } else if (i == profileActivity.X3) {
                    btbVar.o(R.drawable.menu_reaction_delete_24, jh6.L0(2131751466), false);
                    btbVar.g(jwb.q7, jwb.p7);
                } else if (i == profileActivity.Y3) {
                    TLRPC.Chat M02 = profileActivity.getMessagesController().M0(Long.valueOf(-profileActivity.f5));
                    if (M02 == null || !ve2.w(2, M02)) {
                        btbVar.o(R.drawable.msg_report, jh6.L0(2131745867), false);
                    } else {
                        btbVar.o(R.drawable.msg_block2, jh6.L0(2131745866), false);
                    }
                    btbVar.g(jwb.q7, jwb.p7);
                } else if (i == profileActivity.W3) {
                    btbVar.k(jh6.L0(2131745842), false);
                    int i29 = jwb.p7;
                    btbVar.g(-1, i29);
                    btbVar.g(-1, i29);
                } else if (i == profileActivity.h3) {
                    btbVar.u(jh6.L0(2131748784), jh6.j0(), false, R.drawable.msg2_language, false);
                    btbVar.setImageLeft(23);
                } else if (i == profileActivity.g3) {
                    btbVar.o(R.drawable.msg2_notifications, jh6.L0(2131747580), true);
                } else if (i == profileActivity.i3) {
                    btbVar.o(R.drawable.msg2_secret, jh6.L0(2131746431), true);
                } else if (i == profileActivity.j3) {
                    btbVar.o(R.drawable.msg2_data, jh6.L0(2131751636), true);
                } else if (i == profileActivity.k3) {
                    btbVar.o(R.drawable.msg2_discussion, jh6.L0(2131752169), true);
                } else if (i == profileActivity.l3) {
                    btbVar.o(R.drawable.msg2_folder, jh6.L0(2131750650), true);
                } else if (i == profileActivity.n3) {
                    btbVar.o(R.drawable.msg2_sticker, jh6.L0(2131744433), true);
                } else if (i == profileActivity.m3) {
                    btbVar.o(R.drawable.msg2_battery, jh6.L0(2131746726), true);
                } else if (i == profileActivity.r3) {
                    btbVar.o(R.drawable.msg2_ask_question, jh6.L0(2131753971), true);
                } else if (i == profileActivity.s3) {
                    btbVar.o(R.drawable.msg2_help, jh6.L0(2131743814), true);
                } else if (i == profileActivity.t3) {
                    btbVar.o(R.drawable.msg2_policy, jh6.L0(2131746443), false);
                } else if (i == profileActivity.w3) {
                    btbVar.k(jh6.L0(2131751572), true);
                } else if (i == profileActivity.x3) {
                    btbVar.k(jh6.L0(2131751573), true);
                } else if (i == profileActivity.y3) {
                    btbVar.k(jh6.L0(2131751609), profileActivity.z3 != -1);
                } else if (i == profileActivity.z3) {
                    btbVar.k("Switch Backend", false);
                } else if (i == profileActivity.o3) {
                    btbVar.o(R.drawable.msg2_devices, jh6.L0(2131751414), true);
                } else if (i == profileActivity.P2) {
                    profileActivity.W.L(86);
                    profileActivity.W.H();
                    btbVar.p(jh6.L0(2131745166), profileActivity.W, false);
                    btbVar.g(jwb.v6, jwb.u6);
                    btbVar.getImageView().setPadding(0, 0, 0, am.M(8.0f));
                    btbVar.setImageLeft(12);
                    profileActivity.N2 = btbVar;
                } else if (i == profileActivity.b4) {
                    btbVar.o(R.drawable.msg_contact_add, jh6.L0(2131753038), false);
                    btbVar.g(jwb.v6, jwb.u6);
                } else if (i == profileActivity.d4) {
                    btbVar.o(R.drawable.msg_groups_create, jh6.L0(2131754365), false);
                } else if (i == profileActivity.f4) {
                    btbVar.p(jh6.L0(2131743803), new om(am.M(24.0f), am.M(24.0f), ss8.d().f), true);
                    btbVar.setImageLeft(23);
                } else if (i == profileActivity.g4) {
                    i12 = ((e) profileActivity).currentAccount;
                    o5b t = o5b.t(i12);
                    long j = t.m().amount;
                    String L07 = jh6.L0(2131748331);
                    CharSequence charSequence3 = str13;
                    if (t.e) {
                        charSequence3 = str13;
                        if (j > 0) {
                            charSequence3 = t7b.I0(t.m(), 0.85f, ' ');
                        }
                    }
                    btbVar.t(L07, charSequence3, new om(am.M(24.0f), am.M(24.0f), ss8.d().h), true);
                    btbVar.setImageLeft(23);
                } else if (i == profileActivity.h4) {
                    i11 = ((e) profileActivity).currentAccount;
                    o5b I = o5b.I(i11);
                    long j3 = I.m().amount;
                    String L08 = jh6.L0(2131748027);
                    CharSequence charSequence4 = str13;
                    if (I.e) {
                        charSequence4 = str13;
                        if (j3 > 0) {
                            charSequence4 = t7b.I0(I.m(), 0.85f, ' ');
                        }
                    }
                    btbVar.s(L08, charSequence4, R.drawable.settings_gram_24, true);
                    btbVar.setImageLeft(23);
                } else if (i == profileActivity.i4) {
                    btbVar.o(R.drawable.menu_shop, jh6.L0(2131743824), true);
                    btbVar.setImageLeft(23);
                } else if (i == profileActivity.j4) {
                    btbVar.o(R.drawable.menu_gift, jh6.L0(2131745289), false);
                    btbVar.setImageLeft(23);
                } else {
                    i5 = profileActivity.botPermissionLocation;
                    if (i == i5) {
                        String L09 = jh6.L0(2131752984);
                        cs0 cs0Var = profileActivity.t2;
                        if (cs0Var == null || !cs0Var.f()) {
                            str10 = L09;
                            z9 = false;
                        } else {
                            str10 = L09;
                            z9 = true;
                        }
                        int F2 = F(jwb.jk);
                        i10 = profileActivity.botPermissionBiometry;
                        btbVar.m(str10, z9, R.drawable.filled_access_location, F2, i10 != -1);
                    } else {
                        i6 = profileActivity.botPermissionBiometry;
                        if (i == i6) {
                            String L010 = jh6.L0(2131752986);
                            dq0 dq0Var = profileActivity.u2;
                            btbVar.m(L010, dq0Var != null && dq0Var.e, R.drawable.filled_access_fingerprint, F(jwb.mk), false);
                        } else {
                            i7 = profileActivity.botPermissionEmojiStatus;
                            if (i == i7) {
                                String L011 = jh6.L0(2131752985);
                                TLRPC.UserFull userFull4 = profileActivity.w2;
                                if (userFull4 == null || !userFull4.bot_can_manage_emoji_status) {
                                    str9 = L011;
                                    z7 = false;
                                } else {
                                    str9 = L011;
                                    z7 = true;
                                }
                                int F3 = F(jwb.hk);
                                i8 = profileActivity.botPermissionLocation;
                                if (i8 == -1) {
                                    i9 = profileActivity.botPermissionBiometry;
                                    if (i9 == -1) {
                                        z8 = false;
                                        btbVar.m(str9, z7, R.drawable.filled_access_sleeping, F3, z8);
                                    }
                                }
                                z8 = true;
                                btbVar.m(str9, z7, R.drawable.filled_access_sleeping, F3, z8);
                            }
                        }
                    }
                }
                hxb.U(btbVar.c, jwb.I6, ez8Var2);
                break;
            case 6:
                cw7 cw7Var = (cw7) view;
                if (i == profileActivity.O3) {
                    i17 = ((e) profileActivity).currentAccount;
                    SharedPreferences w1 = li7.w1(i17);
                    long j4 = profileActivity.i1;
                    if (j4 == 0) {
                        j4 = profileActivity.e1;
                        if (j4 == 0) {
                            j4 = -profileActivity.f1;
                        }
                    }
                    String p2 = pw7.p(j4, profileActivity.g1, false);
                    boolean z23 = w1.getBoolean("custom_" + p2, false);
                    boolean contains = w1.contains("notify2_" + p2);
                    int g = xz6.g("notify2_", p2, w1, 0);
                    int g2 = xz6.g("notifyuntil_", p2, w1, 0);
                    if (g == 3 && g2 != Integer.MAX_VALUE) {
                        int currentTime = g2 - profileActivity.getConnectionsManager().getCurrentTime();
                        if (currentTime <= 0) {
                            str11 = z23 ? jh6.L0(2131747576) : jh6.L0(2131747550);
                            z13 = true;
                        } else {
                            if (currentTime < 3600) {
                                str11 = jh6.Y(2131742342, "WillUnmuteIn", jh6.G(currentTime / 60, "Minutes", new Object[0]));
                            } else if (currentTime < 86400) {
                                str11 = jh6.Y(2131742342, "WillUnmuteIn", jh6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                            } else if (currentTime < 31536000) {
                                str11 = jh6.Y(2131742342, "WillUnmuteIn", jh6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                            } else {
                                z13 = false;
                                str11 = null;
                            }
                            z13 = false;
                        }
                    } else if (g == 0) {
                        if (!contains) {
                            z12 = profileActivity.getNotificationsController().w(j4);
                            if (z12) {
                                L03 = jh6.L0(2131747552);
                            } else if (z23) {
                                str11 = jh6.L0(2131747576);
                                z13 = z12;
                            } else {
                                L03 = jh6.L0(2131747550);
                            }
                            str11 = L03;
                            z13 = z12;
                        }
                        z12 = true;
                        if (z12) {
                        }
                        str11 = L03;
                        z13 = z12;
                    } else {
                        if (g != 1) {
                            z12 = false;
                            if (z12) {
                            }
                            str11 = L03;
                            z13 = z12;
                        }
                        z12 = true;
                        if (z12) {
                        }
                        str11 = L03;
                        z13 = z12;
                    }
                    if (str11 == null) {
                        str11 = jh6.L0(2131747552);
                    }
                    if (hashSet != null && !hashSet.isEmpty()) {
                        str11 = String.format(Locale.US, jh6.J0(hashSet.size(), "NotificationTopicExceptionsDesctription"), str11, Integer.valueOf(hashSet.size()));
                    }
                    cw7Var.setAnimationsEnabled(profileActivity.r5);
                    cw7Var.b(jh6.L0(2131747582), str11, 0, z13, 0, false, profileActivity.l4 >= 0, false);
                    break;
                }
                break;
            case 7:
                view.setTag(Integer.valueOf(i));
                break;
            case 8:
                ajc ajcVar = (ajc) view;
                try {
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = profileActivity.U4;
                    chatParticipant = !isEmpty ? (TLRPC.ChatParticipant) arrayList5.get(((Integer) arrayList.get(i - profileActivity.x4)).intValue()) : (TLRPC.ChatParticipant) arrayList5.get(i - profileActivity.x4);
                } catch (Exception e) {
                    lf4.f(e);
                    chatParticipant = null;
                }
                if (chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str17 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = jh6.L0(2131752391);
                            }
                            z17 = true;
                            z18 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = jh6.L0(2131752489);
                            }
                            z19 = channelParticipant.promoted_by == profileActivity.getUserConfig().e();
                            z17 = true;
                            z18 = false;
                            z16 = z18;
                            z15 = z19;
                            str12 = str17;
                            z14 = z17;
                        } else {
                            z17 = false;
                            z18 = false;
                        }
                        z19 = false;
                        z16 = z18;
                        z15 = z19;
                        str12 = str17;
                        z14 = z17;
                    } else {
                        String str18 = chatParticipant.rank;
                        if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = jh6.L0(2131752391);
                            }
                            str12 = str18;
                            z14 = true;
                            z15 = false;
                            z16 = true;
                        } else {
                            if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                                if (TextUtils.isEmpty(str18)) {
                                    str18 = jh6.L0(2131752489);
                                }
                                z15 = chatParticipant.inviter_id == profileActivity.getUserConfig().e();
                                str12 = str18;
                                z14 = true;
                            } else {
                                str12 = str18;
                                z14 = false;
                                z15 = false;
                            }
                            z16 = false;
                        }
                    }
                    TLRPC.User X15 = profileActivity.getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                    ajcVar.a(str12, z14, z16, rjc.D(X15) && ve2.h(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1))), new dy5(this, X15, str12, z14, z16, z15, (byte) 1));
                    ajcVar.e(X15, i != profileActivity.y4 + (-1));
                    break;
                }
                break;
            case 12:
                view.requestLayout();
                break;
            case 15:
                zja zjaVar = (zja) view;
                if (i == profileActivity.d3) {
                    zjaVar.setType(1);
                    break;
                } else if (i == profileActivity.b3) {
                    zjaVar.setType(0);
                    break;
                } else if (i == profileActivity.Z2) {
                    zjaVar.setType(2);
                    break;
                }
                break;
            case 17:
                ((rtb) view).setText(jh6.L0(2131753141));
                break;
            case 20:
                ((ftb) view).f(jh6.L0(2131747582), !profileActivity.getMessagesController().o2(profileActivity.a(), profileActivity.g1), false);
                break;
            case 21:
                p29 p29Var = (p29) view;
                TLRPC.UserFull userFull5 = profileActivity.w2;
                p29Var.a(userFull5 != null ? userFull5.business_location : null, profileActivity.N3 < 0 && !profileActivity.s1);
                break;
            case 22:
                k29 k29Var = (k29) view;
                k29Var.setOnTimezoneSwitchClick(new gz8(this, (byte) 1));
                TLRPC.UserFull userFull6 = profileActivity.w2;
                k29Var.a(userFull6 != null ? userFull6.business_work_hours : null, profileActivity.R4, profileActivity.S4, (profileActivity.N3 < 0 && !profileActivity.s1) || profileActivity.Q3 >= 0);
                break;
            case 23:
                u09 u09Var = (u09) view;
                TLRPC.Chat M03 = profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.w2.personal_channel_id));
                t09 t09Var = profileActivity.x2;
                u09Var.a(t09Var != null ? t09Var.d : null, M03);
                break;
            case 26:
                rtb rtbVar = (rtb) view;
                rtbVar.setLinkTextRippleColor(null);
                if (i == profileActivity.S3) {
                    profileActivity.getMessagesController().b2(profileActivity.a());
                    TLRPC.UserFull userFull7 = profileActivity.w2;
                    if (userFull7 != null) {
                        botVerification = userFull7.bot_verification;
                    } else {
                        TLRPC.ChatFull chatFull4 = profileActivity.v2;
                        botVerification = chatFull4 != null ? chatFull4.bot_verification : null;
                    }
                    if (userFull7 == null || !TLObject.hasFlag(userFull7.flags2, 33554432)) {
                        z20 = true;
                        charSequence2 = "\n\n";
                        l = null;
                    } else {
                        z20 = true;
                        charSequence2 = "\n\n";
                        l = Long.valueOf(profileActivity.w2.bot_manager_id);
                    }
                    TLRPC.UserFull userFull8 = profileActivity.w2;
                    TLRPC.PeerSettings peerSettings = userFull8 != null ? userFull8.settings : null;
                    TLRPC.User X16 = (peerSettings == null || peerSettings.bot_inviter_id == 0) ? null : profileActivity.getMessagesController().X1(Long.valueOf(peerSettings.bot_inviter_id));
                    TLRPC.User X17 = (peerSettings == null || peerSettings.bot_owner_id == 0) ? null : profileActivity.getMessagesController().X1(Long.valueOf(peerSettings.bot_owner_id));
                    if (profileActivity.l4 >= 0 || botVerification != null || l != null || X16 != null || X17 != null) {
                        rtbVar.setFixedSize(0);
                        TLRPC.User X18 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                        boolean z24 = (X18 != null && X18.bot && X18.bot_can_edit) ? z20 : false;
                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                        if (profileActivity.l4 >= 0) {
                            spannableStringBuilder4.append(am.S2(jh6.L0(z24 ? 2131746363 : 2131746365), new cb8((byte) 4, (Object) this, z24)));
                            if (botVerification != null || l != null) {
                                spannableStringBuilder4.append("\n\n\n");
                            }
                        }
                        if (botVerification != null) {
                            spannableStringBuilder4.append("x");
                            spannableStringBuilder4.setSpan(new an(botVerification.icon, rtbVar.getTextView().getPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                            spannableStringBuilder4.append(" ");
                            SpannableString spannableString2 = new SpannableString(ca7.h0(botVerification.description, false));
                            try {
                                am.c(spannableString2, z20 ? 1 : 0, false, false);
                                for (URLSpan uRLSpan : (URLSpan[]) spannableString2.getSpans(0, spannableString2.length(), URLSpan.class)) {
                                    int spanStart = spannableString2.getSpanStart(uRLSpan);
                                    int spanEnd = spannableString2.getSpanEnd(uRLSpan);
                                    String url = uRLSpan.getURL();
                                    spannableString2.removeSpan(uRLSpan);
                                    spannableString2.setSpan(new lz8(this, url, url), spanStart, spanEnd, 33);
                                }
                            } catch (Exception e2) {
                                lf4.f(e2);
                            }
                            spannableStringBuilder4.append((CharSequence) spannableString2);
                        } else if (l != null && (X1 = profileActivity.getMessagesController().X1(l)) != null) {
                            int length = spannableStringBuilder4.length();
                            spannableStringBuilder4.append("</>");
                            spannableStringBuilder4.setSpan(new wo2(R.drawable.managed_bot), length, spannableStringBuilder4.length(), 33);
                            spannableStringBuilder4.append(" ");
                            spannableStringBuilder4.append(am.P2(jh6.Z(2131746367, rjc.p(X1)), jwb.Xc, ez8Var, new iz8(this, l, (byte) 0), false));
                        }
                        if (X16 != null || X17 != null) {
                            if (spannableStringBuilder4.length() > 0) {
                                spannableStringBuilder4.append(charSequence2);
                            }
                            if (X16 != null) {
                                final long j5 = X16.id;
                                final byte b2 = 0;
                                spannableStringBuilder4.append(am.P2(jh6.Z(2131746370, rjc.r(X16)), jwb.Xc, ez8Var, new Runnable(this) { // from class: jz8
                                    public final /* synthetic */ uz8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        long j6 = j5;
                                        uz8 uz8Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                uz8Var.f.presentFragment(ProfileActivity.b3(j6));
                                                break;
                                            default:
                                                uz8Var.f.presentFragment(ProfileActivity.b3(j6));
                                                break;
                                        }
                                    }
                                }, false));
                            }
                            if (X17 != null) {
                                if (X16 != null) {
                                    spannableStringBuilder4.append("\n");
                                }
                                final long j6 = X17.id;
                                final byte b3 = 1;
                                spannableStringBuilder4.append(am.P2(jh6.Z(2131746371, rjc.r(X17)), jwb.Xc, ez8Var, new Runnable(this) { // from class: jz8
                                    public final /* synthetic */ uz8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        long j62 = j6;
                                        uz8 uz8Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                uz8Var.f.presentFragment(ProfileActivity.b3(j62));
                                                break;
                                            default:
                                                uz8Var.f.presentFragment(ProfileActivity.b3(j62));
                                                break;
                                        }
                                    }
                                }, false));
                            }
                        }
                        rtbVar.setLinkTextRippleColor(Integer.valueOf(jwb.r1(0.2f, F(jwb.B6))));
                        rtbVar.setText(spannableStringBuilder4);
                        break;
                    } else {
                        rtbVar.setFixedSize(14);
                        rtbVar.setText(null);
                        break;
                    }
                } else if (i == profileActivity.U3) {
                    TLRPC.User X19 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                    if (X19 == null || !X19.bot || !X19.bot_can_edit) {
                        rtbVar.setFixedSize(0);
                        String r = rjc.r(X19);
                        TLRPC.UserFull userFull9 = profileActivity.w2;
                        rtbVar.setText(jh6.Z(2131746373, r, ec.K0((userFull9 == null || (starrefprogram = userFull9.starref_program) == null) ? 0 : starrefprogram.commission_permille)));
                        break;
                    } else {
                        rtbVar.setFixedSize(0);
                        String r2 = rjc.r(X19);
                        TLRPC.UserFull userFull10 = profileActivity.w2;
                        rtbVar.setText(jh6.Z(2131746372, r2, ec.K0((userFull10 == null || (starrefprogram2 = userFull10.starref_program) == null) ? 0 : starrefprogram2.commission_permille)));
                        break;
                    }
                }
                break;
            case 27:
                bc bcVar = (bc) view;
                bcVar.a(F(jwb.jk), R.drawable.filled_affiliate, jh6.L0(2131746374), null);
                TLRPC.UserFull userFull11 = profileActivity.w2;
                bcVar.setPercent((userFull11 == null || (starrefprogram3 = userFull11.starref_program) == null) ? null : ec.K0(starrefprogram3.commission_permille));
                break;
            case 32:
                TextView textView = (TextView) view;
                textView.setPadding(am.M(16.0f), am.M(10.0f), am.M(16.0f), am.M(10.0f));
                if (i == profileActivity.m4) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("⚠️");
                    wo2 wo2Var = new wo2(R.drawable.round_warn);
                    wo2Var.d(am.M(1.0f));
                    wo2Var.y = jwb.w0(jwb.lk, ez8Var2);
                    profileActivity.q7 = wo2Var;
                    spannableStringBuilder5.setSpan(wo2Var, 0, spannableStringBuilder5.length(), 33);
                    spannableStringBuilder5.append((CharSequence) " ");
                    spannableStringBuilder5.append((CharSequence) jh6.Z(2131746279, rjc.l(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)))));
                    textView.setText(spannableStringBuilder5);
                    break;
                }
                break;
            case 33:
                zp2 zp2Var = (zp2) view;
                if (profileActivity.F2 != null) {
                    i19 = ((e) profileActivity).currentAccount;
                    zp2Var.a(i19, profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.F2.linked_community_id)));
                    break;
                } else if (profileActivity.e1 != 0 && (X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1))) != null) {
                    i18 = ((e) profileActivity).currentAccount;
                    zp2Var.a(i18, profileActivity.getMessagesController().M0(Long.valueOf(X12.linked_community_id)));
                    break;
                }
                break;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View pz8Var;
        View view;
        View qz8Var;
        View view2;
        ProfileActivity profileActivity = this.f;
        byte b = 0;
        Context context = this.d;
        ez8 ez8Var = this.c;
        switch (i) {
            case 1:
                view = new yk5(this.d, jwb.L6, 18, 7, false, ez8Var);
                pz8Var = view;
                break;
            case 2:
            case 19:
            case ru7.S /* 30 */:
                nz8 nz8Var = new nz8(18, ez8Var, this.d, i == 30, i == 19);
                nz8Var.setContentDescriptionValueFirst(true);
                view = nz8Var;
                pz8Var = view;
                break;
            case 3:
                oz8 oz8Var = new oz8(this, context, profileActivity, ez8Var);
                profileActivity.B6 = oz8Var;
                view2 = oz8Var;
                pz8Var = view2;
                break;
            case 4:
                view2 = new za2(this, context, ez8Var);
                pz8Var = view2;
                break;
            case 5:
                View qr3Var = new qr3(context, ez8Var);
                qr3Var.setPadding(am.M(20.0f), am.M(4.0f), 0, 0);
                pz8Var = qr3Var;
                break;
            case 6:
                pz8Var = new pz8(context, 18, 70, false, ez8Var);
                break;
            case 7:
                pz8Var = new mka(context, (gp9) null);
                break;
            case 8:
                view = new ajc(profileActivity.z4 == -1 ? 9 : 6, 0, ez8Var, this.d, true, false);
                pz8Var = view;
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                rtb rtbVar = new rtb(10, ez8Var, context);
                rtbVar.getTextView().setGravity(1);
                hxb.X(rtbVar.getTextView(), jwb.A6, ez8Var);
                rtbVar.getTextView().setMovementMethod(null);
                rtbVar.setText(am.D0());
                rtbVar.getTextView().setPadding(0, am.M(14.0f), 0, am.M(14.0f));
                pz8Var = rtbVar;
                break;
            case 11:
            case 31:
                qz8Var = new qz8(context, am.M(i == 31 ? 12.0f : 6.0f));
                qz8Var.setTag(-33024);
                pz8Var = qz8Var;
                break;
            case 12:
                qz8Var = new rz8(this, context);
                qz8Var.setBackground(new ColorDrawable(0));
                qz8Var.setTag(-33024);
                pz8Var = qz8Var;
                break;
            case 13:
                if (profileActivity.O.getParent() != null) {
                    ((ViewGroup) profileActivity.O.getParent()).removeView(profileActivity.O);
                }
                View view3 = profileActivity.O;
                view3.setTag(-33024);
                pz8Var = view3;
                break;
            case 15:
                view2 = new tz8(this, context, ez8Var);
                pz8Var = view2;
                break;
            case 17:
                pz8Var = new rtb(context, ez8Var);
                break;
            case 18:
            case 24:
                pz8Var = new a39(context, i == 18 ? 0 : 1, ez8Var);
                break;
            case 20:
                pz8Var = new ftb(18, ez8Var, context, false);
                break;
            case 21:
                pz8Var = new p29(context, ez8Var);
                break;
            case 22:
                pz8Var = new sz8(context, ez8Var);
                break;
            case 23:
                pz8Var = new kz8(profileActivity, ez8Var);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                l61 l61Var = new l61(ez8Var, context, true);
                l61Var.f();
                l61Var.i(jh6.M0(2131746366, null), false, true);
                l61Var.setOnClickListener(new gz8(this, b));
                frameLayout.addView(l61Var, b1f.d(-1, 48.0f, ru7.D1, 18.0f, 14.0f, 18.0f, 14.0f));
                view2 = frameLayout;
                pz8Var = view2;
                break;
            case 26:
                pz8Var = new rtb(context, ez8Var);
                break;
            case 27:
                pz8Var = new bc(context, ez8Var);
                break;
            case 28:
                View n82Var = new n82(context, (byte) 21);
                n82Var.setTag(-33024);
                pz8Var = n82Var;
                break;
            case 32:
                pz8Var = new g09(profileActivity, context);
                break;
            case 33:
                pz8Var = new zp2(context, ez8Var);
                break;
        }
        if (i != 13) {
            pz8Var.setLayoutParams(new lf9(-1, -2));
        }
        return new ie9(pz8Var);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        View view = zf9Var.a;
        ProfileActivity profileActivity = this.f;
        if (view == profileActivity.O) {
            profileActivity.Q = true;
        }
        if (view instanceof ltb) {
            ((ltb) view).a.setLoading(profileActivity.o5);
            ((ltb) view).b.setLoading(profileActivity.o5);
        }
    }

    @Override // df9
    public final void z(zf9 zf9Var) {
        View view = zf9Var.a;
        ProfileActivity profileActivity = this.f;
        if (view == profileActivity.O) {
            profileActivity.Q = false;
        }
    }
}

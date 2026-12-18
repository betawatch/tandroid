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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s79 extends an9 {
    public final e79 c;
    public final Context d;
    public final HashMap e = new HashMap();
    public final /* synthetic */ ProfileActivity f;

    public s79(ProfileActivity profileActivity, Context context) {
        this.f = profileActivity;
        this.c = profileActivity.R5;
        this.d = context;
    }

    @Override // gn9
    public final void A(co9 co9Var) {
        int b = co9Var.b();
        ProfileActivity profileActivity = this.f;
        if (b == profileActivity.S2) {
            profileActivity.Q2 = null;
        }
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        ProfileActivity profileActivity = this.f;
        if (profileActivity.j3 != -1) {
            int b = co9Var.b();
            if (b != profileActivity.j3 && b != profileActivity.X2 && b != profileActivity.l3 && b != profileActivity.k3 && b != profileActivity.Z2 && b != profileActivity.a3 && b != profileActivity.D3 && b != profileActivity.m3 && b != profileActivity.n3 && b != profileActivity.u3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.q3 && b != profileActivity.v3 && b != profileActivity.w3 && b != profileActivity.z3 && b != profileActivity.A3 && b != profileActivity.B3 && b != profileActivity.C3 && b != profileActivity.S2 && b != profileActivity.g4 && b != profileActivity.i4 && b != profileActivity.m4 && b != profileActivity.l4 && b != profileActivity.p3 && b != profileActivity.Y2 && b != profileActivity.U2 && b != profileActivity.j4 && b != profileActivity.k4 && b != profileActivity.r4) {
                return false;
            }
        } else {
            View view = co9Var.a;
            if (view instanceof wtc) {
                Object currentObject = ((wtc) view).getCurrentObject();
                if ((currentObject instanceof TLRPC.User) && muc.D((TLRPC.User) currentObject)) {
                    return false;
                }
            }
            int i = co9Var.f;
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
                    SpannableString spannableString = new SpannableString(y40.i("@", tL_username.username));
                    HashMap hashMap = this.e;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                    if (clickableSpan == null) {
                        k79 k79Var = new k79(this, tL_username, tL_username.username);
                        hashMap.put(tL_username, k79Var);
                        clickableSpan = k79Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new bw4(j6c.Rc, this.c), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = on6.M0(2131743190, null);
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
        return j6c.u0(i, this.f.R5);
    }

    @Override // gn9
    public final int b() {
        return this.f.R2;
    }

    @Override // gn9
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        ProfileActivity profileActivity = this.f;
        if (i == profileActivity.H3 || i == profileActivity.z4 || i == profileActivity.i3 || i == profileActivity.W2 || i == profileActivity.t3 || i == profileActivity.y3 || i == profileActivity.t4) {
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
        if (i == profileActivity.w4 || i == profileActivity.x4 || i == profileActivity.Z3 || i == profileActivity.b4 || i == profileActivity.a4 || i == profileActivity.D4 || i == profileActivity.E4 || i == profileActivity.F4 || i == profileActivity.G4 || i == profileActivity.M4 || i == profileActivity.C4 || i == profileActivity.S4 || i == profileActivity.R4 || i == profileActivity.Y3 || i == profileActivity.j3 || i == profileActivity.l3 || i == profileActivity.k3 || i == profileActivity.m3 || i == profileActivity.n3 || i == profileActivity.u3 || i == profileActivity.r3 || i == profileActivity.o3 || i == profileActivity.q3 || i == profileActivity.v3 || i == profileActivity.w3 || i == profileActivity.z3 || i == profileActivity.A3 || i == profileActivity.B3 || i == profileActivity.C3 || i == profileActivity.S2 || i == profileActivity.g4 || i == profileActivity.e4 || i == profileActivity.d4 || i == profileActivity.p3 || i == profileActivity.m4 || i == profileActivity.l4 || i == profileActivity.H4 || i == profileActivity.I4 || i == profileActivity.J4) {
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
        if (i == profileActivity.T4 || i == profileActivity.N4 || i == profileActivity.s4 || i == profileActivity.y4 || i == profileActivity.h3 || i == profileActivity.s3 || i == profileActivity.x3 || i == profileActivity.T2 || i == profileActivity.f3 || i == profileActivity.b3 || i == profileActivity.n4 || i == profileActivity.c4 || i == profileActivity.f4 || i == profileActivity.V2 || i == profileActivity.d3 || i == profileActivity.L4 || i == profileActivity.v4 || i == profileActivity.K4 || i == profileActivity.q4) {
            return 7;
        }
        if (i >= profileActivity.A4 && i < profileActivity.B4) {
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
        if (i == profileActivity.Q4) {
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
        if (i == profileActivity.V3 || i == profileActivity.X3) {
            return 26;
        }
        if (i == profileActivity.p4) {
            return 32;
        }
        if (i == profileActivity.r4) {
            return 33;
        }
        if (i == profileActivity.W3) {
            return 27;
        }
        return (i == profileActivity.I3 || i == profileActivity.J3) ? 28 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x1024  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x1028  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x10c5  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x10d9  */
    /* JADX WARN: Removed duplicated region for block: B:773:0x1105  */
    /* JADX WARN: Removed duplicated region for block: B:796:0x1137  */
    /* JADX WARN: Removed duplicated region for block: B:797:0x10cb  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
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
        ArrayList arrayList = profileActivity.Y4;
        HashSet hashSet = profileActivity.q5;
        e79 e79Var = profileActivity.R5;
        int i20 = co9Var.f;
        View view = co9Var.a;
        e79 e79Var2 = this.c;
        String str13 = "";
        switch (i20) {
            case 1:
                qq5 qq5Var = (qq5) view;
                if (i == profileActivity.H3) {
                    if (!dg2.T(profileActivity.I2) || profileActivity.I2.megagroup || profileActivity.O3 == -1) {
                        qq5Var.setText(on6.L0(2131748882));
                    } else {
                        qq5Var.setText(on6.L0(2131745832));
                    }
                } else if (i == profileActivity.z4) {
                    qq5Var.setText(on6.L0(2131752343));
                } else if (i == profileActivity.i3) {
                    qq5Var.setText(on6.L0(2131745587));
                } else if (i == profileActivity.W2) {
                    qq5Var.setText(on6.L0(2131754705));
                } else if (i == profileActivity.t3) {
                    qq5Var.setText(on6.L0(2131745077));
                } else if (i == profileActivity.y3) {
                    qq5Var.setText(on6.L0(2131745084));
                } else if (i == profileActivity.t4) {
                    qq5Var.setText(on6.L0(2131752983));
                }
                int F = F(j6c.F6);
                RectF rectF = ProfileActivity.v7;
                qq5Var.setTextColor(F);
                break;
            case 2:
            case 19:
            case v18.S /* 30 */:
                l3c l3cVar = (l3c) view;
                if (i == profileActivity.Y2) {
                    TLRPC.UserFull Y1 = profileActivity.getMessagesController().Y1(profileActivity.h1);
                    if (Y1 != null && Y1.birthday != null) {
                        boolean d = kl0.d(Y1);
                        TL_account.TL_birthday tL_birthday = Y1.birthday;
                        boolean z21 = (tL_birthday.flags & 1) != 0;
                        int years = z21 ? Period.between(LocalDate.of(tL_birthday.year, tL_birthday.month, tL_birthday.day), LocalDate.now()).getYears() : -1;
                        String k0 = UserInfoActivity.k0(Y1.birthday);
                        if (z21) {
                            b = 1;
                            Z = on6.G(years, d ? "ProfileBirthdayTodayValueYear" : "ProfileBirthdayValueYear", k0);
                        } else {
                            b = 1;
                            Z = on6.Z(d ? 2131746329 : 2131746326, k0);
                        }
                        l3cVar.c(m14.q(Z, l3cVar.a, new e59(this, co9Var, i, b)), on6.L0(d ? 2131746330 : 2131746332), (!profileActivity.t1 && profileActivity.S3 == -1 && profileActivity.T3 == -1) ? false : true);
                        if (!profileActivity.v1 && d && !profileActivity.getMessagesController().O3()) {
                            z6 = true;
                            z5 = z6;
                            z4 = false;
                        }
                    }
                    z6 = false;
                    z5 = z6;
                    z4 = false;
                } else {
                    if (i == profileActivity.K3) {
                        TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1));
                        if (X13 != null) {
                            if (!TextUtils.isEmpty(profileActivity.l5)) {
                                L02 = cyb.i(new StringBuilder("+"), profileActivity.l5, om8.g());
                                str8 = profileActivity.l5;
                            } else if (!TextUtils.isEmpty(X13.phone)) {
                                String i21 = cyb.i(new StringBuilder("+"), X13.phone, om8.g());
                                str8 = X13.phone;
                                L02 = i21;
                            }
                            boolean z22 = str8 == null && str8.matches("888\\d{8}");
                            profileActivity.j5 = z22;
                            z = false;
                            l3cVar.c(L02, on6.L0(!z22 ? 2131754236 : 2131746897), false);
                        }
                        L02 = on6.L0(2131746900);
                        str8 = null;
                        if (str8 == null) {
                        }
                        profileActivity.j5 = z22;
                        z = false;
                        l3cVar.c(L02, on6.L0(!z22 ? 2131754236 : 2131746897), false);
                    } else {
                        if (i == profileActivity.L3) {
                            TLRPC.UserFull Y12 = profileActivity.getMessagesController().Y1(profileActivity.h1);
                            if (Y12 != null) {
                                TLRPC.TL_textWithEntities tL_textWithEntities = Y12.note;
                                i4 = ((e) profileActivity).currentAccount;
                                if (ztc.h(i4).p()) {
                                    h0 = ug7.h0(tL_textWithEntities, false);
                                    if (!(h0 instanceof SpannableStringBuilder)) {
                                        h0 = new SpannableStringBuilder(h0);
                                    }
                                    cm.c((SpannableStringBuilder) h0, 1, false, false);
                                } else {
                                    h0 = ug7.h0(ug7.E5(tL_textWithEntities), false);
                                }
                                l3cVar.d(h0, on6.L0(2131746256), on6.L0(2131746255));
                            }
                        } else if (i == profileActivity.P3) {
                            ArrayList arrayList2 = new ArrayList();
                            if (profileActivity.h1 != 0) {
                                TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1));
                                if (X14 != null) {
                                    arrayList2.addAll(X14.usernames);
                                    if (!TextUtils.isEmpty(X14.username)) {
                                        tL_username = gl3.b(X14.username, arrayList2);
                                        str5 = X14.username;
                                        ArrayList arrayList3 = X14 != null ? new ArrayList() : new ArrayList(X14.usernames);
                                        if (TextUtils.isEmpty(str5)) {
                                            int i22 = 0;
                                            while (true) {
                                                if (i22 < arrayList3.size()) {
                                                    TLRPC.TL_username tL_username2 = (TLRPC.TL_username) arrayList3.get(i22);
                                                    if (tL_username2 == null || !tL_username2.active || TextUtils.isEmpty(tL_username2.username)) {
                                                        i22++;
                                                    } else {
                                                        str5 = tL_username2.username;
                                                        tL_username = tL_username2;
                                                    }
                                                }
                                            }
                                        }
                                        String L04 = on6.L0(2131743196);
                                        if (str5 == null) {
                                            String concat = "@".concat(str5);
                                            if (tL_username == null || tL_username.editable) {
                                                str7 = concat;
                                            } else {
                                                SpannableString spannableString = new SpannableString(concat);
                                                HashMap hashMap = this.e;
                                                ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                                                if (clickableSpan == null) {
                                                    k79 k79Var = new k79(this, tL_username, tL_username.username);
                                                    hashMap.put(tL_username, k79Var);
                                                    clickableSpan = k79Var;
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
                                        z2 = !profileActivity.v1;
                                        str4 = L04;
                                    }
                                }
                                tL_username = null;
                                str5 = null;
                                if (X14 != null) {
                                }
                                if (TextUtils.isEmpty(str5)) {
                                }
                                String L042 = on6.L0(2131743196);
                                if (str5 == null) {
                                }
                                ArrayList arrayList42 = arrayList3;
                                str3 = str7;
                                arrayList2 = arrayList42;
                                z2 = !profileActivity.v1;
                                str4 = L042;
                            } else if (profileActivity.I2 != null) {
                                TLRPC.Chat M0 = profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.i1));
                                str5 = dg2.K(M0, false);
                                if (M0 != null) {
                                    arrayList2.addAll(M0.usernames);
                                }
                                if (dg2.t0(M0)) {
                                    z3 = !profileActivity.v1;
                                    StringBuilder sb = new StringBuilder();
                                    wz8.A(profileActivity.getMessagesController().S2, "/", str5, sb);
                                    String str14 = str13;
                                    if (profileActivity.j1 != 0) {
                                        str14 = "/" + profileActivity.j1;
                                    }
                                    sb.append(str14);
                                    str6 = sb.toString();
                                    str4 = on6.L0(2131748834);
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(profileActivity.getMessagesController().S2);
                                    sb2.append("/c/");
                                    sb2.append(profileActivity.i1);
                                    String str15 = str13;
                                    if (profileActivity.j1 != 0) {
                                        str15 = "/" + profileActivity.j1;
                                    }
                                    sb2.append(str15);
                                    String sb3 = sb2.toString();
                                    str4 = on6.L0(2131748830);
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
                            l3cVar.c(str3, E(str5, arrayList2, str4), profileActivity.J3 == -1 && !(!profileActivity.t1 && profileActivity.S3 == -1 && profileActivity.T3 == -1) && profileActivity.Y2 < 0);
                            z4 = z2;
                            z5 = false;
                        } else if (i == profileActivity.M3) {
                            TLRPC.ChatFull chatFull = profileActivity.y2;
                            if (chatFull != null) {
                                TLRPC.ChannelLocation channelLocation = chatFull.location;
                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                    z = false;
                                    l3cVar.c(((TLRPC.TL_channelLocation) channelLocation).address, on6.L0(2131753946), false);
                                }
                            }
                        } else if (i == profileActivity.X2) {
                            i3 = ((e) profileActivity).currentAccount;
                            TLRPC.User f = ztc.h(i3).f();
                            l3cVar.c((f == null || (str2 = f.phone) == null || str2.length() == 0) ? on6.L0(2131747438) : cyb.i(new StringBuilder("+"), f.phone, om8.g()), on6.L0(2131743780), true);
                            z = false;
                            l3cVar.setContentDescriptionValueFirst(false);
                        } else {
                            z = false;
                            if (i == profileActivity.Z2) {
                                i2 = ((e) profileActivity).currentAccount;
                                TLRPC.User f2 = ztc.h(i2).f();
                                String L05 = on6.L0(2131743196);
                                if (f2 == null || f2.usernames.size() <= 0) {
                                    String p = muc.p(f2);
                                    if (f2 == null || TextUtils.isEmpty(p)) {
                                        L0 = on6.L0(2131743183);
                                        charSequence = L05;
                                    } else {
                                        L0 = y40.i("@", p);
                                        charSequence = L05;
                                    }
                                } else {
                                    int i23 = 0;
                                    while (true) {
                                        if (i23 < f2.usernames.size()) {
                                            TLRPC.TL_username tL_username3 = f2.usernames.get(i23);
                                            if (tL_username3 == null || !tL_username3.active || TextUtils.isEmpty(tL_username3.username)) {
                                                i23++;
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
                                    L0 = (str == null || TextUtils.isEmpty(str)) ? on6.L0(2131743183) : "@".concat(str);
                                    charSequence = E(str, f2.usernames, L05);
                                }
                                l3cVar.c(L0, charSequence, true);
                                l3cVar.setContentDescriptionValueFirst(true);
                            }
                        }
                        z = false;
                    }
                    z5 = z;
                    z4 = z5;
                }
                if (z5) {
                    Drawable drawable = l3cVar.getContext().getDrawable(R.drawable.msg_input_gift);
                    int q2 = profileActivity.q2(j6c.P6);
                    RectF rectF2 = ProfileActivity.v7;
                    drawable.setColorFilter(new PorterDuffColorFilter(q2, PorterDuff.Mode.MULTIPLY));
                    profileActivity.q7 = drawable;
                    if (muc.c(profileActivity.z2)) {
                        l3cVar.setImage(null);
                        l3cVar.setImageClickListener(null);
                    } else {
                        l3cVar.b(drawable, on6.L0(2131749412));
                        l3cVar.setImageClickListener(new z49(profileActivity, (byte) 12));
                    }
                } else if (z4) {
                    Drawable drawable2 = l3cVar.getContext().getDrawable(R.drawable.header_qr_24);
                    int q22 = profileActivity.q2(j6c.p8);
                    RectF rectF3 = ProfileActivity.v7;
                    drawable2.setColorFilter(new PorterDuffColorFilter(q22, PorterDuff.Mode.MULTIPLY));
                    profileActivity.r7 = drawable2;
                    l3cVar.b(drawable2, on6.L0(2131750399));
                    l3cVar.setImageClickListener(new z49(profileActivity, (byte) 12));
                } else {
                    l3cVar.setImage(null);
                    l3cVar.setImageClickListener(null);
                }
                l3cVar.setTag(Integer.valueOf(i));
                l3cVar.a.setLoading(profileActivity.r5);
                l3cVar.b.setLoading(profileActivity.r5);
                break;
            case 3:
                s1 s1Var = (s1) view;
                if (i == profileActivity.N3) {
                    TLRPC.User user = profileActivity.z2.user;
                    if (user == null) {
                        user = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.z2.id));
                    }
                    s1Var.f(profileActivity.z2.about, on6.L0(2131743287), profileActivity.v2 || !(user == null || !user.premium || profileActivity.z2.about == null));
                    break;
                } else if (i == profileActivity.O3) {
                    String str16 = profileActivity.y2.about;
                    while (str16.contains("\n\n\n")) {
                        str16 = str16.replace("\n\n\n", "\n\n");
                    }
                    s1Var.f(str16, on6.L0(2131751418), dg2.T(profileActivity.I2) && !profileActivity.I2.megagroup);
                    break;
                } else if (i == profileActivity.a3) {
                    TLRPC.UserFull userFull = profileActivity.z2;
                    if (userFull == null || !TextUtils.isEmpty(userFull.about)) {
                        TLRPC.UserFull userFull2 = profileActivity.z2;
                        s1Var.f(userFull2 == null ? on6.L0(2131748461) : userFull2.about, on6.L0(2131743287), profileActivity.getUserConfig().p());
                        TLRPC.UserFull userFull3 = profileActivity.z2;
                        profileActivity.D2 = userFull3 != null ? userFull3.about : null;
                    } else {
                        s1Var.f(on6.L0(2131743287), on6.L0(2131743286), false);
                        profileActivity.D2 = null;
                    }
                    s1Var.setMoreButtonDisabled(true);
                    break;
                }
                break;
            case 4:
            case 18:
            case 24:
                b3c b3cVar = (b3c) view;
                int i24 = j6c.g6;
                int i25 = j6c.A6;
                b3cVar.g(i24, i25);
                b3cVar.setTag(Integer.valueOf(i25));
                if (i == profileActivity.w4) {
                    int i26 = profileActivity.getMessagesController().a1(Integer.valueOf(gl3.h(profileActivity.l1))).ttl;
                    b3cVar.q(on6.L0(2131748269), i26 == 0 ? on6.L0(2131744959) : on6.c0(i26), false, false);
                } else if (i == profileActivity.R4) {
                    b3cVar.k(on6.L0(2131743433), false);
                    b3cVar.g(-1, j6c.j7);
                } else if (i == profileActivity.x4) {
                    fx5 fx5Var = new fx5();
                    TLRPC.EncryptedChat a1 = profileActivity.getMessagesController().a1(Integer.valueOf(gl3.h(profileActivity.l1)));
                    byte[] bArr = a1.key_hash;
                    fx5Var.a = bArr;
                    if (bArr == null) {
                        byte[] bArr2 = a1.auth_key;
                        Typeface typeface = cm.a;
                        byte[] bArr3 = new byte[16];
                        z11 = false;
                        System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                        fx5Var.a = bArr3;
                        a1.key_hash = bArr3;
                    } else {
                        z11 = false;
                    }
                    fx5Var.invalidateSelf();
                    b3cVar.v(on6.L0(2131751091), fx5Var, z11);
                    b3cVar.setValueImageAlignedToValue(true);
                } else if (i == profileActivity.S4) {
                    b3cVar.g(-1, j6c.i6);
                    if (profileActivity.I2.megagroup) {
                        b3cVar.k(on6.L0(2131746267), false);
                    } else {
                        b3cVar.k(on6.L0(2131746268), false);
                    }
                } else if (i == profileActivity.D4) {
                    TLRPC.ChatFull chatFull2 = profileActivity.y2;
                    TLRPC.Chat chat = profileActivity.I2;
                    if (chatFull2 != null) {
                        if (!dg2.T(chat) || profileActivity.I2.megagroup) {
                            b3cVar.s(on6.L0(2131752343), on6.E(profileActivity.y2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.N4 + (-1));
                        } else {
                            b3cVar.s(on6.L0(2131752249), on6.E(profileActivity.y2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.N4 + (-1));
                        }
                    } else if (!dg2.T(chat) || profileActivity.I2.megagroup) {
                        b3cVar.o(R.drawable.msg_groups, on6.L0(2131752343), i != profileActivity.N4 + (-1));
                    } else {
                        b3cVar.o(R.drawable.msg_groups, on6.L0(2131752249), i != profileActivity.N4 + (-1));
                    }
                } else if (i == profileActivity.E4) {
                    if (profileActivity.y2 != null) {
                        b3cVar.s(on6.L0(2131743956), String.format("%d", Integer.valueOf(profileActivity.y2.requests_pending)), R.drawable.msg_requests, i != profileActivity.N4 - 1);
                    }
                } else if (i == profileActivity.F4) {
                    if (profileActivity.y2 != null) {
                        b3cVar.s(on6.L0(2131752486), String.format("%d", Integer.valueOf(profileActivity.y2.admins_count)), R.drawable.msg_admins, i != profileActivity.N4 - 1);
                    } else {
                        b3cVar.o(R.drawable.msg_admins, on6.L0(2131752486), i != profileActivity.N4 - 1);
                    }
                } else if (i == profileActivity.G4) {
                    b3cVar.o(R.drawable.msg_customize, on6.L0(2131752488), i != profileActivity.N4 - 1);
                } else if (i == profileActivity.J4) {
                    i15 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c = hv0.g(i15).c(-profileActivity.i1);
                    i16 = ((e) profileActivity).currentAccount;
                    long i27 = hv0.g(i16).i(-profileActivity.i1);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i27 > 0) {
                        double d2 = i27 / 1.0E9d;
                        if (d2 > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) cm.p0((int) d2, 0));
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
                        spannableStringBuilder.append((CharSequence) "XTR ").append((CharSequence) fhb.Q0(c, 0.777f, ' '));
                    }
                    b3cVar.s(on6.L0(2131752250), rl1.L(fhb.j1(false, spannableStringBuilder, 0.7f, null), b3cVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_feature_paid, true);
                } else if (i == profileActivity.H4) {
                    i14 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c2 = hv0.g(i14).c(profileActivity.h1);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (c2.amount > 0) {
                        spannableStringBuilder2.append((CharSequence) "XTR ").append((CharSequence) fhb.Q0(c2, 0.777f, ' '));
                    }
                    b3cVar.s(on6.L0(2131753098), rl1.L(fhb.j1(false, spannableStringBuilder2, 0.7f, null), b3cVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_premium_main, true);
                } else if (i == profileActivity.I4) {
                    i13 = ((e) profileActivity).currentAccount;
                    long i28 = hv0.g(i13).i(profileActivity.h1);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    if (i28 > 0) {
                        double d3 = i28 / 1.0E9d;
                        if (d3 > 1000.0d) {
                            z10 = false;
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) cm.p0((int) d3, 0));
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
                    b3cVar.s(on6.L0(2131753097), rl1.L(fhb.j1(z10, spannableStringBuilder3, 0.7f, null), b3cVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.outline_gram_24, true);
                } else if (i == profileActivity.M4) {
                    if (profileActivity.y2 != null) {
                        String L06 = on6.L0(2131752421);
                        TLRPC.ChatFull chatFull3 = profileActivity.y2;
                        b3cVar.s(L06, String.format("%d", Integer.valueOf(Math.max(chatFull3.banned_count, chatFull3.kicked_count))), R.drawable.msg_user_remove, i != profileActivity.N4 - 1);
                    } else {
                        b3cVar.o(R.drawable.msg_user_remove, on6.L0(2131752421), i != profileActivity.N4 - 1);
                    }
                } else if (i == profileActivity.C4) {
                    b3cVar.g(i24, i25);
                    int i29 = i + 1;
                    b3cVar.o(R.drawable.msg_contact_add, on6.L0(2131754394), profileActivity.N4 == -1 || (i29 >= profileActivity.A4 && i29 < profileActivity.B4));
                } else if (i == profileActivity.Y3) {
                    b3cVar.k(on6.L0(2131745197), true);
                } else if (i == profileActivity.d4) {
                    b3cVar.o(R.drawable.msg_contact_add, on6.L0(2131754370), false);
                    b3cVar.g(i24, i25);
                } else if (i == profileActivity.a4) {
                    b3cVar.o(R.drawable.menu_reaction_delete_24, on6.L0(2131751466), false);
                    b3cVar.g(j6c.k7, j6c.j7);
                } else if (i == profileActivity.b4) {
                    TLRPC.Chat M02 = profileActivity.getMessagesController().M0(Long.valueOf(-profileActivity.i5));
                    if (M02 == null || !dg2.w(2, M02)) {
                        b3cVar.o(R.drawable.msg_report, on6.L0(2131745815), false);
                    } else {
                        b3cVar.o(R.drawable.msg_block2, on6.L0(2131745814), false);
                    }
                    b3cVar.g(j6c.k7, j6c.j7);
                } else if (i == profileActivity.Z3) {
                    b3cVar.k(on6.L0(2131745790), false);
                    int i30 = j6c.j7;
                    b3cVar.g(-1, i30);
                    b3cVar.g(-1, i30);
                } else if (i == profileActivity.k3) {
                    b3cVar.u(on6.L0(2131748739), on6.j0(), false, R.drawable.msg2_language, false);
                    b3cVar.setImageLeft(23);
                } else if (i == profileActivity.j3) {
                    b3cVar.o(R.drawable.msg2_notifications, on6.L0(2131747528), true);
                } else if (i == profileActivity.l3) {
                    b3cVar.o(R.drawable.msg2_secret, on6.L0(2131746379), true);
                } else if (i == profileActivity.m3) {
                    b3cVar.o(R.drawable.msg2_data, on6.L0(2131751636), true);
                } else if (i == profileActivity.n3) {
                    b3cVar.o(R.drawable.msg2_discussion, on6.L0(2131752169), true);
                } else if (i == profileActivity.o3) {
                    b3cVar.o(R.drawable.msg2_folder, on6.L0(2131750650), true);
                } else if (i == profileActivity.q3) {
                    b3cVar.o(R.drawable.msg2_sticker, on6.L0(2131744381), true);
                } else if (i == profileActivity.p3) {
                    b3cVar.o(R.drawable.msg2_battery, on6.L0(2131746674), true);
                } else if (i == profileActivity.u3) {
                    b3cVar.o(R.drawable.msg2_ask_question, on6.L0(2131753971), true);
                } else if (i == profileActivity.v3) {
                    b3cVar.o(R.drawable.msg2_help, on6.L0(2131743762), true);
                } else if (i == profileActivity.w3) {
                    b3cVar.o(R.drawable.msg2_policy, on6.L0(2131746391), false);
                } else if (i == profileActivity.z3) {
                    b3cVar.k(on6.L0(2131751572), true);
                } else if (i == profileActivity.A3) {
                    b3cVar.k(on6.L0(2131751573), true);
                } else if (i == profileActivity.B3) {
                    b3cVar.k(on6.L0(2131751609), profileActivity.C3 != -1);
                } else if (i == profileActivity.C3) {
                    b3cVar.k("Switch Backend", false);
                } else if (i == profileActivity.r3) {
                    b3cVar.o(R.drawable.msg2_devices, on6.L0(2131751414), true);
                } else if (i == profileActivity.S2) {
                    profileActivity.Z.L(86);
                    profileActivity.Z.H();
                    b3cVar.p(on6.L0(2131745114), profileActivity.Z, false);
                    b3cVar.g(j6c.p6, j6c.o6);
                    b3cVar.getImageView().setPadding(0, 0, 0, cm.M(8.0f));
                    b3cVar.setImageLeft(12);
                    profileActivity.Q2 = b3cVar;
                } else if (i == profileActivity.e4) {
                    b3cVar.o(R.drawable.msg_contact_add, on6.L0(2131753038), false);
                    b3cVar.g(j6c.p6, j6c.o6);
                } else if (i == profileActivity.g4) {
                    b3cVar.o(R.drawable.msg_groups_create, on6.L0(2131754365), false);
                } else if (i == profileActivity.i4) {
                    b3cVar.p(on6.L0(2131743751), new qm(cm.M(24.0f), cm.M(24.0f), q09.d().f), true);
                    b3cVar.setImageLeft(23);
                } else if (i == profileActivity.j4) {
                    i12 = ((e) profileActivity).currentAccount;
                    afb t = afb.t(i12);
                    long j = t.m().amount;
                    String L07 = on6.L0(2131748286);
                    CharSequence charSequence3 = str13;
                    if (t.e) {
                        charSequence3 = str13;
                        if (j > 0) {
                            charSequence3 = fhb.P0(t.m(), 0.85f, ' ');
                        }
                    }
                    b3cVar.t(L07, charSequence3, new qm(cm.M(24.0f), cm.M(24.0f), q09.d().h), true);
                    b3cVar.setImageLeft(23);
                } else if (i == profileActivity.k4) {
                    i11 = ((e) profileActivity).currentAccount;
                    afb I = afb.I(i11);
                    long j2 = I.m().amount;
                    String L08 = on6.L0(2131747975);
                    CharSequence charSequence4 = str13;
                    if (I.e) {
                        charSequence4 = str13;
                        if (j2 > 0) {
                            charSequence4 = fhb.P0(I.m(), 0.85f, ' ');
                        }
                    }
                    b3cVar.s(L08, charSequence4, R.drawable.settings_gram_24, true);
                    b3cVar.setImageLeft(23);
                } else if (i == profileActivity.l4) {
                    b3cVar.o(R.drawable.menu_shop, on6.L0(2131743772), true);
                    b3cVar.setImageLeft(23);
                } else if (i == profileActivity.m4) {
                    b3cVar.o(R.drawable.menu_gift, on6.L0(2131745237), false);
                    b3cVar.setImageLeft(23);
                } else {
                    i5 = profileActivity.botPermissionLocation;
                    if (i == i5) {
                        String L09 = on6.L0(2131752984);
                        ss0 ss0Var = profileActivity.w2;
                        if (ss0Var == null || !ss0Var.f()) {
                            str10 = L09;
                            z9 = false;
                        } else {
                            str10 = L09;
                            z9 = true;
                        }
                        int F2 = F(j6c.dk);
                        i10 = profileActivity.botPermissionBiometry;
                        b3cVar.m(str10, z9, R.drawable.filled_access_location, F2, i10 != -1);
                    } else {
                        i6 = profileActivity.botPermissionBiometry;
                        if (i == i6) {
                            String L010 = on6.L0(2131752986);
                            tq0 tq0Var = profileActivity.x2;
                            b3cVar.m(L010, tq0Var != null && tq0Var.e, R.drawable.filled_access_fingerprint, F(j6c.gk), false);
                        } else {
                            i7 = profileActivity.botPermissionEmojiStatus;
                            if (i == i7) {
                                String L011 = on6.L0(2131752985);
                                TLRPC.UserFull userFull4 = profileActivity.z2;
                                if (userFull4 == null || !userFull4.bot_can_manage_emoji_status) {
                                    str9 = L011;
                                    z7 = false;
                                } else {
                                    str9 = L011;
                                    z7 = true;
                                }
                                int F3 = F(j6c.bk);
                                i8 = profileActivity.botPermissionLocation;
                                if (i8 == -1) {
                                    i9 = profileActivity.botPermissionBiometry;
                                    if (i9 == -1) {
                                        z8 = false;
                                        b3cVar.m(str9, z7, R.drawable.filled_access_sleeping, F3, z8);
                                    }
                                }
                                z8 = true;
                                b3cVar.m(str9, z7, R.drawable.filled_access_sleeping, F3, z8);
                            }
                        }
                    }
                }
                m7c.U(b3cVar.c, j6c.C6, e79Var2);
                break;
            case 6:
                g38 g38Var = (g38) view;
                if (i == profileActivity.R3) {
                    i17 = ((e) profileActivity).currentAccount;
                    SharedPreferences w1 = ep7.w1(i17);
                    long j3 = profileActivity.l1;
                    if (j3 == 0) {
                        j3 = profileActivity.h1;
                        if (j3 == 0) {
                            j3 = -profileActivity.i1;
                        }
                    }
                    String p2 = t38.p(j3, profileActivity.j1, false);
                    boolean z23 = w1.getBoolean("custom_" + p2, false);
                    boolean contains = w1.contains("notify2_" + p2);
                    int f3 = ny6.f("notify2_", p2, w1, 0);
                    int f4 = ny6.f("notifyuntil_", p2, w1, 0);
                    if (f3 == 3 && f4 != Integer.MAX_VALUE) {
                        int currentTime = f4 - profileActivity.getConnectionsManager().getCurrentTime();
                        if (currentTime <= 0) {
                            str11 = z23 ? on6.L0(2131747524) : on6.L0(2131747498);
                            z13 = true;
                        } else {
                            if (currentTime < 3600) {
                                str11 = on6.Y(2131742284, "WillUnmuteIn", on6.G(currentTime / 60, "Minutes", new Object[0]));
                            } else if (currentTime < 86400) {
                                str11 = on6.Y(2131742284, "WillUnmuteIn", on6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                            } else if (currentTime < 31536000) {
                                str11 = on6.Y(2131742284, "WillUnmuteIn", on6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                            } else {
                                z13 = false;
                                str11 = null;
                            }
                            z13 = false;
                        }
                    } else if (f3 == 0) {
                        if (!contains) {
                            z12 = profileActivity.getNotificationsController().w(j3);
                            if (z12) {
                                L03 = on6.L0(2131747500);
                            } else if (z23) {
                                str11 = on6.L0(2131747524);
                                z13 = z12;
                            } else {
                                L03 = on6.L0(2131747498);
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
                        if (f3 != 1) {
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
                        str11 = on6.L0(2131747500);
                    }
                    if (hashSet != null && !hashSet.isEmpty()) {
                        str11 = String.format(Locale.US, on6.J0(hashSet.size(), "NotificationTopicExceptionsDesctription"), str11, Integer.valueOf(hashSet.size()));
                    }
                    g38Var.setAnimationsEnabled(profileActivity.u5);
                    g38Var.b(on6.L0(2131747530), str11, 0, z13, 0, false, profileActivity.o4 >= 0, false);
                    break;
                }
                break;
            case 7:
                view.setTag(Integer.valueOf(i));
                break;
            case 8:
                wtc wtcVar = (wtc) view;
                try {
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = profileActivity.X4;
                    chatParticipant = !isEmpty ? (TLRPC.ChatParticipant) arrayList5.get(((Integer) arrayList.get(i - profileActivity.A4)).intValue()) : (TLRPC.ChatParticipant) arrayList5.get(i - profileActivity.A4);
                } catch (Exception e) {
                    pj4.f(e);
                    chatParticipant = null;
                }
                if (chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str17 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = on6.L0(2131752391);
                            }
                            z17 = true;
                            z18 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = on6.L0(2131752489);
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
                                str18 = on6.L0(2131752391);
                            }
                            str12 = str18;
                            z14 = true;
                            z15 = false;
                            z16 = true;
                        } else {
                            if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                                if (TextUtils.isEmpty(str18)) {
                                    str18 = on6.L0(2131752489);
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
                    wtcVar.a(str12, z14, z16, muc.D(X15) && dg2.h(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.i1))), new h46(this, X15, str12, z14, z16, z15, (byte) 1));
                    wtcVar.e(X15, i != profileActivity.B4 + (-1));
                    break;
                }
                break;
            case 12:
                view.requestLayout();
                break;
            case 15:
                nta ntaVar = (nta) view;
                if (i == profileActivity.g3) {
                    ntaVar.setType(1);
                    break;
                } else if (i == profileActivity.e3) {
                    ntaVar.setType(0);
                    break;
                } else if (i == profileActivity.c3) {
                    ntaVar.setType(2);
                    break;
                }
                break;
            case 17:
                ((r3c) view).setText(on6.L0(2131753141));
                break;
            case 20:
                ((f3c) view).f(on6.L0(2131747530), !profileActivity.getMessagesController().o2(profileActivity.a(), profileActivity.j1), false);
                break;
            case 21:
                qa9 qa9Var = (qa9) view;
                TLRPC.UserFull userFull5 = profileActivity.z2;
                qa9Var.a(userFull5 != null ? userFull5.business_location : null, profileActivity.Q3 < 0 && !profileActivity.v1);
                break;
            case 22:
                la9 la9Var = (la9) view;
                la9Var.setOnTimezoneSwitchClick(new g79(this, (byte) 1));
                TLRPC.UserFull userFull6 = profileActivity.z2;
                la9Var.a(userFull6 != null ? userFull6.business_work_hours : null, profileActivity.U4, profileActivity.V4, (profileActivity.Q3 < 0 && !profileActivity.v1) || profileActivity.T3 >= 0);
                break;
            case 23:
                u89 u89Var = (u89) view;
                TLRPC.Chat M03 = profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.z2.personal_channel_id));
                t89 t89Var = profileActivity.A2;
                u89Var.a(t89Var != null ? t89Var.d : null, M03);
                break;
            case 26:
                r3c r3cVar = (r3c) view;
                r3cVar.setLinkTextRippleColor(null);
                if (i == profileActivity.V3) {
                    profileActivity.getMessagesController().b2(profileActivity.a());
                    TLRPC.UserFull userFull7 = profileActivity.z2;
                    if (userFull7 != null) {
                        botVerification = userFull7.bot_verification;
                    } else {
                        TLRPC.ChatFull chatFull4 = profileActivity.y2;
                        botVerification = chatFull4 != null ? chatFull4.bot_verification : null;
                    }
                    if (userFull7 == null || !TLObject.hasFlag(userFull7.flags2, 33554432)) {
                        z20 = true;
                        charSequence2 = "\n\n";
                        l = null;
                    } else {
                        z20 = true;
                        charSequence2 = "\n\n";
                        l = Long.valueOf(profileActivity.z2.bot_manager_id);
                    }
                    TLRPC.UserFull userFull8 = profileActivity.z2;
                    TLRPC.PeerSettings peerSettings = userFull8 != null ? userFull8.settings : null;
                    TLRPC.User X16 = (peerSettings == null || peerSettings.bot_inviter_id == 0) ? null : profileActivity.getMessagesController().X1(Long.valueOf(peerSettings.bot_inviter_id));
                    TLRPC.User X17 = (peerSettings == null || peerSettings.bot_owner_id == 0) ? null : profileActivity.getMessagesController().X1(Long.valueOf(peerSettings.bot_owner_id));
                    if (profileActivity.o4 >= 0 || botVerification != null || l != null || X16 != null || X17 != null) {
                        r3cVar.setFixedSize(0);
                        TLRPC.User X18 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1));
                        boolean z24 = (X18 != null && X18.bot && X18.bot_can_edit) ? z20 : false;
                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                        if (profileActivity.o4 >= 0) {
                            spannableStringBuilder4.append(cm.S2(on6.L0(z24 ? 2131746311 : 2131746313), new lb8((byte) 5, (Object) this, z24)));
                            if (botVerification != null || l != null) {
                                spannableStringBuilder4.append("\n\n\n");
                            }
                        }
                        if (botVerification != null) {
                            spannableStringBuilder4.append("x");
                            spannableStringBuilder4.setSpan(new cn(botVerification.icon, r3cVar.getTextView().getPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                            spannableStringBuilder4.append(" ");
                            SpannableString spannableString2 = new SpannableString(ug7.h0(botVerification.description, false));
                            try {
                                cm.c(spannableString2, z20 ? 1 : 0, false, false);
                                for (URLSpan uRLSpan : (URLSpan[]) spannableString2.getSpans(0, spannableString2.length(), URLSpan.class)) {
                                    int spanStart = spannableString2.getSpanStart(uRLSpan);
                                    int spanEnd = spannableString2.getSpanEnd(uRLSpan);
                                    String url = uRLSpan.getURL();
                                    spannableString2.removeSpan(uRLSpan);
                                    spannableString2.setSpan(new j79(this, url, url), spanStart, spanEnd, 33);
                                }
                            } catch (Exception e2) {
                                pj4.f(e2);
                            }
                            spannableStringBuilder4.append((CharSequence) spannableString2);
                        } else if (l != null && (X1 = profileActivity.getMessagesController().X1(l)) != null) {
                            int length = spannableStringBuilder4.length();
                            spannableStringBuilder4.append("</>");
                            spannableStringBuilder4.setSpan(new mq2(R.drawable.managed_bot), length, spannableStringBuilder4.length(), 33);
                            spannableStringBuilder4.append(" ");
                            spannableStringBuilder4.append(cm.P2(on6.Z(2131746315, muc.p(X1)), j6c.Rc, e79Var, new k39(this, l, (byte) 14), false));
                        }
                        if (X16 != null || X17 != null) {
                            if (spannableStringBuilder4.length() > 0) {
                                spannableStringBuilder4.append(charSequence2);
                            }
                            if (X16 != null) {
                                final long j4 = X16.id;
                                final byte b2 = 0;
                                spannableStringBuilder4.append(cm.P2(on6.Z(2131746318, muc.r(X16)), j6c.Rc, e79Var, new Runnable(this) { // from class: h79
                                    public final /* synthetic */ s79 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        long j5 = j4;
                                        s79 s79Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                s79Var.f.presentFragment(ProfileActivity.i3(j5));
                                                break;
                                            default:
                                                s79Var.f.presentFragment(ProfileActivity.i3(j5));
                                                break;
                                        }
                                    }
                                }, false));
                            }
                            if (X17 != null) {
                                if (X16 != null) {
                                    spannableStringBuilder4.append("\n");
                                }
                                final long j5 = X17.id;
                                final byte b3 = 1;
                                spannableStringBuilder4.append(cm.P2(on6.Z(2131746319, muc.r(X17)), j6c.Rc, e79Var, new Runnable(this) { // from class: h79
                                    public final /* synthetic */ s79 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        long j52 = j5;
                                        s79 s79Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                s79Var.f.presentFragment(ProfileActivity.i3(j52));
                                                break;
                                            default:
                                                s79Var.f.presentFragment(ProfileActivity.i3(j52));
                                                break;
                                        }
                                    }
                                }, false));
                            }
                        }
                        r3cVar.setLinkTextRippleColor(Integer.valueOf(j6c.p1(0.2f, F(j6c.v6))));
                        r3cVar.setText(spannableStringBuilder4);
                        break;
                    } else {
                        r3cVar.setFixedSize(14);
                        r3cVar.setText(null);
                        break;
                    }
                } else if (i == profileActivity.X3) {
                    TLRPC.User X19 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1));
                    if (X19 == null || !X19.bot || !X19.bot_can_edit) {
                        r3cVar.setFixedSize(0);
                        String r = muc.r(X19);
                        TLRPC.UserFull userFull9 = profileActivity.z2;
                        r3cVar.setText(on6.Z(2131746321, r, fc.R0((userFull9 == null || (starrefprogram = userFull9.starref_program) == null) ? 0 : starrefprogram.commission_permille)));
                        break;
                    } else {
                        r3cVar.setFixedSize(0);
                        String r2 = muc.r(X19);
                        TLRPC.UserFull userFull10 = profileActivity.z2;
                        r3cVar.setText(on6.Z(2131746320, r2, fc.R0((userFull10 == null || (starrefprogram2 = userFull10.starref_program) == null) ? 0 : starrefprogram2.commission_permille)));
                        break;
                    }
                }
                break;
            case 27:
                cc ccVar = (cc) view;
                ccVar.a(F(j6c.dk), R.drawable.filled_affiliate, on6.L0(2131746322), null);
                TLRPC.UserFull userFull11 = profileActivity.z2;
                ccVar.setPercent((userFull11 == null || (starrefprogram3 = userFull11.starref_program) == null) ? null : fc.R0(starrefprogram3.commission_permille));
                break;
            case 32:
                TextView textView = (TextView) view;
                textView.setPadding(cm.M(16.0f), cm.M(10.0f), cm.M(16.0f), cm.M(10.0f));
                if (i == profileActivity.p4) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("⚠️");
                    mq2 mq2Var = new mq2(R.drawable.round_warn);
                    mq2Var.d(cm.M(1.0f));
                    mq2Var.y = j6c.u0(j6c.fk, e79Var2);
                    profileActivity.t7 = mq2Var;
                    spannableStringBuilder5.setSpan(mq2Var, 0, spannableStringBuilder5.length(), 33);
                    spannableStringBuilder5.append((CharSequence) " ");
                    spannableStringBuilder5.append((CharSequence) on6.Z(2131746227, muc.l(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1)))));
                    textView.setText(spannableStringBuilder5);
                    break;
                }
                break;
            case 33:
                qr2 qr2Var = (qr2) view;
                if (profileActivity.I2 != null) {
                    i19 = ((e) profileActivity).currentAccount;
                    qr2Var.a(i19, profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.I2.linked_community_id)));
                    break;
                } else if (profileActivity.h1 != 0 && (X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1))) != null) {
                    i18 = ((e) profileActivity).currentAccount;
                    qr2Var.a(i18, profileActivity.getMessagesController().M0(Long.valueOf(X12.linked_community_id)));
                    break;
                }
                break;
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View n79Var;
        View view;
        View o79Var;
        View view2;
        ProfileActivity profileActivity = this.f;
        byte b = 0;
        Context context = this.d;
        e79 e79Var = this.c;
        switch (i) {
            case 1:
                view = new qq5(this.d, j6c.F6, 18, 7, false, e79Var);
                n79Var = view;
                break;
            case 2:
            case 19:
            case v18.S /* 30 */:
                l79 l79Var = new l79(18, e79Var, this.d, i == 30, i == 19);
                l79Var.setContentDescriptionValueFirst(true);
                view = l79Var;
                n79Var = view;
                break;
            case 3:
                m79 m79Var = new m79(this, context, profileActivity, e79Var);
                profileActivity.E6 = m79Var;
                view2 = m79Var;
                n79Var = view2;
                break;
            case 4:
                view2 = new fc2(this, context, e79Var);
                n79Var = view2;
                break;
            case 5:
                View wu3Var = new wu3(context, e79Var);
                wu3Var.setPadding(cm.M(20.0f), cm.M(4.0f), 0, 0);
                n79Var = wu3Var;
                break;
            case 6:
                n79Var = new n79(context, 18, 70, false, e79Var);
                break;
            case 7:
                n79Var = new aua(context, (le9) null);
                break;
            case 8:
                view = new wtc(profileActivity.C4 == -1 ? 9 : 6, 0, e79Var, this.d, true, false);
                n79Var = view;
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                r3c r3cVar = new r3c(10, e79Var, context);
                r3cVar.getTextView().setGravity(1);
                m7c.X(r3cVar.getTextView(), j6c.u6, e79Var);
                r3cVar.getTextView().setMovementMethod(null);
                r3cVar.setText(cm.D0());
                r3cVar.getTextView().setPadding(0, cm.M(14.0f), 0, cm.M(14.0f));
                n79Var = r3cVar;
                break;
            case 11:
            case 31:
                o79Var = new o79(context, cm.M(i == 31 ? 12.0f : 6.0f));
                o79Var.setTag(-33024);
                n79Var = o79Var;
                break;
            case 12:
                o79Var = new p79(this, context);
                o79Var.setBackground(new ColorDrawable(0));
                o79Var.setTag(-33024);
                n79Var = o79Var;
                break;
            case 13:
                if (profileActivity.R.getParent() != null) {
                    ((ViewGroup) profileActivity.R.getParent()).removeView(profileActivity.R);
                }
                View view3 = profileActivity.R;
                view3.setTag(-33024);
                n79Var = view3;
                break;
            case 15:
                view2 = new r79(this, context, e79Var);
                n79Var = view2;
                break;
            case 17:
                n79Var = new r3c(context, e79Var);
                break;
            case 18:
            case 24:
                n79Var = new ab9(context, i == 18 ? 0 : 1, e79Var);
                break;
            case 20:
                n79Var = new f3c(18, e79Var, context, false);
                break;
            case 21:
                n79Var = new qa9(context, e79Var);
                break;
            case 22:
                n79Var = new q79(context, e79Var);
                break;
            case 23:
                n79Var = new i79(profileActivity, e79Var);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                f71 f71Var = new f71(e79Var, context, true);
                f71Var.f();
                f71Var.i(on6.M0(2131746314, null), false, true);
                f71Var.setOnClickListener(new g79(this, b));
                frameLayout.addView(f71Var, zdf.d(-1, 48.0f, v18.D1, 18.0f, 14.0f, 18.0f, 14.0f));
                view2 = frameLayout;
                n79Var = view2;
                break;
            case 26:
                n79Var = new r3c(context, e79Var);
                break;
            case 27:
                n79Var = new cc(context, e79Var);
                break;
            case 28:
                View q92Var = new q92(context, (byte) 21);
                q92Var.setTag(-33024);
                n79Var = q92Var;
                break;
            case 32:
                n79Var = new g89(profileActivity, context);
                break;
            case 33:
                n79Var = new qr2(context, e79Var);
                break;
        }
        if (i != 13) {
            n79Var.setLayoutParams(new on9(-1, -2));
        }
        return new lm9(n79Var);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        View view = co9Var.a;
        ProfileActivity profileActivity = this.f;
        if (view == profileActivity.R) {
            profileActivity.T = true;
        }
        if (view instanceof l3c) {
            ((l3c) view).a.setLoading(profileActivity.r5);
            ((l3c) view).b.setLoading(profileActivity.r5);
        }
    }

    @Override // gn9
    public final void z(co9 co9Var) {
        View view = co9Var.a;
        ProfileActivity profileActivity = this.f;
        if (view == profileActivity.R) {
            profileActivity.T = false;
        }
    }
}

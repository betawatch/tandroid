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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class n29 extends ai9 {
    public final Context c;
    public final HashMap d = new HashMap();
    public final /* synthetic */ ProfileActivity e;

    public n29(ProfileActivity profileActivity, Context context) {
        this.e = profileActivity;
        this.c = context;
    }

    @Override // gi9
    public final void A(cj9 cj9Var) {
        int b = cj9Var.b();
        ProfileActivity profileActivity = this.e;
        if (b == profileActivity.P2) {
            profileActivity.N2 = null;
        }
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        ProfileActivity profileActivity = this.e;
        if (profileActivity.g3 != -1) {
            int b = cj9Var.b();
            if (b != profileActivity.g3 && b != profileActivity.U2 && b != profileActivity.i3 && b != profileActivity.h3 && b != profileActivity.W2 && b != profileActivity.X2 && b != profileActivity.A3 && b != profileActivity.j3 && b != profileActivity.k3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.l3 && b != profileActivity.n3 && b != profileActivity.s3 && b != profileActivity.t3 && b != profileActivity.w3 && b != profileActivity.x3 && b != profileActivity.y3 && b != profileActivity.z3 && b != profileActivity.P2 && b != profileActivity.d4 && b != profileActivity.f4 && b != profileActivity.j4 && b != profileActivity.i4 && b != profileActivity.m3 && b != profileActivity.V2 && b != profileActivity.R2 && b != profileActivity.g4 && b != profileActivity.h4 && b != profileActivity.o4) {
                return false;
            }
        } else {
            View view = cj9Var.a;
            if (view instanceof wnc) {
                Object currentObject = ((wnc) view).getCurrentObject();
                if ((currentObject instanceof TLRPC.User) && moc.D((TLRPC.User) currentObject)) {
                    return false;
                }
            }
            int i = cj9Var.f;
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
                    SpannableString spannableString = new SpannableString(o40.j("@", tL_username.username));
                    HashMap hashMap = this.d;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                    if (clickableSpan == null) {
                        f29 f29Var = new f29(this, tL_username, tL_username.username);
                        hashMap.put(tL_username, f29Var);
                        clickableSpan = f29Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new fs4(p0c.Rc, this.e.A0), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = wi6.M0(2131743145, null);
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

    @Override // gi9
    public final int b() {
        return this.e.O2;
    }

    @Override // gi9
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
    /* JADX WARN: Removed duplicated region for block: B:291:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x0fe3  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x0fe7  */
    /* JADX WARN: Removed duplicated region for block: B:741:0x1083  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x1097  */
    /* JADX WARN: Removed duplicated region for block: B:762:0x10c0  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x10f1  */
    /* JADX WARN: Removed duplicated region for block: B:786:0x1089  */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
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
        TLRPC.User Z1;
        TL_payments.starRefProgram starrefprogram3;
        TLRPC.User Z12;
        int i18;
        int i19;
        ProfileActivity profileActivity = this.e;
        ArrayList arrayList = profileActivity.V4;
        HashSet hashSet = profileActivity.o5;
        int i20 = cj9Var.f;
        View view = cj9Var.a;
        String str10 = "";
        String str11 = null;
        r11 = null;
        String str12 = null;
        TLRPC.ChatParticipant chatParticipant = null;
        final byte b2 = 0;
        switch (i20) {
            case 1:
                jm5 jm5Var = (jm5) view;
                if (i == profileActivity.E3) {
                    if (!bf2.T(profileActivity.F2) || profileActivity.F2.megagroup || profileActivity.L3 == -1) {
                        jm5Var.setText(wi6.L0(2131748869));
                    } else {
                        jm5Var.setText(wi6.L0(2131745818));
                    }
                } else if (i == profileActivity.w4) {
                    jm5Var.setText(wi6.L0(2131752340));
                } else if (i == profileActivity.f3) {
                    jm5Var.setText(wi6.L0(2131745573));
                } else if (i == profileActivity.T2) {
                    jm5Var.setText(wi6.L0(2131754705));
                } else if (i == profileActivity.q3) {
                    jm5Var.setText(wi6.L0(2131745063));
                } else if (i == profileActivity.v3) {
                    jm5Var.setText(wi6.L0(2131745070));
                } else if (i == profileActivity.q4) {
                    jm5Var.setText(wi6.L0(2131752983));
                }
                int themedColor = profileActivity.getThemedColor(p0c.F6);
                RectF rectF = ProfileActivity.g7;
                jm5Var.setTextColor(themedColor);
                break;
            case 2:
            case 19:
            case xw7.S /* 30 */:
                qxb qxbVar = (qxb) view;
                if (i == profileActivity.V2) {
                    TLRPC.UserFull a2 = profileActivity.getMessagesController().a2(profileActivity.e1);
                    if (a2 != null && a2.birthday != null) {
                        boolean d = yk0.d(a2);
                        TL_account.TL_birthday tL_birthday = a2.birthday;
                        boolean z12 = (tL_birthday.flags & 1) != 0;
                        int years = z12 ? Period.between(LocalDate.of(tL_birthday.year, tL_birthday.month, tL_birthday.day), LocalDate.now()).getYears() : -1;
                        String d0 = UserInfoActivity.d0(a2.birthday);
                        qxbVar.c(sy3.q(z12 ? wi6.G(years, d ? "ProfileBirthdayTodayValueYear" : "ProfileBirthdayValueYear", d0) : wi6.Z(d ? 2131746315 : 2131746312, d0), qxbVar.a, new b29(this, cj9Var, i, b2)), wi6.L0(d ? 2131746316 : 2131746318), (!profileActivity.q1 && profileActivity.P3 == -1 && profileActivity.Q3 == -1) ? false : true);
                        if (!profileActivity.s1 && d && !profileActivity.getMessagesController().Q3()) {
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
                        TLRPC.User Z13 = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1));
                        if (Z13 != null) {
                            if (!TextUtils.isEmpty(profileActivity.j5)) {
                                L02 = m0c.k(new StringBuilder("+"), profileActivity.j5, mh8.g());
                                str8 = profileActivity.j5;
                            } else if (!TextUtils.isEmpty(Z13.phone)) {
                                String k = m0c.k(new StringBuilder("+"), Z13.phone, mh8.g());
                                str8 = Z13.phone;
                                L02 = k;
                            }
                            boolean z13 = str8 == null && str8.matches("888\\d{8}");
                            profileActivity.h5 = z13;
                            qxbVar.c(L02, wi6.L0(!z13 ? 2131754236 : 2131746884), false);
                        }
                        L02 = wi6.L0(2131746887);
                        str8 = null;
                        if (str8 == null) {
                        }
                        profileActivity.h5 = z13;
                        qxbVar.c(L02, wi6.L0(!z13 ? 2131754236 : 2131746884), false);
                    } else if (i == profileActivity.I3) {
                        TLRPC.UserFull a22 = profileActivity.getMessagesController().a2(profileActivity.e1);
                        if (a22 != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = a22.note;
                            i4 = ((e) profileActivity).currentAccount;
                            if (znc.h(i4).p()) {
                                i0 = fc7.i0(tL_textWithEntities, false);
                                if (!(i0 instanceof SpannableStringBuilder)) {
                                    i0 = new SpannableStringBuilder(i0);
                                }
                                bm.c((SpannableStringBuilder) i0, 1, false, false);
                            } else {
                                i0 = fc7.i0(fc7.J5(tL_textWithEntities), false);
                            }
                            qxbVar.d(i0, wi6.L0(2131746242), wi6.L0(2131746241));
                        }
                    } else if (i == profileActivity.M3) {
                        ArrayList arrayList2 = new ArrayList();
                        if (profileActivity.e1 != 0) {
                            TLRPC.User Z14 = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1));
                            if (Z14 != null) {
                                arrayList2.addAll(Z14.usernames);
                                if (!TextUtils.isEmpty(Z14.username)) {
                                    tL_username = qi3.b(Z14.username, arrayList2);
                                    str5 = Z14.username;
                                    ArrayList arrayList3 = Z14 != null ? new ArrayList() : new ArrayList(Z14.usernames);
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
                                    String L04 = wi6.L0(2131743151);
                                    if (str5 == null) {
                                        String concat = "@".concat(str5);
                                        if (tL_username == null || tL_username.editable) {
                                            str7 = concat;
                                        } else {
                                            SpannableString spannableString = new SpannableString(concat);
                                            HashMap hashMap = this.d;
                                            ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                                            if (clickableSpan == null) {
                                                f29 f29Var = new f29(this, tL_username, tL_username.username);
                                                hashMap.put(tL_username, f29Var);
                                                clickableSpan = f29Var;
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
                            if (Z14 != null) {
                            }
                            if (TextUtils.isEmpty(str5)) {
                            }
                            String L042 = wi6.L0(2131743151);
                            if (str5 == null) {
                            }
                            z = !profileActivity.s1;
                            ArrayList arrayList42 = arrayList3;
                            str3 = str7;
                            arrayList2 = arrayList42;
                            str4 = L042;
                        } else if (profileActivity.F2 != null) {
                            TLRPC.Chat M0 = profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1));
                            String K = bf2.K(M0, false);
                            if (M0 != null) {
                                arrayList2.addAll(M0.usernames);
                            }
                            if (bf2.t0(M0)) {
                                z2 = !profileActivity.s1;
                                StringBuilder sb = new StringBuilder();
                                vu8.A(profileActivity.getMessagesController().P2, "/", K, sb);
                                String str13 = str10;
                                if (profileActivity.g1 != 0) {
                                    str13 = "/" + profileActivity.g1;
                                }
                                sb.append(str13);
                                str6 = sb.toString();
                                str4 = wi6.L0(2131748821);
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(profileActivity.getMessagesController().P2);
                                sb2.append("/c/");
                                sb2.append(profileActivity.f1);
                                String str14 = str10;
                                if (profileActivity.g1 != 0) {
                                    str14 = "/" + profileActivity.g1;
                                }
                                sb2.append(str14);
                                String sb3 = sb2.toString();
                                str4 = wi6.L0(2131748817);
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
                        qxbVar.c(str3, E(str5, arrayList2, str4), profileActivity.G3 == -1 && !(!profileActivity.q1 && profileActivity.P3 == -1 && profileActivity.Q3 == -1) && profileActivity.V2 < 0);
                    } else if (i == profileActivity.J3) {
                        TLRPC.ChatFull chatFull = profileActivity.v2;
                        if (chatFull != null) {
                            TLRPC.ChannelLocation channelLocation = chatFull.location;
                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                qxbVar.c(((TLRPC.TL_channelLocation) channelLocation).address, wi6.L0(2131753946), false);
                            }
                        }
                    } else if (i == profileActivity.U2) {
                        i3 = ((e) profileActivity).currentAccount;
                        TLRPC.User f = znc.h(i3).f();
                        qxbVar.c((f == null || (str2 = f.phone) == null || str2.length() == 0) ? wi6.L0(2131747425) : m0c.k(new StringBuilder("+"), f.phone, mh8.g()), wi6.L0(2131743737), true);
                        qxbVar.setContentDescriptionValueFirst(false);
                    } else if (i == profileActivity.W2) {
                        i2 = ((e) profileActivity).currentAccount;
                        TLRPC.User f2 = znc.h(i2).f();
                        String L05 = wi6.L0(2131743151);
                        if (f2 == null || f2.usernames.size() <= 0) {
                            String p = moc.p(f2);
                            if (f2 == null || TextUtils.isEmpty(p)) {
                                L0 = wi6.L0(2131743138);
                                charSequence = L05;
                            } else {
                                L0 = o40.j("@", p);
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
                            L0 = (str == null || TextUtils.isEmpty(str)) ? wi6.L0(2131743138) : "@".concat(str);
                            charSequence = E(str, f2.usernames, L05);
                        }
                        qxbVar.c(L0, charSequence, true);
                        qxbVar.setContentDescriptionValueFirst(true);
                    }
                    z = false;
                }
                if (b2 != 0) {
                    Drawable drawable = qxbVar.getContext().getDrawable(R.drawable.msg_input_gift);
                    int themedColor2 = profileActivity.getThemedColor(p0c.P6);
                    RectF rectF2 = ProfileActivity.g7;
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    profileActivity.b7 = drawable;
                    if (moc.c(profileActivity.w2)) {
                        qxbVar.setImage(null);
                        qxbVar.setImageClickListener(null);
                    } else {
                        qxbVar.b(drawable, wi6.L0(2131749399));
                        qxbVar.setImageClickListener(new rz8(profileActivity, (byte) 12));
                    }
                } else if (z) {
                    Drawable drawable2 = qxbVar.getContext().getDrawable(R.drawable.header_qr_24);
                    int themedColor3 = profileActivity.getThemedColor(p0c.p8);
                    RectF rectF3 = ProfileActivity.g7;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
                    profileActivity.c7 = drawable2;
                    qxbVar.b(drawable2, wi6.L0(2131750386));
                    qxbVar.setImageClickListener(new rz8(profileActivity, (byte) 12));
                } else {
                    qxbVar.setImage(null);
                    qxbVar.setImageClickListener(null);
                }
                qxbVar.setTag(Integer.valueOf(i));
                qxbVar.a.setLoading(profileActivity.p5);
                qxbVar.b.setLoading(profileActivity.p5);
                break;
            case 3:
                t1 t1Var = (t1) view;
                if (i == profileActivity.K3) {
                    TLRPC.User user = profileActivity.w2.user;
                    if (user == null) {
                        user = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.w2.id));
                    }
                    t1Var.f(profileActivity.w2.about, wi6.L0(2131743242), profileActivity.s2 || !(user == null || !user.premium || profileActivity.w2.about == null));
                    break;
                } else if (i == profileActivity.L3) {
                    String str15 = profileActivity.v2.about;
                    while (str15.contains("\n\n\n")) {
                        str15 = str15.replace("\n\n\n", "\n\n");
                    }
                    t1Var.f(str15, wi6.L0(2131751415), bf2.T(profileActivity.F2) && !profileActivity.F2.megagroup);
                    break;
                } else if (i == profileActivity.X2) {
                    TLRPC.UserFull userFull = profileActivity.w2;
                    if (userFull == null || !TextUtils.isEmpty(userFull.about)) {
                        TLRPC.UserFull userFull2 = profileActivity.w2;
                        t1Var.f(userFull2 == null ? wi6.L0(2131748448) : userFull2.about, wi6.L0(2131743242), profileActivity.getUserConfig().p());
                        TLRPC.UserFull userFull3 = profileActivity.w2;
                        profileActivity.A2 = userFull3 != null ? userFull3.about : null;
                    } else {
                        t1Var.f(wi6.L0(2131743242), wi6.L0(2131743241), false);
                        profileActivity.A2 = null;
                    }
                    t1Var.setMoreButtonDisabled(true);
                    break;
                }
                break;
            case 4:
            case 18:
            case 24:
                gxb gxbVar = (gxb) view;
                int i23 = p0c.g6;
                int i24 = p0c.A6;
                gxbVar.g(i23, i24);
                gxbVar.setTag(Integer.valueOf(i24));
                if (i == profileActivity.t4) {
                    int i25 = profileActivity.getMessagesController().a1(Integer.valueOf(qi3.h(profileActivity.i1))).ttl;
                    gxbVar.q(wi6.L0(2131748256), i25 == 0 ? wi6.L0(2131744945) : wi6.c0(i25), false, false);
                } else if (i == profileActivity.O4) {
                    gxbVar.k(wi6.L0(2131743388), false);
                    gxbVar.g(-1, p0c.j7);
                } else if (i == profileActivity.u4) {
                    ys5 ys5Var = new ys5();
                    TLRPC.EncryptedChat a1 = profileActivity.getMessagesController().a1(Integer.valueOf(qi3.h(profileActivity.i1)));
                    byte[] bArr = a1.key_hash;
                    ys5Var.a = bArr;
                    if (bArr == null) {
                        byte[] bArr2 = a1.auth_key;
                        Typeface typeface = bm.a;
                        byte[] bArr3 = new byte[16];
                        System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                        ys5Var.a = bArr3;
                        a1.key_hash = bArr3;
                    }
                    ys5Var.invalidateSelf();
                    gxbVar.v(wi6.L0(2131751088), ys5Var, false);
                    gxbVar.setValueImageAlignedToValue(true);
                } else if (i == profileActivity.P4) {
                    gxbVar.g(-1, p0c.i6);
                    if (profileActivity.F2.megagroup) {
                        gxbVar.k(wi6.L0(2131746253), false);
                    } else {
                        gxbVar.k(wi6.L0(2131746254), false);
                    }
                } else if (i == profileActivity.A4) {
                    TLRPC.ChatFull chatFull2 = profileActivity.v2;
                    TLRPC.Chat chat = profileActivity.F2;
                    if (chatFull2 != null) {
                        if (!bf2.T(chat) || profileActivity.F2.megagroup) {
                            gxbVar.s(wi6.L0(2131752340), wi6.E(profileActivity.v2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.K4 + (-1));
                        } else {
                            gxbVar.s(wi6.L0(2131752246), wi6.E(profileActivity.v2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.K4 + (-1));
                        }
                    } else if (!bf2.T(chat) || profileActivity.F2.megagroup) {
                        gxbVar.o(R.drawable.msg_groups, wi6.L0(2131752340), i != profileActivity.K4 + (-1));
                    } else {
                        gxbVar.o(R.drawable.msg_groups, wi6.L0(2131752246), i != profileActivity.K4 + (-1));
                    }
                } else if (i == profileActivity.B4) {
                    if (profileActivity.v2 != null) {
                        gxbVar.s(wi6.L0(2131743913), String.format("%d", Integer.valueOf(profileActivity.v2.requests_pending)), R.drawable.msg_requests, i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.C4) {
                    if (profileActivity.v2 != null) {
                        gxbVar.s(wi6.L0(2131752486), String.format("%d", Integer.valueOf(profileActivity.v2.admins_count)), R.drawable.msg_admins, i != profileActivity.K4 - 1);
                    } else {
                        gxbVar.o(R.drawable.msg_admins, wi6.L0(2131752486), i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.D4) {
                    gxbVar.o(R.drawable.msg_customize, wi6.L0(2131752488), i != profileActivity.K4 - 1);
                } else if (i == profileActivity.G4) {
                    i15 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c = pu0.g(i15).c(-profileActivity.f1);
                    i16 = ((e) profileActivity).currentAccount;
                    long i26 = pu0.g(i16).i(-profileActivity.f1);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i26 > 0) {
                        double d2 = i26 / 1.0E9d;
                        if (d2 > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) bm.p0((int) d2, 0));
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
                        spannableStringBuilder.append((CharSequence) "XTR ").append((CharSequence) fbb.J0(c, 0.777f, ' '));
                    }
                    gxbVar.s(wi6.L0(2131752247), sk1.L(fbb.c1(false, spannableStringBuilder, 0.7f, null), gxbVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_feature_paid, true);
                } else if (i == profileActivity.E4) {
                    i14 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c2 = pu0.g(i14).c(profileActivity.e1);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (c2.amount > 0) {
                        spannableStringBuilder2.append((CharSequence) "XTR ").append((CharSequence) fbb.J0(c2, 0.777f, ' '));
                    }
                    gxbVar.s(wi6.L0(2131753098), sk1.L(fbb.c1(false, spannableStringBuilder2, 0.7f, null), gxbVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_premium_main, true);
                } else if (i == profileActivity.F4) {
                    i13 = ((e) profileActivity).currentAccount;
                    long i27 = pu0.g(i13).i(profileActivity.e1);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    if (i27 > 0) {
                        double d3 = i27 / 1.0E9d;
                        if (d3 > 1000.0d) {
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) bm.p0((int) d3, 0));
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
                    gxbVar.s(wi6.L0(2131753097), sk1.L(fbb.c1(false, spannableStringBuilder3, 0.7f, null), gxbVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.outline_gram_24, true);
                } else if (i == profileActivity.J4) {
                    if (profileActivity.v2 != null) {
                        String L06 = wi6.L0(2131752421);
                        TLRPC.ChatFull chatFull3 = profileActivity.v2;
                        gxbVar.s(L06, String.format("%d", Integer.valueOf(Math.max(chatFull3.banned_count, chatFull3.kicked_count))), R.drawable.msg_user_remove, i != profileActivity.K4 - 1);
                    } else {
                        gxbVar.o(R.drawable.msg_user_remove, wi6.L0(2131752421), i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.z4) {
                    gxbVar.g(i23, i24);
                    int i28 = i + 1;
                    gxbVar.o(R.drawable.msg_contact_add, wi6.L0(2131754394), profileActivity.K4 == -1 || (i28 >= profileActivity.x4 && i28 < profileActivity.y4));
                } else if (i == profileActivity.V3) {
                    gxbVar.k(wi6.L0(2131745183), true);
                } else if (i == profileActivity.a4) {
                    gxbVar.o(R.drawable.msg_contact_add, wi6.L0(2131754370), false);
                    gxbVar.g(i23, i24);
                } else if (i == profileActivity.X3) {
                    gxbVar.o(R.drawable.menu_reaction_delete_24, wi6.L0(2131751463), false);
                    gxbVar.g(p0c.k7, p0c.j7);
                } else if (i == profileActivity.Y3) {
                    TLRPC.Chat M02 = profileActivity.getMessagesController().M0(Long.valueOf(-profileActivity.g5));
                    if (M02 == null || !bf2.w(2, M02)) {
                        gxbVar.o(R.drawable.msg_report, wi6.L0(2131745801), false);
                    } else {
                        gxbVar.o(R.drawable.msg_block2, wi6.L0(2131745800), false);
                    }
                    gxbVar.g(p0c.k7, p0c.j7);
                } else if (i == profileActivity.W3) {
                    gxbVar.k(wi6.L0(2131745776), false);
                    int i29 = p0c.j7;
                    gxbVar.g(-1, i29);
                    gxbVar.g(-1, i29);
                } else if (i == profileActivity.h3) {
                    gxbVar.u(wi6.L0(2131748726), wi6.j0(), false, R.drawable.msg2_language, false);
                    gxbVar.setImageLeft(23);
                } else if (i == profileActivity.g3) {
                    gxbVar.o(R.drawable.msg2_notifications, wi6.L0(2131747515), true);
                } else if (i == profileActivity.i3) {
                    gxbVar.o(R.drawable.msg2_secret, wi6.L0(2131746365), true);
                } else if (i == profileActivity.j3) {
                    gxbVar.o(R.drawable.msg2_data, wi6.L0(2131751633), true);
                } else if (i == profileActivity.k3) {
                    gxbVar.o(R.drawable.msg2_discussion, wi6.L0(2131752166), true);
                } else if (i == profileActivity.l3) {
                    gxbVar.o(R.drawable.msg2_folder, wi6.L0(2131750647), true);
                } else if (i == profileActivity.n3) {
                    gxbVar.o(R.drawable.msg2_sticker, wi6.L0(2131744338), true);
                } else if (i == profileActivity.m3) {
                    gxbVar.o(R.drawable.msg2_battery, wi6.L0(2131746660), true);
                } else if (i == profileActivity.r3) {
                    gxbVar.o(R.drawable.msg2_ask_question, wi6.L0(2131753971), true);
                } else if (i == profileActivity.s3) {
                    gxbVar.o(R.drawable.msg2_help, wi6.L0(2131743719), true);
                } else if (i == profileActivity.t3) {
                    gxbVar.o(R.drawable.msg2_policy, wi6.L0(2131746377), false);
                } else if (i == profileActivity.w3) {
                    gxbVar.k(wi6.L0(2131751569), true);
                } else if (i == profileActivity.x3) {
                    gxbVar.k(wi6.L0(2131751570), true);
                } else if (i == profileActivity.y3) {
                    gxbVar.k(wi6.L0(2131751606), profileActivity.z3 != -1);
                } else if (i == profileActivity.z3) {
                    gxbVar.k("Switch Backend", false);
                } else if (i == profileActivity.o3) {
                    gxbVar.o(R.drawable.msg2_devices, wi6.L0(2131751411), true);
                } else if (i == profileActivity.P2) {
                    profileActivity.W.L(86);
                    profileActivity.W.H();
                    gxbVar.p(wi6.L0(2131745100), profileActivity.W, false);
                    gxbVar.g(p0c.p6, p0c.o6);
                    gxbVar.getImageView().setPadding(0, 0, 0, bm.M(8.0f));
                    gxbVar.setImageLeft(12);
                    profileActivity.N2 = gxbVar;
                } else if (i == profileActivity.b4) {
                    gxbVar.o(R.drawable.msg_contact_add, wi6.L0(2131753038), false);
                    gxbVar.g(p0c.p6, p0c.o6);
                } else if (i == profileActivity.d4) {
                    gxbVar.o(R.drawable.msg_groups_create, wi6.L0(2131754365), false);
                } else if (i == profileActivity.f4) {
                    gxbVar.p(wi6.L0(2131743708), new pm(bm.M(24.0f), bm.M(24.0f), pv8.d().f), true);
                    gxbVar.setImageLeft(23);
                } else if (i == profileActivity.g4) {
                    i12 = ((e) profileActivity).currentAccount;
                    a9b t = a9b.t(i12);
                    long j = t.m().amount;
                    String L07 = wi6.L0(2131748273);
                    CharSequence charSequence2 = str10;
                    if (t.e) {
                        charSequence2 = str10;
                        if (j > 0) {
                            charSequence2 = fbb.I0(t.m(), 0.85f, ' ');
                        }
                    }
                    gxbVar.t(L07, charSequence2, new pm(bm.M(24.0f), bm.M(24.0f), pv8.d().h), true);
                    gxbVar.setImageLeft(23);
                } else if (i == profileActivity.h4) {
                    i11 = ((e) profileActivity).currentAccount;
                    a9b I = a9b.I(i11);
                    long j2 = I.m().amount;
                    String L08 = wi6.L0(2131747962);
                    CharSequence charSequence3 = str10;
                    if (I.e) {
                        charSequence3 = str10;
                        if (j2 > 0) {
                            charSequence3 = fbb.I0(I.m(), 0.85f, ' ');
                        }
                    }
                    gxbVar.s(L08, charSequence3, R.drawable.settings_gram_24, true);
                    gxbVar.setImageLeft(23);
                } else if (i == profileActivity.i4) {
                    gxbVar.o(R.drawable.menu_shop, wi6.L0(2131743729), true);
                    gxbVar.setImageLeft(23);
                } else if (i == profileActivity.j4) {
                    gxbVar.o(R.drawable.menu_gift, wi6.L0(2131745223), false);
                    gxbVar.setImageLeft(23);
                } else {
                    i5 = profileActivity.botPermissionLocation;
                    if (i == i5) {
                        String L09 = wi6.L0(2131752984);
                        as0 as0Var = profileActivity.t2;
                        boolean z14 = as0Var != null && as0Var.f();
                        int themedColor4 = profileActivity.getThemedColor(p0c.dk);
                        i10 = profileActivity.botPermissionBiometry;
                        gxbVar.m(L09, z14, R.drawable.filled_access_location, themedColor4, i10 != -1);
                    } else {
                        i6 = profileActivity.botPermissionBiometry;
                        if (i == i6) {
                            String L010 = wi6.L0(2131752986);
                            bq0 bq0Var = profileActivity.u2;
                            gxbVar.m(L010, bq0Var != null && bq0Var.e, R.drawable.filled_access_fingerprint, profileActivity.getThemedColor(p0c.gk), false);
                        } else {
                            i7 = profileActivity.botPermissionEmojiStatus;
                            if (i == i7) {
                                String L011 = wi6.L0(2131752985);
                                TLRPC.UserFull userFull4 = profileActivity.w2;
                                boolean z15 = userFull4 != null && userFull4.bot_can_manage_emoji_status;
                                int themedColor5 = profileActivity.getThemedColor(p0c.bk);
                                i8 = profileActivity.botPermissionLocation;
                                if (i8 == -1) {
                                    i9 = profileActivity.botPermissionBiometry;
                                    if (i9 == -1) {
                                        z3 = false;
                                        gxbVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                                    }
                                }
                                z3 = true;
                                gxbVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                            }
                        }
                    }
                }
                r1c.U(gxbVar.c, p0c.C6, profileActivity.A0);
                break;
            case 6:
                iy7 iy7Var = (iy7) view;
                if (i == profileActivity.O3) {
                    i17 = ((e) profileActivity).currentAccount;
                    SharedPreferences y1 = pk7.y1(i17);
                    long j3 = profileActivity.i1;
                    if (j3 == 0) {
                        j3 = profileActivity.e1;
                        if (j3 == 0) {
                            j3 = -profileActivity.f1;
                        }
                    }
                    String p2 = vy7.p(j3, profileActivity.g1, false);
                    boolean z16 = y1.getBoolean("custom_" + p2, false);
                    boolean contains = y1.contains("notify2_" + p2);
                    int g = j47.g("notify2_", p2, y1, 0);
                    int g2 = j47.g("notifyuntil_", p2, y1, 0);
                    if (g == 3 && g2 != Integer.MAX_VALUE) {
                        int currentTime = g2 - profileActivity.getConnectionsManager().getCurrentTime();
                        if (currentTime <= 0) {
                            str11 = z16 ? wi6.L0(2131747511) : wi6.L0(2131747485);
                            z5 = true;
                        } else {
                            if (currentTime < 3600) {
                                str11 = wi6.Y(2131742239, "WillUnmuteIn", wi6.G(currentTime / 60, "Minutes", new Object[0]));
                            } else if (currentTime < 86400) {
                                str11 = wi6.Y(2131742239, "WillUnmuteIn", wi6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                            } else if (currentTime < 31536000) {
                                str11 = wi6.Y(2131742239, "WillUnmuteIn", wi6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                            }
                            z5 = false;
                        }
                    } else if (g == 0) {
                        if (!contains) {
                            z4 = profileActivity.getNotificationsController().w(j3);
                            if (z4) {
                                L03 = wi6.L0(2131747487);
                            } else if (z16) {
                                str11 = wi6.L0(2131747511);
                                z5 = z4;
                            } else {
                                L03 = wi6.L0(2131747485);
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
                        str11 = wi6.L0(2131747487);
                    }
                    if (hashSet != null && !hashSet.isEmpty()) {
                        str11 = String.format(Locale.US, wi6.J0(hashSet.size(), "NotificationTopicExceptionsDesctription"), str11, Integer.valueOf(hashSet.size()));
                    }
                    String str16 = str11;
                    iy7Var.setAnimationsEnabled(profileActivity.s5);
                    iy7Var.b(wi6.L0(2131747517), str16, 0, z5, 0, false, profileActivity.l4 >= 0, false);
                    break;
                }
                break;
            case 7:
                view.setTag(Integer.valueOf(i));
                break;
            case 8:
                wnc wncVar = (wnc) view;
                try {
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = profileActivity.U4;
                    chatParticipant = !isEmpty ? (TLRPC.ChatParticipant) arrayList5.get(((Integer) arrayList.get(i - profileActivity.x4)).intValue()) : (TLRPC.ChatParticipant) arrayList5.get(i - profileActivity.x4);
                } catch (Exception e) {
                    zf4.f(e);
                }
                if (chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str17 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = wi6.L0(2131752388);
                            }
                            z9 = false;
                            z10 = true;
                            z11 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = wi6.L0(2131752489);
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
                                str18 = wi6.L0(2131752388);
                            }
                            str9 = str18;
                            z6 = false;
                            z7 = true;
                            z8 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = wi6.L0(2131752489);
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
                    TLRPC.User Z15 = profileActivity.getMessagesController().Z1(Long.valueOf(chatParticipant.user_id));
                    wncVar.a(str9, z7, z8, moc.D(Z15) && bf2.h(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1))), new pz5(this, Z15, str9, z7, z8, z6, (byte) 1));
                    wncVar.e(Z15, i != profileActivity.y4 + (-1));
                    break;
                }
                break;
            case 12:
                view.requestLayout();
                break;
            case 15:
                ona onaVar = (ona) view;
                if (i == profileActivity.d3) {
                    onaVar.setType(1);
                    break;
                } else if (i == profileActivity.b3) {
                    onaVar.setType(0);
                    break;
                } else if (i == profileActivity.Z2) {
                    onaVar.setType(2);
                    break;
                }
                break;
            case 17:
                ((wxb) view).setText(wi6.L0(2131753141));
                break;
            case 20:
                ((kxb) view).f(wi6.L0(2131747517), !profileActivity.getMessagesController().q2(profileActivity.a(), profileActivity.g1), false);
                break;
            case 21:
                p59 p59Var = (p59) view;
                TLRPC.UserFull userFull5 = profileActivity.w2;
                p59Var.a(userFull5 != null ? userFull5.business_location : null, profileActivity.N3 < 0 && !profileActivity.s1);
                break;
            case 22:
                j59 j59Var = (j59) view;
                j59Var.setOnTimezoneSwitchClick(new a29(this, (byte) 1));
                TLRPC.UserFull userFull6 = profileActivity.w2;
                j59Var.a(userFull6 != null ? userFull6.business_work_hours : null, profileActivity.R4, profileActivity.S4, (profileActivity.N3 < 0 && !profileActivity.s1) || profileActivity.Q3 >= 0);
                break;
            case 23:
                n39 n39Var = (n39) view;
                TLRPC.Chat M03 = profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.w2.personal_channel_id));
                m39 m39Var = profileActivity.x2;
                n39Var.a(m39Var != null ? m39Var.d : null, M03);
                break;
            case 26:
                wxb wxbVar = (wxb) view;
                wxbVar.setLinkTextRippleColor(null);
                if (i == profileActivity.S3) {
                    profileActivity.getMessagesController().d2(profileActivity.a());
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
                    TLRPC.User Z16 = (peerSettings == null || peerSettings.bot_inviter_id == 0) ? null : profileActivity.getMessagesController().Z1(Long.valueOf(peerSettings.bot_inviter_id));
                    TLRPC.User Z17 = (peerSettings == null || peerSettings.bot_owner_id == 0) ? null : profileActivity.getMessagesController().Z1(Long.valueOf(peerSettings.bot_owner_id));
                    if (profileActivity.l4 >= 0 || botVerification != null || valueOf != null || Z16 != null || Z17 != null) {
                        wxbVar.setFixedSize(0);
                        TLRPC.User Z18 = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1));
                        boolean z17 = Z18 != null && Z18.bot && Z18.bot_can_edit;
                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                        if (profileActivity.l4 >= 0) {
                            spannableStringBuilder4.append(bm.T2(wi6.L0(z17 ? 2131746297 : 2131746299), new n68((byte) 5, (Object) this, z17)));
                            if (botVerification != null || valueOf != null) {
                                spannableStringBuilder4.append("\n\n\n");
                            }
                        }
                        if (botVerification != null) {
                            spannableStringBuilder4.append("x");
                            spannableStringBuilder4.setSpan(new bn(botVerification.icon, wxbVar.getTextView().getPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                            spannableStringBuilder4.append(" ");
                            SpannableString spannableString2 = new SpannableString(fc7.i0(botVerification.description, false));
                            try {
                                bm.c(spannableString2, 1, false, false);
                                for (URLSpan uRLSpan : (URLSpan[]) spannableString2.getSpans(0, spannableString2.length(), URLSpan.class)) {
                                    int spanStart = spannableString2.getSpanStart(uRLSpan);
                                    int spanEnd = spannableString2.getSpanEnd(uRLSpan);
                                    String url = uRLSpan.getURL();
                                    spannableString2.removeSpan(uRLSpan);
                                    spannableString2.setSpan(new e29(this, url, url), spanStart, spanEnd, 33);
                                }
                            } catch (Exception e2) {
                                zf4.f(e2);
                            }
                            spannableStringBuilder4.append((CharSequence) spannableString2);
                        } else if (valueOf != null && (Z1 = profileActivity.getMessagesController().Z1(valueOf)) != null) {
                            int length = spannableStringBuilder4.length();
                            spannableStringBuilder4.append("</>");
                            spannableStringBuilder4.setSpan(new gp2(R.drawable.managed_bot), length, spannableStringBuilder4.length(), 33);
                            spannableStringBuilder4.append(" ");
                            spannableStringBuilder4.append(bm.Q2(wi6.Z(2131746301, moc.p(Z1)), p0c.Rc, profileActivity.A0, new d09(this, valueOf, (byte) 6), false));
                        }
                        if (Z16 != null || Z17 != null) {
                            if (spannableStringBuilder4.length() > 0) {
                                spannableStringBuilder4.append("\n\n");
                            }
                            if (Z16 != null) {
                                final long j4 = Z16.id;
                                spannableStringBuilder4.append(bm.Q2(wi6.Z(2131746304, moc.r(Z16)), p0c.Rc, profileActivity.A0, new Runnable(this) { // from class: c29
                                    public final /* synthetic */ n29 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        long j5 = j4;
                                        n29 n29Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                n29Var.e.presentFragment(ProfileActivity.d3(j5));
                                                break;
                                            default:
                                                n29Var.e.presentFragment(ProfileActivity.d3(j5));
                                                break;
                                        }
                                    }
                                }, false));
                            }
                            if (Z17 != null) {
                                if (Z16 != null) {
                                    spannableStringBuilder4.append("\n");
                                }
                                final long j5 = Z17.id;
                                final byte b3 = 1;
                                spannableStringBuilder4.append(bm.Q2(wi6.Z(2131746305, moc.r(Z17)), p0c.Rc, profileActivity.A0, new Runnable(this) { // from class: c29
                                    public final /* synthetic */ n29 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        long j52 = j5;
                                        n29 n29Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                n29Var.e.presentFragment(ProfileActivity.d3(j52));
                                                break;
                                            default:
                                                n29Var.e.presentFragment(ProfileActivity.d3(j52));
                                                break;
                                        }
                                    }
                                }, false));
                            }
                        }
                        wxbVar.setLinkTextRippleColor(Integer.valueOf(p0c.p1(0.2f, profileActivity.getThemedColor(p0c.v6))));
                        wxbVar.setText(spannableStringBuilder4);
                        break;
                    } else {
                        wxbVar.setFixedSize(14);
                        wxbVar.setText(null);
                        break;
                    }
                } else if (i == profileActivity.U3) {
                    TLRPC.User Z19 = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1));
                    if (Z19 == null || !Z19.bot || !Z19.bot_can_edit) {
                        wxbVar.setFixedSize(0);
                        String r = moc.r(Z19);
                        TLRPC.UserFull userFull9 = profileActivity.w2;
                        wxbVar.setText(wi6.Z(2131746307, r, fc.K0((userFull9 == null || (starrefprogram = userFull9.starref_program) == null) ? 0 : starrefprogram.commission_permille)));
                        break;
                    } else {
                        wxbVar.setFixedSize(0);
                        String r2 = moc.r(Z19);
                        TLRPC.UserFull userFull10 = profileActivity.w2;
                        wxbVar.setText(wi6.Z(2131746306, r2, fc.K0((userFull10 == null || (starrefprogram2 = userFull10.starref_program) == null) ? 0 : starrefprogram2.commission_permille)));
                        break;
                    }
                }
                break;
            case 27:
                cc ccVar = (cc) view;
                ccVar.a(profileActivity.getThemedColor(p0c.dk), R.drawable.filled_affiliate, wi6.L0(2131746308), null);
                TLRPC.UserFull userFull11 = profileActivity.w2;
                if (userFull11 != null && (starrefprogram3 = userFull11.starref_program) != null) {
                    str12 = fc.K0(starrefprogram3.commission_permille);
                }
                ccVar.setPercent(str12);
                break;
            case 32:
                TextView textView = (TextView) view;
                textView.setPadding(bm.M(16.0f), bm.M(10.0f), bm.M(16.0f), bm.M(10.0f));
                if (i == profileActivity.m4) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("⚠️");
                    gp2 gp2Var = new gp2(R.drawable.round_warn);
                    gp2Var.d(bm.M(1.0f));
                    gp2Var.y = p0c.u0(p0c.fk, profileActivity.A0);
                    profileActivity.e7 = gp2Var;
                    spannableStringBuilder5.setSpan(gp2Var, 0, spannableStringBuilder5.length(), 33);
                    spannableStringBuilder5.append((CharSequence) " ");
                    spannableStringBuilder5.append((CharSequence) wi6.Z(2131746213, moc.l(profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1)))));
                    textView.setText(spannableStringBuilder5);
                    break;
                }
                break;
            case 33:
                jq2 jq2Var = (jq2) view;
                if (profileActivity.F2 != null) {
                    i19 = ((e) profileActivity).currentAccount;
                    jq2Var.a(i19, profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.F2.linked_community_id)));
                    break;
                } else if (profileActivity.e1 != 0 && (Z12 = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1))) != null) {
                    i18 = ((e) profileActivity).currentAccount;
                    jq2Var.a(i18, profileActivity.getMessagesController().M0(Long.valueOf(Z12.linked_community_id)));
                    break;
                }
                break;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View jm5Var;
        View j29Var;
        View view;
        byte b = 0;
        Context context = this.c;
        ProfileActivity profileActivity = this.e;
        switch (i) {
            case 1:
                jm5Var = new jm5(this.c, p0c.F6, 18, 7, false, profileActivity.A0);
                break;
            case 2:
            case 19:
            case xw7.S /* 30 */:
                g29 g29Var = new g29(18, profileActivity.A0, this.c, i == 30, i == 19);
                g29Var.setContentDescriptionValueFirst(true);
                jm5Var = g29Var;
                break;
            case 3:
                h29 h29Var = new h29(this, context, profileActivity, profileActivity.A0);
                profileActivity.p6 = h29Var;
                view = h29Var;
                jm5Var = view;
                break;
            case 4:
                view = new bb2(this, context, profileActivity.A0);
                jm5Var = view;
                break;
            case 5:
                View ks3Var = new ks3(context, profileActivity.A0);
                ks3Var.setPadding(bm.M(20.0f), bm.M(4.0f), 0, 0);
                jm5Var = ks3Var;
                break;
            case 6:
                jm5Var = new i29(18, 70, profileActivity.A0, context, false);
                break;
            case 7:
                jm5Var = new aoa(context, (nu9) null);
                break;
            case 8:
                jm5Var = new wnc(profileActivity.z4 == -1 ? 9 : 6, 0, profileActivity.A0, this.c, true, false);
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                wxb wxbVar = new wxb(10, profileActivity.A0, context);
                wxbVar.getTextView().setGravity(1);
                r1c.X(wxbVar.getTextView(), p0c.u6, profileActivity.A0);
                wxbVar.getTextView().setMovementMethod(null);
                wxbVar.setText(bm.E0());
                wxbVar.getTextView().setPadding(0, bm.M(14.0f), 0, bm.M(14.0f));
                jm5Var = wxbVar;
                break;
            case 11:
            case 31:
                j29Var = new j29(context, bm.M(i == 31 ? 12.0f : 6.0f));
                j29Var.setTag(-33024);
                jm5Var = j29Var;
                break;
            case 12:
                j29Var = new k29(this, context);
                j29Var.setBackground(new ColorDrawable(0));
                j29Var.setTag(-33024);
                jm5Var = j29Var;
                break;
            case 13:
                if (profileActivity.O.getParent() != null) {
                    ((ViewGroup) profileActivity.O.getParent()).removeView(profileActivity.O);
                }
                View view2 = profileActivity.O;
                view2.setTag(-33024);
                jm5Var = view2;
                break;
            case 15:
                view = new m29(this, context, profileActivity.A0);
                jm5Var = view;
                break;
            case 17:
                jm5Var = new wxb(context, profileActivity.A0);
                break;
            case 18:
            case 24:
                jm5Var = new c69(i == 18 ? 0 : 1, profileActivity.A0, context);
                break;
            case 20:
                jm5Var = new kxb(18, profileActivity.A0, context, false);
                break;
            case 21:
                jm5Var = new p59(context, profileActivity.A0);
                break;
            case 22:
                jm5Var = new l29(context, profileActivity.A0);
                break;
            case 23:
                jm5Var = new d29(profileActivity);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                l61 l61Var = new l61(profileActivity.A0, context, true);
                l61Var.f();
                l61Var.i(wi6.M0(2131746300, null), false, true);
                l61Var.setOnClickListener(new a29(this, b));
                frameLayout.addView(l61Var, n6f.d(-1, 48.0f, xw7.D1, 18.0f, 14.0f, 18.0f, 14.0f));
                view = frameLayout;
                jm5Var = view;
                break;
            case 26:
                jm5Var = new wxb(context, profileActivity.A0);
                break;
            case 27:
                jm5Var = new cc(context, profileActivity.A0);
                break;
            case 28:
                View i82Var = new i82(context, (byte) 21);
                i82Var.setTag(-33024);
                jm5Var = i82Var;
                break;
            case 32:
                jm5Var = new a39(profileActivity, context);
                break;
            case 33:
                jm5Var = new jq2(context, profileActivity.A0);
                break;
        }
        if (i != 13) {
            jm5Var.setLayoutParams(new oi9(-1, -2));
        }
        return new lh9(jm5Var);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        View view = cj9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.O) {
            profileActivity.Q = true;
        }
        if (view instanceof qxb) {
            ((qxb) view).a.setLoading(profileActivity.p5);
            ((qxb) view).b.setLoading(profileActivity.p5);
        }
    }

    @Override // gi9
    public final void z(cj9 cj9Var) {
        View view = cj9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.O) {
            profileActivity.Q = false;
        }
    }
}

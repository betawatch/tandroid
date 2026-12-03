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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gx8 extends lc9 {
    public final Context c;
    public final HashMap d = new HashMap();
    public final /* synthetic */ ProfileActivity e;

    public gx8(ProfileActivity profileActivity, Context context) {
        this.e = profileActivity;
        this.c = context;
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        int b = pd9Var.b();
        ProfileActivity profileActivity = this.e;
        if (b == profileActivity.P2) {
            profileActivity.N2 = null;
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        ProfileActivity profileActivity = this.e;
        if (profileActivity.g3 != -1) {
            int b = pd9Var.b();
            if (b != profileActivity.g3 && b != profileActivity.U2 && b != profileActivity.i3 && b != profileActivity.h3 && b != profileActivity.W2 && b != profileActivity.X2 && b != profileActivity.A3 && b != profileActivity.j3 && b != profileActivity.k3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.l3 && b != profileActivity.n3 && b != profileActivity.s3 && b != profileActivity.t3 && b != profileActivity.w3 && b != profileActivity.x3 && b != profileActivity.y3 && b != profileActivity.z3 && b != profileActivity.P2 && b != profileActivity.d4 && b != profileActivity.f4 && b != profileActivity.j4 && b != profileActivity.i4 && b != profileActivity.m3 && b != profileActivity.V2 && b != profileActivity.R2 && b != profileActivity.g4 && b != profileActivity.h4 && b != profileActivity.o4) {
                return false;
            }
        } else {
            View view = pd9Var.a;
            if (view instanceof vgc) {
                Object currentObject = ((vgc) view).getCurrentObject();
                if ((currentObject instanceof TLRPC.User) && mhc.D((TLRPC.User) currentObject)) {
                    return false;
                }
            }
            int i = pd9Var.f;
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
                    SpannableString spannableString = new SpannableString(a10.i("@", tL_username.username));
                    HashMap hashMap = this.d;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                    if (clickableSpan == null) {
                        yw8 yw8Var = new yw8(this, tL_username, tL_username.username);
                        hashMap.put(tL_username, yw8Var);
                        clickableSpan = yw8Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new br4(wtb.Xc, this.e.A0), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = qf6.M0(2131743306, null);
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

    @Override // sc9
    public final int b() {
        return this.e.O2;
    }

    @Override // sc9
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
    /* JADX WARN: Removed duplicated region for block: B:291:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x0fe2  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x0fe6  */
    /* JADX WARN: Removed duplicated region for block: B:741:0x1082  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x1096  */
    /* JADX WARN: Removed duplicated region for block: B:762:0x10bf  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x10f0  */
    /* JADX WARN: Removed duplicated region for block: B:786:0x1088  */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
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
        TLRPC.User X1;
        TL_payments.starRefProgram starrefprogram3;
        TLRPC.User X12;
        int i18;
        int i19;
        ProfileActivity profileActivity = this.e;
        ArrayList arrayList = profileActivity.V4;
        HashSet hashSet = profileActivity.n5;
        int i20 = pd9Var.f;
        View view = pd9Var.a;
        String str10 = "";
        String str11 = null;
        r11 = null;
        String str12 = null;
        TLRPC.ChatParticipant chatParticipant = null;
        final byte b2 = 0;
        switch (i20) {
            case 1:
                hj5 hj5Var = (hj5) view;
                if (i == profileActivity.E3) {
                    if (!oe2.T(profileActivity.F2) || profileActivity.F2.megagroup || profileActivity.L3 == -1) {
                        hj5Var.setText(qf6.L0(2131748943));
                    } else {
                        hj5Var.setText(qf6.L0(2131745940));
                    }
                } else if (i == profileActivity.w4) {
                    hj5Var.setText(qf6.L0(2131752341));
                } else if (i == profileActivity.f3) {
                    hj5Var.setText(qf6.L0(2131745695));
                } else if (i == profileActivity.T2) {
                    hj5Var.setText(qf6.L0(2131754705));
                } else if (i == profileActivity.q3) {
                    hj5Var.setText(qf6.L0(2131745191));
                } else if (i == profileActivity.v3) {
                    hj5Var.setText(qf6.L0(2131745198));
                } else if (i == profileActivity.q4) {
                    hj5Var.setText(qf6.L0(2131752981));
                }
                int themedColor = profileActivity.getThemedColor(wtb.L6);
                RectF rectF = ProfileActivity.a7;
                hj5Var.setTextColor(themedColor);
                break;
            case 2:
            case 19:
            case es7.S /* 30 */:
                arb arbVar = (arb) view;
                if (i == profileActivity.V2) {
                    TLRPC.UserFull Y1 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                    if (Y1 != null && Y1.birthday != null) {
                        boolean d = ok0.d(Y1);
                        TL_account.TL_birthday tL_birthday = Y1.birthday;
                        boolean z12 = (tL_birthday.flags & 1) != 0;
                        int years = z12 ? Period.between(LocalDate.of(tL_birthday.year, tL_birthday.month, tL_birthday.day), LocalDate.now()).getYears() : -1;
                        String d0 = UserInfoActivity.d0(Y1.birthday);
                        arbVar.c(tx3.p(z12 ? qf6.G(years, d ? "ProfileBirthdayTodayValueYear" : "ProfileBirthdayValueYear", d0) : qf6.Z(d ? 2131746437 : 2131746434, d0), arbVar.a, new fa5((Object) this, (Object) pd9Var, i, (byte) 28)), qf6.L0(d ? 2131746438 : 2131746440), (!profileActivity.q1 && profileActivity.P3 == -1 && profileActivity.Q3 == -1) ? false : true);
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
                        TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                        if (X13 != null) {
                            if (!TextUtils.isEmpty(profileActivity.i5)) {
                                L02 = zzb.k(new StringBuilder("+"), profileActivity.i5, fc8.g());
                                str8 = profileActivity.i5;
                            } else if (!TextUtils.isEmpty(X13.phone)) {
                                String k = zzb.k(new StringBuilder("+"), X13.phone, fc8.g());
                                str8 = X13.phone;
                                L02 = k;
                            }
                            boolean z13 = str8 == null && str8.matches("888\\d{8}");
                            profileActivity.g5 = z13;
                            arbVar.c(L02, qf6.L0(!z13 ? 2131754236 : 2131747005), false);
                        }
                        L02 = qf6.L0(2131747008);
                        str8 = null;
                        if (str8 == null) {
                        }
                        profileActivity.g5 = z13;
                        arbVar.c(L02, qf6.L0(!z13 ? 2131754236 : 2131747005), false);
                    } else if (i == profileActivity.I3) {
                        TLRPC.UserFull Y12 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                        if (Y12 != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = Y12.note;
                            i4 = ((e) profileActivity).currentAccount;
                            if (ygc.h(i4).p()) {
                                h0 = u87.h0(tL_textWithEntities, false);
                                if (!(h0 instanceof SpannableStringBuilder)) {
                                    h0 = new SpannableStringBuilder(h0);
                                }
                                pl.c((SpannableStringBuilder) h0, 1, false, false);
                            } else {
                                h0 = u87.h0(u87.y5(tL_textWithEntities), false);
                            }
                            arbVar.d(h0, qf6.L0(2131746364), qf6.L0(2131746363));
                        }
                    } else if (i == profileActivity.M3) {
                        ArrayList arrayList2 = new ArrayList();
                        if (profileActivity.e1 != 0) {
                            TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                            if (X14 != null) {
                                arrayList2.addAll(X14.usernames);
                                if (!TextUtils.isEmpty(X14.username)) {
                                    tL_username = vh3.b(X14.username, arrayList2);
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
                                    String L04 = qf6.L0(2131743312);
                                    if (str5 == null) {
                                        String concat = "@".concat(str5);
                                        if (tL_username == null || tL_username.editable) {
                                            str7 = concat;
                                        } else {
                                            SpannableString spannableString = new SpannableString(concat);
                                            HashMap hashMap = this.d;
                                            ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                                            if (clickableSpan == null) {
                                                yw8 yw8Var = new yw8(this, tL_username, tL_username.username);
                                                hashMap.put(tL_username, yw8Var);
                                                clickableSpan = yw8Var;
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
                            if (X14 != null) {
                            }
                            if (TextUtils.isEmpty(str5)) {
                            }
                            String L042 = qf6.L0(2131743312);
                            if (str5 == null) {
                            }
                            z = !profileActivity.s1;
                            ArrayList arrayList42 = arrayList3;
                            str3 = str7;
                            arrayList2 = arrayList42;
                            str4 = L042;
                        } else if (profileActivity.F2 != null) {
                            TLRPC.Chat M0 = profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1));
                            String K = oe2.K(M0, false);
                            if (M0 != null) {
                                arrayList2.addAll(M0.usernames);
                            }
                            if (oe2.t0(M0)) {
                                z2 = !profileActivity.s1;
                                StringBuilder sb = new StringBuilder();
                                op8.z(profileActivity.getMessagesController().P2, "/", K, sb);
                                String str13 = str10;
                                if (profileActivity.g1 != 0) {
                                    str13 = "/" + profileActivity.g1;
                                }
                                sb.append(str13);
                                str6 = sb.toString();
                                str4 = qf6.L0(2131748895);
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
                                str4 = qf6.L0(2131748891);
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
                        arbVar.c(str3, E(str5, arrayList2, str4), profileActivity.G3 == -1 && !(!profileActivity.q1 && profileActivity.P3 == -1 && profileActivity.Q3 == -1) && profileActivity.V2 < 0);
                    } else if (i == profileActivity.J3) {
                        TLRPC.ChatFull chatFull = profileActivity.v2;
                        if (chatFull != null) {
                            TLRPC.ChannelLocation channelLocation = chatFull.location;
                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                arbVar.c(((TLRPC.TL_channelLocation) channelLocation).address, qf6.L0(2131753946), false);
                            }
                        }
                    } else if (i == profileActivity.U2) {
                        i3 = ((e) profileActivity).currentAccount;
                        TLRPC.User f = ygc.h(i3).f();
                        arbVar.c((f == null || (str2 = f.phone) == null || str2.length() == 0) ? qf6.L0(2131747546) : zzb.k(new StringBuilder("+"), f.phone, fc8.g()), qf6.L0(2131743896), true);
                        arbVar.setContentDescriptionValueFirst(false);
                    } else if (i == profileActivity.W2) {
                        i2 = ((e) profileActivity).currentAccount;
                        TLRPC.User f2 = ygc.h(i2).f();
                        String L05 = qf6.L0(2131743312);
                        if (f2 == null || f2.usernames.size() <= 0) {
                            String p = mhc.p(f2);
                            if (f2 == null || TextUtils.isEmpty(p)) {
                                L0 = qf6.L0(2131743299);
                                charSequence = L05;
                            } else {
                                L0 = a10.i("@", p);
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
                            L0 = (str == null || TextUtils.isEmpty(str)) ? qf6.L0(2131743299) : "@".concat(str);
                            charSequence = E(str, f2.usernames, L05);
                        }
                        arbVar.c(L0, charSequence, true);
                        arbVar.setContentDescriptionValueFirst(true);
                    }
                    z = false;
                }
                if (b2 != 0) {
                    Drawable drawable = arbVar.getContext().getDrawable(R.drawable.msg_input_gift);
                    int themedColor2 = profileActivity.getThemedColor(wtb.V6);
                    RectF rectF2 = ProfileActivity.a7;
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    profileActivity.V6 = drawable;
                    if (mhc.c(profileActivity.w2)) {
                        arbVar.setImage(null);
                        arbVar.setImageClickListener(null);
                    } else {
                        arbVar.b(drawable, qf6.L0(2131749461));
                        arbVar.setImageClickListener(new pu8(profileActivity, (byte) 12));
                    }
                } else if (z) {
                    Drawable drawable2 = arbVar.getContext().getDrawable(R.drawable.header_qr_24);
                    int themedColor3 = profileActivity.getThemedColor(wtb.v8);
                    RectF rectF3 = ProfileActivity.a7;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
                    profileActivity.W6 = drawable2;
                    arbVar.b(drawable2, qf6.L0(2131750425));
                    arbVar.setImageClickListener(new pu8(profileActivity, (byte) 12));
                } else {
                    arbVar.setImage(null);
                    arbVar.setImageClickListener(null);
                }
                arbVar.setTag(Integer.valueOf(i));
                arbVar.a.setLoading(profileActivity.o5);
                arbVar.b.setLoading(profileActivity.o5);
                break;
            case 3:
                t1 t1Var = (t1) view;
                if (i == profileActivity.K3) {
                    TLRPC.User user = profileActivity.w2.user;
                    if (user == null) {
                        user = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.w2.id));
                    }
                    t1Var.f(profileActivity.w2.about, qf6.L0(2131743403), profileActivity.s2 || !(user == null || !user.premium || profileActivity.w2.about == null));
                    break;
                } else if (i == profileActivity.L3) {
                    String str15 = profileActivity.v2.about;
                    while (str15.contains("\n\n\n")) {
                        str15 = str15.replace("\n\n\n", "\n\n");
                    }
                    t1Var.f(str15, qf6.L0(2131751416), oe2.T(profileActivity.F2) && !profileActivity.F2.megagroup);
                    break;
                } else if (i == profileActivity.X2) {
                    TLRPC.UserFull userFull = profileActivity.w2;
                    if (userFull == null || !TextUtils.isEmpty(userFull.about)) {
                        TLRPC.UserFull userFull2 = profileActivity.w2;
                        t1Var.f(userFull2 == null ? qf6.L0(2131748522) : userFull2.about, qf6.L0(2131743403), profileActivity.getUserConfig().p());
                        TLRPC.UserFull userFull3 = profileActivity.w2;
                        profileActivity.A2 = userFull3 != null ? userFull3.about : null;
                    } else {
                        t1Var.f(qf6.L0(2131743403), qf6.L0(2131743402), false);
                        profileActivity.A2 = null;
                    }
                    t1Var.setMoreButtonDisabled(true);
                    break;
                }
                break;
            case 4:
            case 18:
            case 24:
                qqb qqbVar = (qqb) view;
                int i23 = wtb.m6;
                int i24 = wtb.G6;
                qqbVar.g(i23, i24);
                qqbVar.setTag(Integer.valueOf(i24));
                if (i == profileActivity.t4) {
                    int i25 = profileActivity.getMessagesController().a1(Integer.valueOf(vh3.h(profileActivity.i1))).ttl;
                    qqbVar.q(qf6.L0(2131748330), i25 == 0 ? qf6.L0(2131745073) : qf6.c0(i25), false, false);
                } else if (i == profileActivity.O4) {
                    qqbVar.k(qf6.L0(2131743549), false);
                    qqbVar.g(-1, wtb.p7);
                } else if (i == profileActivity.u4) {
                    wp5 wp5Var = new wp5();
                    TLRPC.EncryptedChat a1 = profileActivity.getMessagesController().a1(Integer.valueOf(vh3.h(profileActivity.i1)));
                    byte[] bArr = a1.key_hash;
                    wp5Var.a = bArr;
                    if (bArr == null) {
                        byte[] bArr2 = a1.auth_key;
                        Typeface typeface = pl.a;
                        byte[] bArr3 = new byte[16];
                        System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                        wp5Var.a = bArr3;
                        a1.key_hash = bArr3;
                    }
                    wp5Var.invalidateSelf();
                    qqbVar.v(qf6.L0(2131751089), wp5Var, false);
                } else if (i == profileActivity.P4) {
                    qqbVar.g(-1, wtb.o6);
                    if (profileActivity.F2.megagroup) {
                        qqbVar.k(qf6.L0(2131746375), false);
                    } else {
                        qqbVar.k(qf6.L0(2131746376), false);
                    }
                } else if (i == profileActivity.A4) {
                    TLRPC.ChatFull chatFull2 = profileActivity.v2;
                    TLRPC.Chat chat = profileActivity.F2;
                    if (chatFull2 != null) {
                        if (!oe2.T(chat) || profileActivity.F2.megagroup) {
                            qqbVar.s(qf6.L0(2131752341), qf6.E(profileActivity.v2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.K4 + (-1));
                        } else {
                            qqbVar.s(qf6.L0(2131752247), qf6.E(profileActivity.v2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.K4 + (-1));
                        }
                    } else if (!oe2.T(chat) || profileActivity.F2.megagroup) {
                        qqbVar.o(R.drawable.msg_groups, qf6.L0(2131752341), i != profileActivity.K4 + (-1));
                    } else {
                        qqbVar.o(R.drawable.msg_groups, qf6.L0(2131752247), i != profileActivity.K4 + (-1));
                    }
                } else if (i == profileActivity.B4) {
                    if (profileActivity.v2 != null) {
                        qqbVar.s(qf6.L0(2131744072), String.format("%d", Integer.valueOf(profileActivity.v2.requests_pending)), R.drawable.msg_requests, i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.C4) {
                    if (profileActivity.v2 != null) {
                        qqbVar.s(qf6.L0(2131752484), String.format("%d", Integer.valueOf(profileActivity.v2.admins_count)), R.drawable.msg_admins, i != profileActivity.K4 - 1);
                    } else {
                        qqbVar.o(R.drawable.msg_admins, qf6.L0(2131752484), i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.D4) {
                    qqbVar.o(R.drawable.msg_customize, qf6.L0(2131752486), i != profileActivity.K4 - 1);
                } else if (i == profileActivity.G4) {
                    i15 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c = ju0.g(i15).c(-profileActivity.f1);
                    i16 = ((e) profileActivity).currentAccount;
                    long i26 = ju0.g(i16).i(-profileActivity.f1);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i26 > 0) {
                        double d2 = i26 / 1.0E9d;
                        if (d2 > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) pl.p0((int) d2, 0));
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
                        spannableStringBuilder.append((CharSequence) "XTR ").append((CharSequence) f5b.I0(c, 0.777f, ' '));
                    }
                    qqbVar.s(qf6.L0(2131752248), kk1.L(f5b.b1(false, spannableStringBuilder, 0.7f, null), qqbVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_feature_paid, true);
                } else if (i == profileActivity.E4) {
                    i14 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c2 = ju0.g(i14).c(profileActivity.e1);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (c2.amount > 0) {
                        spannableStringBuilder2.append((CharSequence) "XTR ").append((CharSequence) f5b.I0(c2, 0.777f, ' '));
                    }
                    qqbVar.s(qf6.L0(2131753096), kk1.L(f5b.b1(false, spannableStringBuilder2, 0.7f, null), qqbVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_premium_main, true);
                } else if (i == profileActivity.F4) {
                    i13 = ((e) profileActivity).currentAccount;
                    long i27 = ju0.g(i13).i(profileActivity.e1);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    if (i27 > 0) {
                        double d3 = i27 / 1.0E9d;
                        if (d3 > 1000.0d) {
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) pl.p0((int) d3, 0));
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
                    qqbVar.s(qf6.L0(2131753095), kk1.L(f5b.b1(false, spannableStringBuilder3, 0.7f, null), qqbVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.outline_gram_24, true);
                } else if (i == profileActivity.J4) {
                    if (profileActivity.v2 != null) {
                        String L06 = qf6.L0(2131752419);
                        TLRPC.ChatFull chatFull3 = profileActivity.v2;
                        qqbVar.s(L06, String.format("%d", Integer.valueOf(Math.max(chatFull3.banned_count, chatFull3.kicked_count))), R.drawable.msg_user_remove, i != profileActivity.K4 - 1);
                    } else {
                        qqbVar.o(R.drawable.msg_user_remove, qf6.L0(2131752419), i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.z4) {
                    qqbVar.g(i23, i24);
                    int i28 = i + 1;
                    qqbVar.o(R.drawable.msg_contact_add, qf6.L0(2131754394), profileActivity.K4 == -1 || (i28 >= profileActivity.x4 && i28 < profileActivity.y4));
                } else if (i == profileActivity.V3) {
                    qqbVar.k(qf6.L0(2131745311), true);
                } else if (i == profileActivity.a4) {
                    qqbVar.o(R.drawable.msg_contact_add, qf6.L0(2131754370), false);
                    qqbVar.g(i23, i24);
                } else if (i == profileActivity.X3) {
                    qqbVar.o(R.drawable.menu_reaction_delete_24, qf6.L0(2131751464), false);
                    qqbVar.g(wtb.q7, wtb.p7);
                } else if (i == profileActivity.Y3) {
                    TLRPC.Chat M02 = profileActivity.getMessagesController().M0(Long.valueOf(-profileActivity.f5));
                    if (M02 == null || !oe2.w(2, M02)) {
                        qqbVar.o(R.drawable.msg_report, qf6.L0(2131745923), false);
                    } else {
                        qqbVar.o(R.drawable.msg_block2, qf6.L0(2131745922), false);
                    }
                    qqbVar.g(wtb.q7, wtb.p7);
                } else if (i == profileActivity.W3) {
                    qqbVar.k(qf6.L0(2131745898), false);
                    int i29 = wtb.p7;
                    qqbVar.g(-1, i29);
                    qqbVar.g(-1, i29);
                } else if (i == profileActivity.h3) {
                    qqbVar.u(qf6.L0(2131748800), qf6.j0(), false, R.drawable.msg2_language, false);
                    qqbVar.setImageLeft(23);
                } else if (i == profileActivity.g3) {
                    qqbVar.o(R.drawable.msg2_notifications, qf6.L0(2131747636), true);
                } else if (i == profileActivity.i3) {
                    qqbVar.o(R.drawable.msg2_secret, qf6.L0(2131746487), true);
                } else if (i == profileActivity.j3) {
                    qqbVar.o(R.drawable.msg2_data, qf6.L0(2131751634), true);
                } else if (i == profileActivity.k3) {
                    qqbVar.o(R.drawable.msg2_discussion, qf6.L0(2131752167), true);
                } else if (i == profileActivity.l3) {
                    qqbVar.o(R.drawable.msg2_folder, qf6.L0(2131750648), true);
                } else if (i == profileActivity.n3) {
                    qqbVar.o(R.drawable.msg2_sticker, qf6.L0(2131744497), true);
                } else if (i == profileActivity.m3) {
                    qqbVar.o(R.drawable.msg2_battery, qf6.L0(2131746782), true);
                } else if (i == profileActivity.r3) {
                    qqbVar.o(R.drawable.msg2_ask_question, qf6.L0(2131753971), true);
                } else if (i == profileActivity.s3) {
                    qqbVar.o(R.drawable.msg2_help, qf6.L0(2131743878), true);
                } else if (i == profileActivity.t3) {
                    qqbVar.o(R.drawable.msg2_policy, qf6.L0(2131746499), false);
                } else if (i == profileActivity.w3) {
                    qqbVar.k(qf6.L0(2131751570), true);
                } else if (i == profileActivity.x3) {
                    qqbVar.k(qf6.L0(2131751571), true);
                } else if (i == profileActivity.y3) {
                    qqbVar.k(qf6.L0(2131751607), profileActivity.z3 != -1);
                } else if (i == profileActivity.z3) {
                    qqbVar.k("Switch Backend", false);
                } else if (i == profileActivity.o3) {
                    qqbVar.o(R.drawable.msg2_devices, qf6.L0(2131751412), true);
                } else if (i == profileActivity.P2) {
                    profileActivity.W.L(86);
                    profileActivity.W.H();
                    qqbVar.p(qf6.L0(2131745228), profileActivity.W, false);
                    qqbVar.g(wtb.v6, wtb.u6);
                    qqbVar.getImageView().setPadding(0, 0, 0, pl.M(8.0f));
                    qqbVar.setImageLeft(12);
                    profileActivity.N2 = qqbVar;
                } else if (i == profileActivity.b4) {
                    qqbVar.o(R.drawable.msg_contact_add, qf6.L0(2131753036), false);
                    qqbVar.g(wtb.v6, wtb.u6);
                } else if (i == profileActivity.d4) {
                    qqbVar.o(R.drawable.msg_groups_create, qf6.L0(2131754365), false);
                } else if (i == profileActivity.f4) {
                    qqbVar.p(qf6.L0(2131743867), new dm(pl.M(24.0f), pl.M(24.0f), hq8.d().f), true);
                    qqbVar.setImageLeft(23);
                } else if (i == profileActivity.g4) {
                    i12 = ((e) profileActivity).currentAccount;
                    c3b t = c3b.t(i12);
                    long j = t.m().amount;
                    String L07 = qf6.L0(2131748347);
                    CharSequence charSequence2 = str10;
                    if (t.e) {
                        charSequence2 = str10;
                        if (j > 0) {
                            charSequence2 = f5b.H0(t.m(), 0.85f, ' ');
                        }
                    }
                    qqbVar.t(L07, charSequence2, new dm(pl.M(24.0f), pl.M(24.0f), hq8.d().h), true);
                    qqbVar.setImageLeft(23);
                } else if (i == profileActivity.h4) {
                    i11 = ((e) profileActivity).currentAccount;
                    c3b I = c3b.I(i11);
                    long j2 = I.m().amount;
                    String L08 = qf6.L0(2131748043);
                    CharSequence charSequence3 = str10;
                    if (I.e) {
                        charSequence3 = str10;
                        if (j2 > 0) {
                            charSequence3 = f5b.H0(I.m(), 0.85f, ' ');
                        }
                    }
                    qqbVar.s(L08, charSequence3, R.drawable.settings_gram_24, true);
                    qqbVar.setImageLeft(23);
                } else if (i == profileActivity.i4) {
                    qqbVar.o(R.drawable.menu_shop, qf6.L0(2131743888), true);
                    qqbVar.setImageLeft(23);
                } else if (i == profileActivity.j4) {
                    qqbVar.o(R.drawable.menu_gift, qf6.L0(2131745351), false);
                    qqbVar.setImageLeft(23);
                } else {
                    i5 = profileActivity.botPermissionLocation;
                    if (i == i5) {
                        String L09 = qf6.L0(2131752982);
                        rr0 rr0Var = profileActivity.t2;
                        boolean z14 = rr0Var != null && rr0Var.f();
                        int themedColor4 = profileActivity.getThemedColor(wtb.lk);
                        i10 = profileActivity.botPermissionBiometry;
                        qqbVar.m(L09, z14, R.drawable.filled_access_location, themedColor4, i10 != -1);
                    } else {
                        i6 = profileActivity.botPermissionBiometry;
                        if (i == i6) {
                            String L010 = qf6.L0(2131752984);
                            sp0 sp0Var = profileActivity.u2;
                            qqbVar.m(L010, sp0Var != null && sp0Var.e, R.drawable.filled_access_fingerprint, profileActivity.getThemedColor(wtb.ok), false);
                        } else {
                            i7 = profileActivity.botPermissionEmojiStatus;
                            if (i == i7) {
                                String L011 = qf6.L0(2131752983);
                                TLRPC.UserFull userFull4 = profileActivity.w2;
                                boolean z15 = userFull4 != null && userFull4.bot_can_manage_emoji_status;
                                int themedColor5 = profileActivity.getThemedColor(wtb.jk);
                                i8 = profileActivity.botPermissionLocation;
                                if (i8 == -1) {
                                    i9 = profileActivity.botPermissionBiometry;
                                    if (i9 == -1) {
                                        z3 = false;
                                        qqbVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                                    }
                                }
                                z3 = true;
                                qqbVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                            }
                        }
                    }
                }
                uub.U(qqbVar.c, wtb.I6, profileActivity.A0);
                break;
            case 6:
                qt7 qt7Var = (qt7) view;
                if (i == profileActivity.O3) {
                    i17 = ((e) profileActivity).currentAccount;
                    SharedPreferences w1 = ah7.w1(i17);
                    long j3 = profileActivity.i1;
                    if (j3 == 0) {
                        j3 = profileActivity.e1;
                        if (j3 == 0) {
                            j3 = -profileActivity.f1;
                        }
                    }
                    String p2 = fu7.p(j3, profileActivity.g1, false);
                    boolean z16 = w1.getBoolean("custom_" + p2, false);
                    boolean contains = w1.contains("notify2_" + p2);
                    int g = x07.g("notify2_", p2, w1, 0);
                    int g2 = x07.g("notifyuntil_", p2, w1, 0);
                    if (g == 3 && g2 != Integer.MAX_VALUE) {
                        int currentTime = g2 - profileActivity.getConnectionsManager().getCurrentTime();
                        if (currentTime <= 0) {
                            str11 = z16 ? qf6.L0(2131747632) : qf6.L0(2131747606);
                            z5 = true;
                        } else {
                            if (currentTime < 3600) {
                                str11 = qf6.Y(2131742406, "WillUnmuteIn", qf6.G(currentTime / 60, "Minutes", new Object[0]));
                            } else if (currentTime < 86400) {
                                str11 = qf6.Y(2131742406, "WillUnmuteIn", qf6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                            } else if (currentTime < 31536000) {
                                str11 = qf6.Y(2131742406, "WillUnmuteIn", qf6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                            }
                            z5 = false;
                        }
                    } else if (g == 0) {
                        if (!contains) {
                            z4 = profileActivity.getNotificationsController().w(j3);
                            if (z4) {
                                L03 = qf6.L0(2131747608);
                            } else if (z16) {
                                str11 = qf6.L0(2131747632);
                                z5 = z4;
                            } else {
                                L03 = qf6.L0(2131747606);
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
                        str11 = qf6.L0(2131747608);
                    }
                    if (hashSet != null && !hashSet.isEmpty()) {
                        str11 = String.format(Locale.US, qf6.J0(hashSet.size(), "NotificationTopicExceptionsDesctription"), str11, Integer.valueOf(hashSet.size()));
                    }
                    String str16 = str11;
                    qt7Var.setAnimationsEnabled(profileActivity.r5);
                    qt7Var.b(qf6.L0(2131747638), str16, 0, z5, 0, false, profileActivity.l4 >= 0, false);
                    break;
                }
                break;
            case 7:
                view.setTag(Integer.valueOf(i));
                break;
            case 8:
                vgc vgcVar = (vgc) view;
                try {
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = profileActivity.U4;
                    chatParticipant = !isEmpty ? (TLRPC.ChatParticipant) arrayList5.get(((Integer) arrayList.get(i - profileActivity.x4)).intValue()) : (TLRPC.ChatParticipant) arrayList5.get(i - profileActivity.x4);
                } catch (Exception e) {
                    ve4.f(e);
                }
                if (chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str17 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = qf6.L0(2131752389);
                            }
                            z9 = false;
                            z10 = true;
                            z11 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = qf6.L0(2131752487);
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
                                str18 = qf6.L0(2131752389);
                            }
                            str9 = str18;
                            z6 = false;
                            z7 = true;
                            z8 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = qf6.L0(2131752487);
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
                    TLRPC.User X15 = profileActivity.getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                    vgcVar.a(str9, z7, z8, mhc.D(X15) && oe2.h(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1))), new nw5(this, X15, str9, z7, z8, z6, (byte) 1));
                    vgcVar.e(X15, i != profileActivity.y4 + (-1));
                    break;
                }
                break;
            case 12:
                view.requestLayout();
                break;
            case 15:
                tha thaVar = (tha) view;
                if (i == profileActivity.d3) {
                    thaVar.setType(1);
                    break;
                } else if (i == profileActivity.b3) {
                    thaVar.setType(0);
                    break;
                } else if (i == profileActivity.Z2) {
                    thaVar.setType(2);
                    break;
                }
                break;
            case 17:
                ((grb) view).setText(qf6.L0(2131753139));
                break;
            case 20:
                ((uqb) view).f(qf6.L0(2131747638), !profileActivity.getMessagesController().o2(profileActivity.a(), profileActivity.g1), false);
                break;
            case 21:
                b09 b09Var = (b09) view;
                TLRPC.UserFull userFull5 = profileActivity.w2;
                b09Var.a(userFull5 != null ? userFull5.business_location : null, profileActivity.N3 < 0 && !profileActivity.s1);
                break;
            case 22:
                wz8 wz8Var = (wz8) view;
                wz8Var.setOnTimezoneSwitchClick(new uw8(this, (byte) 1));
                TLRPC.UserFull userFull6 = profileActivity.w2;
                wz8Var.a(userFull6 != null ? userFull6.business_work_hours : null, profileActivity.R4, profileActivity.S4, (profileActivity.N3 < 0 && !profileActivity.s1) || profileActivity.Q3 >= 0);
                break;
            case 23:
                fy8 fy8Var = (fy8) view;
                TLRPC.Chat M03 = profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.w2.personal_channel_id));
                ey8 ey8Var = profileActivity.x2;
                fy8Var.a(ey8Var != null ? ey8Var.d : null, M03);
                break;
            case 26:
                grb grbVar = (grb) view;
                grbVar.setLinkTextRippleColor(null);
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
                    TLRPC.User X17 = (peerSettings == null || peerSettings.bot_owner_id == 0) ? null : profileActivity.getMessagesController().X1(Long.valueOf(peerSettings.bot_owner_id));
                    if (profileActivity.l4 >= 0 || botVerification != null || valueOf != null || X16 != null || X17 != null) {
                        grbVar.setFixedSize(0);
                        TLRPC.User X18 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                        boolean z17 = X18 != null && X18.bot && X18.bot_can_edit;
                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                        if (profileActivity.l4 >= 0) {
                            spannableStringBuilder4.append(pl.R2(qf6.L0(z17 ? 2131746419 : 2131746421), new r88((byte) 4, (Object) this, z17)));
                            if (botVerification != null || valueOf != null) {
                                spannableStringBuilder4.append("\n\n\n");
                            }
                        }
                        if (botVerification != null) {
                            spannableStringBuilder4.append("x");
                            spannableStringBuilder4.setSpan(new pm(botVerification.icon, grbVar.getTextView().getPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                            spannableStringBuilder4.append(" ");
                            SpannableString spannableString2 = new SpannableString(u87.h0(botVerification.description, false));
                            try {
                                pl.c(spannableString2, 1, false, false);
                                for (URLSpan uRLSpan : (URLSpan[]) spannableString2.getSpans(0, spannableString2.length(), URLSpan.class)) {
                                    int spanStart = spannableString2.getSpanStart(uRLSpan);
                                    int spanEnd = spannableString2.getSpanEnd(uRLSpan);
                                    String url = uRLSpan.getURL();
                                    spannableString2.removeSpan(uRLSpan);
                                    spannableString2.setSpan(new xw8(this, url, url), spanStart, spanEnd, 33);
                                }
                            } catch (Exception e2) {
                                ve4.f(e2);
                            }
                            spannableStringBuilder4.append((CharSequence) spannableString2);
                        } else if (valueOf != null && (X1 = profileActivity.getMessagesController().X1(valueOf)) != null) {
                            int length = spannableStringBuilder4.length();
                            spannableStringBuilder4.append("</>");
                            spannableStringBuilder4.setSpan(new no2(R.drawable.managed_bot), length, spannableStringBuilder4.length(), 33);
                            spannableStringBuilder4.append(" ");
                            spannableStringBuilder4.append(pl.O2(qf6.Z(2131746423, mhc.p(X1)), wtb.Xc, profileActivity.A0, new ns8(this, valueOf, (byte) 17), false));
                        }
                        if (X16 != null || X17 != null) {
                            if (spannableStringBuilder4.length() > 0) {
                                spannableStringBuilder4.append("\n\n");
                            }
                            if (X16 != null) {
                                final long j4 = X16.id;
                                spannableStringBuilder4.append(pl.O2(qf6.Z(2131746426, mhc.r(X16)), wtb.Xc, profileActivity.A0, new Runnable(this) { // from class: vw8
                                    public final /* synthetic */ gx8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        long j5 = j4;
                                        gx8 gx8Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                gx8Var.e.presentFragment(ProfileActivity.Q2(j5));
                                                break;
                                            default:
                                                gx8Var.e.presentFragment(ProfileActivity.Q2(j5));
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
                                spannableStringBuilder4.append(pl.O2(qf6.Z(2131746427, mhc.r(X17)), wtb.Xc, profileActivity.A0, new Runnable(this) { // from class: vw8
                                    public final /* synthetic */ gx8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        long j52 = j5;
                                        gx8 gx8Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                gx8Var.e.presentFragment(ProfileActivity.Q2(j52));
                                                break;
                                            default:
                                                gx8Var.e.presentFragment(ProfileActivity.Q2(j52));
                                                break;
                                        }
                                    }
                                }, false));
                            }
                        }
                        grbVar.setLinkTextRippleColor(Integer.valueOf(wtb.p1(0.2f, profileActivity.getThemedColor(wtb.B6))));
                        grbVar.setText(spannableStringBuilder4);
                        break;
                    } else {
                        grbVar.setFixedSize(14);
                        grbVar.setText(null);
                        break;
                    }
                } else if (i == profileActivity.U3) {
                    TLRPC.User X19 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                    if (X19 == null || !X19.bot || !X19.bot_can_edit) {
                        grbVar.setFixedSize(0);
                        String r = mhc.r(X19);
                        TLRPC.UserFull userFull9 = profileActivity.w2;
                        grbVar.setText(qf6.Z(2131746429, r, cc.J0((userFull9 == null || (starrefprogram = userFull9.starref_program) == null) ? 0 : starrefprogram.commission_permille)));
                        break;
                    } else {
                        grbVar.setFixedSize(0);
                        String r2 = mhc.r(X19);
                        TLRPC.UserFull userFull10 = profileActivity.w2;
                        grbVar.setText(qf6.Z(2131746428, r2, cc.J0((userFull10 == null || (starrefprogram2 = userFull10.starref_program) == null) ? 0 : starrefprogram2.commission_permille)));
                        break;
                    }
                }
                break;
            case 27:
                zb zbVar = (zb) view;
                zbVar.a(profileActivity.getThemedColor(wtb.lk), R.drawable.filled_affiliate, qf6.L0(2131746430), null);
                TLRPC.UserFull userFull11 = profileActivity.w2;
                if (userFull11 != null && (starrefprogram3 = userFull11.starref_program) != null) {
                    str12 = cc.J0(starrefprogram3.commission_permille);
                }
                zbVar.setPercent(str12);
                break;
            case 32:
                TextView textView = (TextView) view;
                textView.setPadding(pl.M(16.0f), pl.M(10.0f), pl.M(16.0f), pl.M(10.0f));
                if (i == profileActivity.m4) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("⚠️");
                    no2 no2Var = new no2(R.drawable.round_warn);
                    no2Var.d(pl.M(1.0f));
                    no2Var.y = wtb.v0(wtb.nk, profileActivity.A0);
                    profileActivity.Y6 = no2Var;
                    spannableStringBuilder5.setSpan(no2Var, 0, spannableStringBuilder5.length(), 33);
                    spannableStringBuilder5.append((CharSequence) " ");
                    spannableStringBuilder5.append((CharSequence) qf6.Z(2131746335, mhc.l(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)))));
                    textView.setText(spannableStringBuilder5);
                    break;
                }
                break;
            case 33:
                rp2 rp2Var = (rp2) view;
                if (profileActivity.F2 != null) {
                    i19 = ((e) profileActivity).currentAccount;
                    rp2Var.a(i19, profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.F2.linked_community_id)));
                    break;
                } else if (profileActivity.e1 != 0 && (X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1))) != null) {
                    i18 = ((e) profileActivity).currentAccount;
                    rp2Var.a(i18, profileActivity.getMessagesController().M0(Long.valueOf(X12.linked_community_id)));
                    break;
                }
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View hj5Var;
        View view;
        View cx8Var;
        View view2;
        byte b = 0;
        Context context = this.c;
        ProfileActivity profileActivity = this.e;
        switch (i) {
            case 1:
                hj5Var = new hj5(this.c, wtb.L6, 18, 7, false, profileActivity.A0);
                break;
            case 2:
            case 19:
            case es7.S /* 30 */:
                zw8 zw8Var = new zw8(18, profileActivity.A0, this.c, i == 30, i == 19);
                zw8Var.setContentDescriptionValueFirst(true);
                view = zw8Var;
                hj5Var = view;
                break;
            case 3:
                ax8 ax8Var = new ax8(this, context, profileActivity, profileActivity.A0);
                profileActivity.j6 = ax8Var;
                view2 = ax8Var;
                hj5Var = view2;
                break;
            case 4:
                view2 = new ta2(this, context, profileActivity.A0);
                hj5Var = view2;
                break;
            case 5:
                View jr3Var = new jr3(context, profileActivity.A0);
                jr3Var.setPadding(pl.M(20.0f), pl.M(4.0f), 0, 0);
                hj5Var = jr3Var;
                break;
            case 6:
                hj5Var = new bx8(context, 18, 70, false, profileActivity.A0);
                break;
            case 7:
                hj5Var = new fia(context, (ep9) null);
                break;
            case 8:
                view = new vgc(profileActivity.z4 == -1 ? 9 : 6, 0, profileActivity.A0, this.c, true, false);
                hj5Var = view;
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                grb grbVar = new grb(10, profileActivity.A0, context);
                grbVar.getTextView().setGravity(1);
                uub.X(grbVar.getTextView(), wtb.A6, profileActivity.A0);
                grbVar.getTextView().setMovementMethod(null);
                grbVar.setText(pl.D0());
                grbVar.getTextView().setPadding(0, pl.M(14.0f), 0, pl.M(14.0f));
                hj5Var = grbVar;
                break;
            case 11:
            case 31:
                cx8Var = new cx8(context, pl.M(i == 31 ? 12.0f : 6.0f));
                cx8Var.setTag(-33024);
                hj5Var = cx8Var;
                break;
            case 12:
                cx8Var = new dx8(this, context);
                cx8Var.setBackground(new ColorDrawable(0));
                cx8Var.setTag(-33024);
                hj5Var = cx8Var;
                break;
            case 13:
                if (profileActivity.O.getParent() != null) {
                    ((ViewGroup) profileActivity.O.getParent()).removeView(profileActivity.O);
                }
                View view3 = profileActivity.O;
                view3.setTag(-33024);
                hj5Var = view3;
                break;
            case 15:
                view2 = new fx8(this, context, profileActivity.A0);
                hj5Var = view2;
                break;
            case 17:
                hj5Var = new grb(context, profileActivity.A0);
                break;
            case 18:
            case 24:
                View l09Var = new l09(i == 18 ? 0 : 1, profileActivity.A0, context);
                uub.h(wtb.d6, profileActivity.A0, l09Var);
                hj5Var = l09Var;
                break;
            case 20:
                hj5Var = new uqb(18, profileActivity.A0, context, false);
                break;
            case 21:
                View b09Var = new b09(context, profileActivity.A0);
                uub.h(wtb.d6, profileActivity.A0, b09Var);
                hj5Var = b09Var;
                break;
            case 22:
                View ex8Var = new ex8(context, profileActivity.A0);
                uub.h(wtb.d6, profileActivity.A0, ex8Var);
                hj5Var = ex8Var;
                break;
            case 23:
                hj5Var = new ww8(profileActivity);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                b61 b61Var = new b61(profileActivity.A0, context, true);
                b61Var.f();
                b61Var.i(qf6.M0(2131746422, null), false, true);
                b61Var.setOnClickListener(new uw8(this, b));
                frameLayout.addView(b61Var, sye.d(-1, 48.0f, es7.D1, 18.0f, 14.0f, 18.0f, 14.0f));
                uub.h(wtb.d6, profileActivity.A0, frameLayout);
                view2 = frameLayout;
                hj5Var = view2;
                break;
            case 26:
                hj5Var = new grb(context, profileActivity.A0);
                break;
            case 27:
                hj5Var = new zb(context, profileActivity.A0);
                break;
            case 28:
                View i82Var = new i82(context, (byte) 21);
                i82Var.setTag(-33024);
                hj5Var = i82Var;
                break;
            case 32:
                hj5Var = new sx8(profileActivity, context);
                break;
            case 33:
                hj5Var = new rp2(context, profileActivity.A0);
                break;
        }
        if (i != 13) {
            hj5Var.setLayoutParams(new bd9(-1, -2));
        }
        return new wb9(hj5Var);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        View view = pd9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.O) {
            profileActivity.Q = true;
        }
        if (view instanceof arb) {
            ((arb) view).a.setLoading(profileActivity.o5);
            ((arb) view).b.setLoading(profileActivity.o5);
        }
    }

    @Override // sc9
    public final void z(pd9 pd9Var) {
        View view = pd9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.O) {
            profileActivity.Q = false;
        }
    }
}

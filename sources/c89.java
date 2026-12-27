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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c89 extends on9 {
    public final Context c;
    public final HashMap d = new HashMap();
    public final /* synthetic */ ProfileActivity e;

    public c89(ProfileActivity profileActivity, Context context) {
        this.e = profileActivity;
        this.c = context;
    }

    @Override // un9
    public final void A(qo9 qo9Var) {
        int b = qo9Var.b();
        ProfileActivity profileActivity = this.e;
        if (b == profileActivity.S2) {
            profileActivity.Q2 = null;
        }
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        ProfileActivity profileActivity = this.e;
        if (profileActivity.j3 != -1) {
            int b = qo9Var.b();
            if (b != profileActivity.j3 && b != profileActivity.X2 && b != profileActivity.l3 && b != profileActivity.k3 && b != profileActivity.Z2 && b != profileActivity.a3 && b != profileActivity.D3 && b != profileActivity.m3 && b != profileActivity.n3 && b != profileActivity.u3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.q3 && b != profileActivity.v3 && b != profileActivity.w3 && b != profileActivity.z3 && b != profileActivity.A3 && b != profileActivity.B3 && b != profileActivity.C3 && b != profileActivity.S2 && b != profileActivity.g4 && b != profileActivity.i4 && b != profileActivity.m4 && b != profileActivity.l4 && b != profileActivity.p3 && b != profileActivity.Y2 && b != profileActivity.U2 && b != profileActivity.j4 && b != profileActivity.k4 && b != profileActivity.w4) {
                return false;
            }
        } else {
            View view = qo9Var.a;
            if (view instanceof xde) {
                Object currentObject = ((xde) view).getCurrentObject();
                if ((currentObject instanceof TLRPC.User) && nee.D((TLRPC.User) currentObject)) {
                    return false;
                }
            }
            int i = qo9Var.f;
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
                if (!((uec) arrayList2.get(i)).active || (str != null && str.equals(((uec) arrayList2.get(i)).username))) {
                    arrayList2.remove(i);
                    i--;
                }
                i++;
            }
            if (arrayList2.size() > 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    uec uecVar = (uec) arrayList2.get(i2);
                    SpannableString spannableString = new SpannableString(w50.i("@", uecVar.username));
                    HashMap hashMap = this.d;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(uecVar);
                    if (clickableSpan == null) {
                        u79 u79Var = new u79(this, uecVar, uecVar.username);
                        hashMap.put(uecVar, u79Var);
                        clickableSpan = u79Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new yw4(fqd.Rc, this.e.D0), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = oo6.M0(2131743117, null);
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

    @Override // un9
    public final int b() {
        return this.e.R2;
    }

    @Override // un9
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
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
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
        uec uecVar;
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
        TLRPC.User b2;
        TL_payments.starRefProgram starrefprogram3;
        TLRPC.User b22;
        int i18;
        int i19;
        ProfileActivity profileActivity = this.e;
        ArrayList arrayList = profileActivity.d5;
        HashSet hashSet = profileActivity.w5;
        int i20 = qo9Var.f;
        View view = qo9Var.a;
        String str10 = "";
        String str11 = null;
        r11 = null;
        String str12 = null;
        TLRPC.ChatParticipant chatParticipant = null;
        final byte b3 = 0;
        switch (i20) {
            case 1:
                mr5 mr5Var = (mr5) view;
                if (i == profileActivity.H3) {
                    if (!xg2.T(profileActivity.I2) || profileActivity.I2.megagroup || profileActivity.O3 == -1) {
                        mr5Var.setText(oo6.L0(2131748839));
                    } else {
                        mr5Var.setText(oo6.L0(2131745790));
                    }
                } else if (i == profileActivity.E4) {
                    mr5Var.setText(oo6.L0(2131752308));
                } else if (i == profileActivity.i3) {
                    mr5Var.setText(oo6.L0(2131745545));
                } else if (i == profileActivity.W2) {
                    mr5Var.setText(oo6.L0(2131754705));
                } else if (i == profileActivity.t3) {
                    mr5Var.setText(oo6.L0(2131745035));
                } else if (i == profileActivity.y3) {
                    mr5Var.setText(oo6.L0(2131745042));
                } else if (i == profileActivity.y4) {
                    mr5Var.setText(oo6.L0(2131752951));
                }
                int themedColor = profileActivity.getThemedColor(fqd.F6);
                RectF rectF = ProfileActivity.o7;
                mr5Var.setTextColor(themedColor);
                break;
            case 2:
            case 19:
            case q28.S /* 30 */:
                ind indVar = (ind) view;
                if (i == profileActivity.Y2) {
                    TLRPC.UserFull c2 = profileActivity.getMessagesController().c2(profileActivity.h1);
                    if (c2 != null && c2.birthday != null) {
                        boolean d = hm0.d(c2);
                        TL_account.TL_birthday tL_birthday = c2.birthday;
                        boolean z12 = (tL_birthday.flags & 1) != 0;
                        int years = z12 ? Period.between(LocalDate.of(tL_birthday.year, tL_birthday.month, tL_birthday.day), LocalDate.now()).getYears() : -1;
                        String l0 = UserInfoActivity.l0(c2.birthday);
                        indVar.c(o24.q(z12 ? oo6.G(years, d ? "ProfileBirthdayTodayValueYear" : "ProfileBirthdayValueYear", l0) : oo6.Z(d ? 2131746287 : 2131746284, l0), indVar.a, new q79(this, qo9Var, i, b3)), oo6.L0(d ? 2131746288 : 2131746290), (!profileActivity.t1 && profileActivity.S3 == -1 && profileActivity.T3 == -1) ? false : true);
                        if (!profileActivity.v1 && d && !profileActivity.getMessagesController().U3()) {
                            b = 1;
                            z = false;
                            b3 = b;
                        }
                    }
                    b = 0;
                    z = false;
                    b3 = b;
                } else {
                    if (i == profileActivity.K3) {
                        TLRPC.User b23 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                        if (b23 != null) {
                            if (!TextUtils.isEmpty(profileActivity.r5)) {
                                L02 = uwb.k(new StringBuilder("+"), profileActivity.r5, wm8.g());
                                str8 = profileActivity.r5;
                            } else if (!TextUtils.isEmpty(b23.phone)) {
                                String k = uwb.k(new StringBuilder("+"), b23.phone, wm8.g());
                                str8 = b23.phone;
                                L02 = k;
                            }
                            boolean z13 = str8 == null && str8.matches("888\\d{8}");
                            profileActivity.p5 = z13;
                            indVar.c(L02, oo6.L0(!z13 ? 2131754204 : 2131746856), false);
                        }
                        L02 = oo6.L0(2131746859);
                        str8 = null;
                        if (str8 == null) {
                        }
                        profileActivity.p5 = z13;
                        indVar.c(L02, oo6.L0(!z13 ? 2131754204 : 2131746856), false);
                    } else if (i == profileActivity.L3) {
                        TLRPC.UserFull c22 = profileActivity.getMessagesController().c2(profileActivity.h1);
                        if (c22 != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = c22.note;
                            i4 = ((e) profileActivity).currentAccount;
                            if (aee.h(i4).p()) {
                                i0 = hh7.i0(tL_textWithEntities, false);
                                if (!(i0 instanceof SpannableStringBuilder)) {
                                    i0 = new SpannableStringBuilder(i0);
                                }
                                an.c((SpannableStringBuilder) i0, 1, false, false);
                            } else {
                                i0 = hh7.i0(hh7.L5(tL_textWithEntities), false);
                            }
                            indVar.d(i0, oo6.L0(2131746214), oo6.L0(2131746213));
                        }
                    } else if (i == profileActivity.P3) {
                        ArrayList arrayList2 = new ArrayList();
                        if (profileActivity.h1 != 0) {
                            TLRPC.User b24 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                            if (b24 != null) {
                                arrayList2.addAll(b24.usernames);
                                if (!TextUtils.isEmpty(b24.username)) {
                                    uecVar = cm3.b(b24.username, arrayList2);
                                    str5 = b24.username;
                                    ArrayList arrayList3 = b24 != null ? new ArrayList() : new ArrayList(b24.usernames);
                                    if (TextUtils.isEmpty(str5)) {
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < arrayList3.size()) {
                                                uec uecVar2 = (uec) arrayList3.get(i21);
                                                if (uecVar2 == null || !uecVar2.active || TextUtils.isEmpty(uecVar2.username)) {
                                                    i21++;
                                                } else {
                                                    str5 = uecVar2.username;
                                                    uecVar = uecVar2;
                                                }
                                            }
                                        }
                                    }
                                    String L04 = oo6.L0(2131743123);
                                    if (str5 == null) {
                                        String concat = "@".concat(str5);
                                        if (uecVar == null || uecVar.editable) {
                                            str7 = concat;
                                        } else {
                                            SpannableString spannableString = new SpannableString(concat);
                                            HashMap hashMap = this.d;
                                            ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(uecVar);
                                            if (clickableSpan == null) {
                                                u79 u79Var = new u79(this, uecVar, uecVar.username);
                                                hashMap.put(uecVar, u79Var);
                                                clickableSpan = u79Var;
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
                            uecVar = null;
                            str5 = null;
                            if (b24 != null) {
                            }
                            if (TextUtils.isEmpty(str5)) {
                            }
                            String L042 = oo6.L0(2131743123);
                            if (str5 == null) {
                            }
                            z = !profileActivity.v1;
                            ArrayList arrayList42 = arrayList3;
                            str3 = str7;
                            arrayList2 = arrayList42;
                            str4 = L042;
                        } else if (profileActivity.I2 != null) {
                            TLRPC.Chat O0 = profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1));
                            String K = xg2.K(O0, false);
                            if (O0 != null) {
                                arrayList2.addAll(O0.usernames);
                            }
                            if (xg2.t0(O0)) {
                                z2 = !profileActivity.v1;
                                StringBuilder sb = new StringBuilder();
                                g09.A(profileActivity.getMessagesController().S2, "/", K, sb);
                                String str13 = str10;
                                if (profileActivity.j1 != 0) {
                                    str13 = "/" + profileActivity.j1;
                                }
                                sb.append(str13);
                                str6 = sb.toString();
                                str4 = oo6.L0(2131748791);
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
                                str4 = oo6.L0(2131748787);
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
                        indVar.c(str3, E(str5, arrayList2, str4), profileActivity.J3 == -1 && !(!profileActivity.t1 && profileActivity.S3 == -1 && profileActivity.T3 == -1) && profileActivity.Y2 < 0);
                    } else if (i == profileActivity.M3) {
                        TLRPC.ChatFull chatFull = profileActivity.y2;
                        if (chatFull != null) {
                            t0c t0cVar = chatFull.location;
                            if (t0cVar instanceof u0c) {
                                indVar.c(((u0c) t0cVar).address, oo6.L0(2131753914), false);
                            }
                        }
                    } else if (i == profileActivity.X2) {
                        i3 = ((e) profileActivity).currentAccount;
                        TLRPC.User f = aee.h(i3).f();
                        indVar.c((f == null || (str2 = f.phone) == null || str2.length() == 0) ? oo6.L0(2131747397) : uwb.k(new StringBuilder("+"), f.phone, wm8.g()), oo6.L0(2131743709), true);
                        indVar.setContentDescriptionValueFirst(false);
                    } else if (i == profileActivity.Z2) {
                        i2 = ((e) profileActivity).currentAccount;
                        TLRPC.User f2 = aee.h(i2).f();
                        String L05 = oo6.L0(2131743123);
                        if (f2 == null || f2.usernames.size() <= 0) {
                            String p = nee.p(f2);
                            if (f2 == null || TextUtils.isEmpty(p)) {
                                L0 = oo6.L0(2131743110);
                                charSequence = L05;
                            } else {
                                L0 = w50.i("@", p);
                                charSequence = L05;
                            }
                        } else {
                            int i22 = 0;
                            while (true) {
                                if (i22 < f2.usernames.size()) {
                                    uec uecVar3 = f2.usernames.get(i22);
                                    if (uecVar3 == null || !uecVar3.active || TextUtils.isEmpty(uecVar3.username)) {
                                        i22++;
                                    } else {
                                        str = uecVar3.username;
                                    }
                                } else {
                                    str = null;
                                }
                            }
                            if (str == null) {
                                str = f2.username;
                            }
                            L0 = (str == null || TextUtils.isEmpty(str)) ? oo6.L0(2131743110) : "@".concat(str);
                            charSequence = E(str, f2.usernames, L05);
                        }
                        indVar.c(L0, charSequence, true);
                        indVar.setContentDescriptionValueFirst(true);
                    }
                    z = false;
                }
                if (b3 != 0) {
                    Drawable drawable = indVar.getContext().getDrawable(R.drawable.msg_input_gift);
                    int themedColor2 = profileActivity.getThemedColor(fqd.P6);
                    RectF rectF2 = ProfileActivity.o7;
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    profileActivity.j7 = drawable;
                    if (nee.c(profileActivity.z2)) {
                        indVar.setImage(null);
                        indVar.setImageClickListener(null);
                    } else {
                        indVar.b(drawable, oo6.L0(2131749369));
                        indVar.setImageClickListener(new g59(profileActivity, (byte) 12));
                    }
                } else if (z) {
                    Drawable drawable2 = indVar.getContext().getDrawable(R.drawable.header_qr_24);
                    int themedColor3 = profileActivity.getThemedColor(fqd.p8);
                    RectF rectF3 = ProfileActivity.o7;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
                    profileActivity.k7 = drawable2;
                    indVar.b(drawable2, oo6.L0(2131750352));
                    indVar.setImageClickListener(new g59(profileActivity, (byte) 12));
                } else {
                    indVar.setImage(null);
                    indVar.setImageClickListener(null);
                }
                indVar.setTag(Integer.valueOf(i));
                indVar.a.setLoading(profileActivity.x5);
                indVar.b.setLoading(profileActivity.x5);
                break;
            case 3:
                s1 s1Var = (s1) view;
                if (i == profileActivity.N3) {
                    TLRPC.User user = profileActivity.z2.user;
                    if (user == null) {
                        user = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.z2.id));
                    }
                    s1Var.f(profileActivity.z2.about, oo6.L0(2131743214), profileActivity.v2 || !(user == null || !user.premium || profileActivity.z2.about == null));
                    break;
                } else if (i == profileActivity.O3) {
                    String str15 = profileActivity.y2.about;
                    while (str15.contains("\n\n\n")) {
                        str15 = str15.replace("\n\n\n", "\n\n");
                    }
                    s1Var.f(str15, oo6.L0(2131751382), xg2.T(profileActivity.I2) && !profileActivity.I2.megagroup);
                    break;
                } else if (i == profileActivity.a3) {
                    TLRPC.UserFull userFull = profileActivity.z2;
                    if (userFull == null || !TextUtils.isEmpty(userFull.about)) {
                        TLRPC.UserFull userFull2 = profileActivity.z2;
                        s1Var.f(userFull2 == null ? oo6.L0(2131748418) : userFull2.about, oo6.L0(2131743214), profileActivity.getUserConfig().p());
                        TLRPC.UserFull userFull3 = profileActivity.z2;
                        profileActivity.D2 = userFull3 != null ? userFull3.about : null;
                    } else {
                        s1Var.f(oo6.L0(2131743214), oo6.L0(2131743213), false);
                        profileActivity.D2 = null;
                    }
                    s1Var.setMoreButtonDisabled(true);
                    break;
                }
                break;
            case 4:
            case 18:
            case 24:
                ymd ymdVar = (ymd) view;
                int i23 = fqd.g6;
                int i24 = fqd.A6;
                ymdVar.g(i23, i24);
                ymdVar.setTag(Integer.valueOf(i24));
                if (i == profileActivity.B4) {
                    int i25 = profileActivity.getMessagesController().c1(Integer.valueOf(cm3.h(profileActivity.l1))).ttl;
                    ymdVar.q(oo6.L0(2131748226), i25 == 0 ? oo6.L0(2131744917) : oo6.c0(i25), false, false);
                } else if (i == profileActivity.W4) {
                    ymdVar.k(oo6.L0(2131743360), false);
                    ymdVar.g(-1, fqd.j7);
                } else if (i == profileActivity.C4) {
                    by5 by5Var = new by5();
                    TLRPC.EncryptedChat c1 = profileActivity.getMessagesController().c1(Integer.valueOf(cm3.h(profileActivity.l1)));
                    byte[] bArr = c1.key_hash;
                    by5Var.a = bArr;
                    if (bArr == null) {
                        byte[] bArr2 = c1.auth_key;
                        Typeface typeface = an.a;
                        byte[] bArr3 = new byte[16];
                        System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                        by5Var.a = bArr3;
                        c1.key_hash = bArr3;
                    }
                    by5Var.invalidateSelf();
                    ymdVar.v(oo6.L0(2131751055), by5Var, false);
                    ymdVar.setValueImageAlignedToValue(true);
                } else if (i == profileActivity.X4) {
                    ymdVar.g(-1, fqd.i6);
                    if (profileActivity.I2.megagroup) {
                        ymdVar.k(oo6.L0(2131746225), false);
                    } else {
                        ymdVar.k(oo6.L0(2131746226), false);
                    }
                } else if (i == profileActivity.I4) {
                    TLRPC.ChatFull chatFull2 = profileActivity.y2;
                    TLRPC.Chat chat = profileActivity.I2;
                    if (chatFull2 != null) {
                        if (!xg2.T(chat) || profileActivity.I2.megagroup) {
                            ymdVar.s(oo6.L0(2131752308), oo6.E(profileActivity.y2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.S4 + (-1));
                        } else {
                            ymdVar.s(oo6.L0(2131752214), oo6.E(profileActivity.y2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.S4 + (-1));
                        }
                    } else if (!xg2.T(chat) || profileActivity.I2.megagroup) {
                        ymdVar.o(R.drawable.msg_groups, oo6.L0(2131752308), i != profileActivity.S4 + (-1));
                    } else {
                        ymdVar.o(R.drawable.msg_groups, oo6.L0(2131752214), i != profileActivity.S4 + (-1));
                    }
                } else if (i == profileActivity.J4) {
                    if (profileActivity.y2 != null) {
                        ymdVar.s(oo6.L0(2131743885), String.format("%d", Integer.valueOf(profileActivity.y2.requests_pending)), R.drawable.msg_requests, i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.K4) {
                    if (profileActivity.y2 != null) {
                        ymdVar.s(oo6.L0(2131752454), String.format("%d", Integer.valueOf(profileActivity.y2.admins_count)), R.drawable.msg_admins, i != profileActivity.S4 - 1);
                    } else {
                        ymdVar.o(R.drawable.msg_admins, oo6.L0(2131752454), i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.L4) {
                    ymdVar.o(R.drawable.msg_customize, oo6.L0(2131752456), i != profileActivity.S4 - 1);
                } else if (i == profileActivity.O4) {
                    i15 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c = bw0.g(i15).c(-profileActivity.i1);
                    i16 = ((e) profileActivity).currentAccount;
                    long i26 = bw0.g(i16).i(-profileActivity.i1);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i26 > 0) {
                        double d2 = i26 / 1.0E9d;
                        if (d2 > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) an.p0((int) d2, 0));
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
                        spannableStringBuilder.append((CharSequence) "XTR ").append((CharSequence) xhb.Q0(c, 0.777f, ' '));
                    }
                    ymdVar.s(oo6.L0(2131752215), im1.L(xhb.j1(false, spannableStringBuilder, 0.7f, null), ymdVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_feature_paid, true);
                } else if (i == profileActivity.s4) {
                    ymdVar.g(fqd.p6, fqd.o6);
                    ymdVar.o(R.drawable.ai_model_add, oo6.L0(2131754291), false);
                    ymdVar.y = 17;
                    ymdVar.s = 61;
                } else if (i == profileActivity.M4) {
                    i14 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c3 = bw0.g(i14).c(profileActivity.h1);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (c3.amount > 0) {
                        spannableStringBuilder2.append((CharSequence) "XTR ").append((CharSequence) xhb.Q0(c3, 0.777f, ' '));
                    }
                    ymdVar.s(oo6.L0(2131753066), im1.L(xhb.j1(false, spannableStringBuilder2, 0.7f, null), ymdVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_premium_main, true);
                } else if (i == profileActivity.N4) {
                    i13 = ((e) profileActivity).currentAccount;
                    long i27 = bw0.g(i13).i(profileActivity.h1);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    if (i27 > 0) {
                        double d3 = i27 / 1.0E9d;
                        if (d3 > 1000.0d) {
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) an.p0((int) d3, 0));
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
                    ymdVar.s(oo6.L0(2131753065), im1.L(xhb.j1(false, spannableStringBuilder3, 0.7f, null), ymdVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.outline_gram_24, true);
                } else if (i == profileActivity.R4) {
                    if (profileActivity.y2 != null) {
                        String L06 = oo6.L0(2131752389);
                        TLRPC.ChatFull chatFull3 = profileActivity.y2;
                        ymdVar.s(L06, String.format("%d", Integer.valueOf(Math.max(chatFull3.banned_count, chatFull3.kicked_count))), R.drawable.msg_user_remove, i != profileActivity.S4 - 1);
                    } else {
                        ymdVar.o(R.drawable.msg_user_remove, oo6.L0(2131752389), i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.H4) {
                    ymdVar.g(i23, i24);
                    int i28 = i + 1;
                    ymdVar.o(R.drawable.msg_contact_add, oo6.L0(2131754394), profileActivity.S4 == -1 || (i28 >= profileActivity.F4 && i28 < profileActivity.G4));
                } else if (i == profileActivity.Y3) {
                    ymdVar.k(oo6.L0(2131745155), true);
                } else if (i == profileActivity.d4) {
                    ymdVar.o(R.drawable.msg_contact_add, oo6.L0(2131754370), false);
                    ymdVar.g(i23, i24);
                } else if (i == profileActivity.a4) {
                    ymdVar.o(R.drawable.menu_reaction_delete_24, oo6.L0(2131751430), false);
                    ymdVar.g(fqd.k7, fqd.j7);
                } else if (i == profileActivity.b4) {
                    TLRPC.Chat O02 = profileActivity.getMessagesController().O0(Long.valueOf(-profileActivity.o5));
                    if (O02 == null || !xg2.w(2, O02)) {
                        ymdVar.o(R.drawable.msg_report, oo6.L0(2131745773), false);
                    } else {
                        ymdVar.o(R.drawable.msg_block2, oo6.L0(2131745772), false);
                    }
                    ymdVar.g(fqd.k7, fqd.j7);
                } else if (i == profileActivity.Z3) {
                    ymdVar.k(oo6.L0(2131745748), false);
                    int i29 = fqd.j7;
                    ymdVar.g(-1, i29);
                    ymdVar.g(-1, i29);
                } else if (i == profileActivity.k3) {
                    ymdVar.u(oo6.L0(2131748696), oo6.j0(), false, R.drawable.msg2_language, false);
                    ymdVar.setImageLeft(23);
                } else if (i == profileActivity.j3) {
                    ymdVar.o(R.drawable.msg2_notifications, oo6.L0(2131747487), true);
                } else if (i == profileActivity.l3) {
                    ymdVar.o(R.drawable.msg2_secret, oo6.L0(2131746337), true);
                } else if (i == profileActivity.m3) {
                    ymdVar.o(R.drawable.msg2_data, oo6.L0(2131751600), true);
                } else if (i == profileActivity.n3) {
                    ymdVar.o(R.drawable.msg2_discussion, oo6.L0(2131752134), true);
                } else if (i == profileActivity.o3) {
                    ymdVar.o(R.drawable.msg2_folder, oo6.L0(2131750614), true);
                } else if (i == profileActivity.q3) {
                    ymdVar.o(R.drawable.msg2_sticker, oo6.L0(2131744310), true);
                } else if (i == profileActivity.p3) {
                    ymdVar.o(R.drawable.msg2_battery, oo6.L0(2131746632), true);
                } else if (i == profileActivity.u3) {
                    ymdVar.o(R.drawable.msg2_ask_question, oo6.L0(2131753939), true);
                } else if (i == profileActivity.v3) {
                    ymdVar.o(R.drawable.msg2_help, oo6.L0(2131743691), true);
                } else if (i == profileActivity.w3) {
                    ymdVar.o(R.drawable.msg2_policy, oo6.L0(2131746349), false);
                } else if (i == profileActivity.z3) {
                    ymdVar.k(oo6.L0(2131751536), true);
                } else if (i == profileActivity.A3) {
                    ymdVar.k(oo6.L0(2131751537), true);
                } else if (i == profileActivity.B3) {
                    ymdVar.k(oo6.L0(2131751573), profileActivity.C3 != -1);
                } else if (i == profileActivity.C3) {
                    ymdVar.k("Switch Backend", false);
                } else if (i == profileActivity.r3) {
                    ymdVar.o(R.drawable.msg2_devices, oo6.L0(2131751378), true);
                } else if (i == profileActivity.S2) {
                    profileActivity.Z.L(86);
                    profileActivity.Z.H();
                    ymdVar.p(oo6.L0(2131745072), profileActivity.Z, false);
                    ymdVar.g(fqd.p6, fqd.o6);
                    ymdVar.getImageView().setPadding(0, 0, 0, an.M(8.0f));
                    ymdVar.setImageLeft(12);
                    profileActivity.Q2 = ymdVar;
                } else if (i == profileActivity.e4) {
                    ymdVar.o(R.drawable.msg_contact_add, oo6.L0(2131753006), false);
                    ymdVar.g(fqd.p6, fqd.o6);
                } else if (i == profileActivity.g4) {
                    ymdVar.o(R.drawable.msg_groups_create, oo6.L0(2131754365), false);
                } else if (i == profileActivity.i4) {
                    ymdVar.p(oo6.L0(2131743680), new on(an.M(24.0f), an.M(24.0f), a19.d().f), true);
                    ymdVar.setImageLeft(23);
                } else if (i == profileActivity.j4) {
                    i12 = ((e) profileActivity).currentAccount;
                    tfb t = tfb.t(i12);
                    long j = t.m().amount;
                    String L07 = oo6.L0(2131748243);
                    CharSequence charSequence2 = str10;
                    if (t.e) {
                        charSequence2 = str10;
                        if (j > 0) {
                            charSequence2 = xhb.P0(t.m(), 0.85f, ' ');
                        }
                    }
                    ymdVar.t(L07, charSequence2, new on(an.M(24.0f), an.M(24.0f), a19.d().h), true);
                    ymdVar.setImageLeft(23);
                } else if (i == profileActivity.k4) {
                    i11 = ((e) profileActivity).currentAccount;
                    tfb I = tfb.I(i11);
                    long j2 = I.m().amount;
                    String L08 = oo6.L0(2131747934);
                    CharSequence charSequence3 = str10;
                    if (I.e) {
                        charSequence3 = str10;
                        if (j2 > 0) {
                            charSequence3 = xhb.P0(I.m(), 0.85f, ' ');
                        }
                    }
                    ymdVar.s(L08, charSequence3, R.drawable.settings_gram_24, true);
                    ymdVar.setImageLeft(23);
                } else if (i == profileActivity.l4) {
                    ymdVar.o(R.drawable.menu_shop, oo6.L0(2131743701), true);
                    ymdVar.setImageLeft(23);
                } else if (i == profileActivity.m4) {
                    ymdVar.o(R.drawable.menu_gift, oo6.L0(2131745195), false);
                    ymdVar.setImageLeft(23);
                } else {
                    i5 = profileActivity.botPermissionLocation;
                    if (i == i5) {
                        String L09 = oo6.L0(2131752952);
                        nt0 nt0Var = profileActivity.w2;
                        boolean z14 = nt0Var != null && nt0Var.f();
                        int themedColor4 = profileActivity.getThemedColor(fqd.dk);
                        i10 = profileActivity.botPermissionBiometry;
                        ymdVar.m(L09, z14, R.drawable.filled_access_location, themedColor4, i10 != -1);
                    } else {
                        i6 = profileActivity.botPermissionBiometry;
                        if (i == i6) {
                            String L010 = oo6.L0(2131752954);
                            or0 or0Var = profileActivity.x2;
                            ymdVar.m(L010, or0Var != null && or0Var.e, R.drawable.filled_access_fingerprint, profileActivity.getThemedColor(fqd.gk), false);
                        } else {
                            i7 = profileActivity.botPermissionEmojiStatus;
                            if (i == i7) {
                                String L011 = oo6.L0(2131752953);
                                TLRPC.UserFull userFull4 = profileActivity.z2;
                                boolean z15 = userFull4 != null && userFull4.bot_can_manage_emoji_status;
                                int themedColor5 = profileActivity.getThemedColor(fqd.bk);
                                i8 = profileActivity.botPermissionLocation;
                                if (i8 == -1) {
                                    i9 = profileActivity.botPermissionBiometry;
                                    if (i9 == -1) {
                                        z3 = false;
                                        ymdVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                                    }
                                }
                                z3 = true;
                                ymdVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                            }
                        }
                    }
                }
                hrd.U(ymdVar.c, fqd.C6, profileActivity.D0);
                break;
            case 6:
                b48 b48Var = (b48) view;
                if (i == profileActivity.R3) {
                    i17 = ((e) profileActivity).currentAccount;
                    SharedPreferences A1 = wp7.A1(i17);
                    long j3 = profileActivity.l1;
                    if (j3 == 0) {
                        j3 = profileActivity.h1;
                        if (j3 == 0) {
                            j3 = -profileActivity.i1;
                        }
                    }
                    String p2 = o48.p(j3, profileActivity.j1, false);
                    boolean z16 = A1.getBoolean("custom_" + p2, false);
                    boolean contains = A1.contains("notify2_" + p2);
                    int g = cz6.g("notify2_", p2, A1, 0);
                    int g2 = cz6.g("notifyuntil_", p2, A1, 0);
                    if (g == 3 && g2 != Integer.MAX_VALUE) {
                        int currentTime = g2 - profileActivity.getConnectionsManager().getCurrentTime();
                        if (currentTime <= 0) {
                            str11 = z16 ? oo6.L0(2131747483) : oo6.L0(2131747457);
                            z5 = true;
                        } else {
                            if (currentTime < 3600) {
                                str11 = oo6.Y(2131742211, "WillUnmuteIn", oo6.G(currentTime / 60, "Minutes", new Object[0]));
                            } else if (currentTime < 86400) {
                                str11 = oo6.Y(2131742211, "WillUnmuteIn", oo6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                            } else if (currentTime < 31536000) {
                                str11 = oo6.Y(2131742211, "WillUnmuteIn", oo6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                            }
                            z5 = false;
                        }
                    } else if (g == 0) {
                        if (!contains) {
                            z4 = profileActivity.getNotificationsController().w(j3);
                            if (z4) {
                                L03 = oo6.L0(2131747459);
                            } else if (z16) {
                                str11 = oo6.L0(2131747483);
                                z5 = z4;
                            } else {
                                L03 = oo6.L0(2131747457);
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
                        str11 = oo6.L0(2131747459);
                    }
                    if (hashSet != null && !hashSet.isEmpty()) {
                        str11 = String.format(Locale.US, oo6.J0(hashSet.size(), "NotificationTopicExceptionsDesctription"), str11, Integer.valueOf(hashSet.size()));
                    }
                    String str16 = str11;
                    b48Var.setAnimationsEnabled(profileActivity.A5);
                    b48Var.b(oo6.L0(2131747489), str16, 0, z5, 0, false, profileActivity.o4 >= 0, false);
                    break;
                }
                break;
            case 7:
                view.setTag(Integer.valueOf(i));
                break;
            case 8:
                xde xdeVar = (xde) view;
                try {
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = profileActivity.c5;
                    chatParticipant = !isEmpty ? (TLRPC.ChatParticipant) arrayList5.get(((Integer) arrayList.get(i - profileActivity.F4)).intValue()) : (TLRPC.ChatParticipant) arrayList5.get(i - profileActivity.F4);
                } catch (Exception e) {
                    lk4.f(e);
                }
                if (chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str17 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = oo6.L0(2131752356);
                            }
                            z9 = false;
                            z10 = true;
                            z11 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = oo6.L0(2131752457);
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
                                str18 = oo6.L0(2131752356);
                            }
                            str9 = str18;
                            z6 = false;
                            z7 = true;
                            z8 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = oo6.L0(2131752457);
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
                    TLRPC.User b25 = profileActivity.getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                    xdeVar.a(str9, z7, z8, nee.D(b25) && xg2.h(profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1))), new g56(this, b25, str9, z7, z8, z6, (byte) 1));
                    xdeVar.e(b25, i != profileActivity.G4 + (-1));
                    break;
                }
                break;
            case 12:
                view.requestLayout();
                break;
            case 15:
                wta wtaVar = (wta) view;
                if (i == profileActivity.g3) {
                    wtaVar.setType(1);
                    break;
                } else if (i == profileActivity.e3) {
                    wtaVar.setType(0);
                    break;
                } else if (i == profileActivity.c3) {
                    wtaVar.setType(2);
                    break;
                }
                break;
            case 17:
                ((ond) view).setText(oo6.L0(2131753109));
                break;
            case 20:
                ((cnd) view).f(oo6.L0(2131747489), !profileActivity.getMessagesController().s2(profileActivity.a(), profileActivity.j1), false);
                break;
            case 21:
                cb9 cb9Var = (cb9) view;
                TLRPC.UserFull userFull5 = profileActivity.z2;
                cb9Var.a(userFull5 != null ? userFull5.business_location : null, profileActivity.Q3 < 0 && !profileActivity.v1);
                break;
            case 22:
                xa9 xa9Var = (xa9) view;
                xa9Var.setOnTimezoneSwitchClick(new p79(this, (byte) 2));
                TLRPC.UserFull userFull6 = profileActivity.z2;
                xa9Var.a(userFull6 != null ? userFull6.business_work_hours : null, profileActivity.Z4, profileActivity.a5, (profileActivity.Q3 < 0 && !profileActivity.v1) || profileActivity.T3 >= 0);
                break;
            case 23:
                c99 c99Var = (c99) view;
                TLRPC.Chat O03 = profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.z2.personal_channel_id));
                b99 b99Var = profileActivity.A2;
                c99Var.a(b99Var != null ? b99Var.d : null, O03);
                break;
            case 26:
                ond ondVar = (ond) view;
                ondVar.setLinkTextRippleColor(null);
                int i30 = profileActivity.V3;
                if (i != i30 || profileActivity.p4 < 0) {
                    if (i == profileActivity.t4) {
                        ondVar.setFixedSize(0);
                        ondVar.setText(oo6.L0(2131754260));
                        break;
                    } else if (i == i30) {
                        profileActivity.getMessagesController().f2(profileActivity.a());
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
                        TLRPC.User b26 = (peerSettings == null || peerSettings.bot_inviter_id == 0) ? null : profileActivity.getMessagesController().b2(Long.valueOf(peerSettings.bot_inviter_id));
                        TLRPC.User b27 = (peerSettings == null || peerSettings.bot_owner_id == 0) ? null : profileActivity.getMessagesController().b2(Long.valueOf(peerSettings.bot_owner_id));
                        if (profileActivity.o4 >= 0 || botVerification != null || valueOf != null || b26 != null || b27 != null) {
                            ondVar.setFixedSize(0);
                            TLRPC.User b28 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                            boolean z17 = b28 != null && b28.bot && b28.bot_can_edit;
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                            if (profileActivity.o4 >= 0) {
                                spannableStringBuilder4.append(an.U2(oo6.L0(z17 ? 2131746269 : 2131746271), new hj8((byte) 4, (Object) this, z17)));
                                if (botVerification != null || valueOf != null) {
                                    spannableStringBuilder4.append("\n\n\n");
                                }
                            }
                            if (botVerification != null) {
                                spannableStringBuilder4.append("x");
                                spannableStringBuilder4.setSpan(new ao(botVerification.icon, ondVar.getTextView().getPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                spannableStringBuilder4.append(" ");
                                SpannableString spannableString2 = new SpannableString(hh7.i0(botVerification.description, false));
                                try {
                                    an.c(spannableString2, 1, false, false);
                                    for (URLSpan uRLSpan : (URLSpan[]) spannableString2.getSpans(0, spannableString2.length(), URLSpan.class)) {
                                        int spanStart = spannableString2.getSpanStart(uRLSpan);
                                        int spanEnd = spannableString2.getSpanEnd(uRLSpan);
                                        String url = uRLSpan.getURL();
                                        spannableString2.removeSpan(uRLSpan);
                                        spannableString2.setSpan(new t79(this, url, url), spanStart, spanEnd, 33);
                                    }
                                } catch (Exception e2) {
                                    lk4.f(e2);
                                }
                                spannableStringBuilder4.append((CharSequence) spannableString2);
                            } else if (valueOf != null && (b2 = profileActivity.getMessagesController().b2(valueOf)) != null) {
                                int length = spannableStringBuilder4.length();
                                spannableStringBuilder4.append("</>");
                                spannableStringBuilder4.setSpan(new gr2(R.drawable.managed_bot), length, spannableStringBuilder4.length(), 33);
                                spannableStringBuilder4.append(" ");
                                spannableStringBuilder4.append(an.R2(oo6.Z(2131746273, nee.p(b2)), fqd.Rc, profileActivity.D0, new s39(this, valueOf, (byte) 15), false));
                            }
                            if (b26 != null || b27 != null) {
                                if (spannableStringBuilder4.length() > 0) {
                                    spannableStringBuilder4.append("\n\n");
                                }
                                if (b26 != null) {
                                    final long j4 = b26.id;
                                    spannableStringBuilder4.append(an.R2(oo6.Z(2131746276, nee.r(b26)), fqd.Rc, profileActivity.D0, new Runnable(this) { // from class: r79
                                        public final /* synthetic */ c89 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            long j5 = j4;
                                            c89 c89Var = this.b;
                                            switch (b4) {
                                                case 0:
                                                    c89Var.e.presentFragment(ProfileActivity.m3(j5));
                                                    break;
                                                default:
                                                    c89Var.e.presentFragment(ProfileActivity.m3(j5));
                                                    break;
                                            }
                                        }
                                    }, false));
                                }
                                if (b27 != null) {
                                    if (b26 != null) {
                                        spannableStringBuilder4.append("\n");
                                    }
                                    final long j5 = b27.id;
                                    final byte b4 = 1;
                                    spannableStringBuilder4.append(an.R2(oo6.Z(2131746277, nee.r(b27)), fqd.Rc, profileActivity.D0, new Runnable(this) { // from class: r79
                                        public final /* synthetic */ c89 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b4;
                                            long j52 = j5;
                                            c89 c89Var = this.b;
                                            switch (b42) {
                                                case 0:
                                                    c89Var.e.presentFragment(ProfileActivity.m3(j52));
                                                    break;
                                                default:
                                                    c89Var.e.presentFragment(ProfileActivity.m3(j52));
                                                    break;
                                            }
                                        }
                                    }, false));
                                }
                            }
                            ondVar.setLinkTextRippleColor(Integer.valueOf(fqd.q1(0.2f, profileActivity.getThemedColor(fqd.v6))));
                            ondVar.setText(spannableStringBuilder4);
                            break;
                        } else {
                            ondVar.setFixedSize(14);
                            ondVar.setText(null);
                            break;
                        }
                    } else if (i == profileActivity.X3) {
                        TLRPC.User b29 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                        if (b29 == null || !b29.bot || !b29.bot_can_edit) {
                            ondVar.setFixedSize(0);
                            String r = nee.r(b29);
                            TLRPC.UserFull userFull9 = profileActivity.z2;
                            ondVar.setText(oo6.Z(2131746279, r, fc.R0((userFull9 == null || (starrefprogram = userFull9.starref_program) == null) ? 0 : starrefprogram.commission_permille)));
                            break;
                        } else {
                            ondVar.setFixedSize(0);
                            String r2 = nee.r(b29);
                            TLRPC.UserFull userFull10 = profileActivity.z2;
                            ondVar.setText(oo6.Z(2131746278, r2, fc.R0((userFull10 == null || (starrefprogram2 = userFull10.starref_program) == null) ? 0 : starrefprogram2.commission_permille)));
                            break;
                        }
                    }
                } else {
                    ondVar.setFixedSize(0);
                    ondVar.setText(oo6.L0(2131754261));
                    break;
                }
                break;
            case 27:
                cc ccVar = (cc) view;
                ccVar.a(profileActivity.getThemedColor(fqd.dk), R.drawable.filled_affiliate, oo6.L0(2131746280), null);
                TLRPC.UserFull userFull11 = profileActivity.z2;
                if (userFull11 != null && (starrefprogram3 = userFull11.starref_program) != null) {
                    str12 = fc.R0(starrefprogram3.commission_permille);
                }
                ccVar.setPercent(str12);
                break;
            case 32:
                TextView textView = (TextView) view;
                textView.setPadding(an.M(16.0f), an.M(10.0f), an.M(16.0f), an.M(10.0f));
                if (i == profileActivity.u4) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("⚠️");
                    gr2 gr2Var = new gr2(R.drawable.round_warn);
                    gr2Var.d(an.M(1.0f));
                    gr2Var.y = fqd.u0(fqd.fk, profileActivity.D0);
                    profileActivity.m7 = gr2Var;
                    spannableStringBuilder5.setSpan(gr2Var, 0, spannableStringBuilder5.length(), 33);
                    spannableStringBuilder5.append((CharSequence) " ");
                    spannableStringBuilder5.append((CharSequence) oo6.Z(2131746185, nee.l(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)))));
                    textView.setText(spannableStringBuilder5);
                    break;
                }
                break;
            case 33:
                ks2 ks2Var = (ks2) view;
                if (profileActivity.I2 != null) {
                    i19 = ((e) profileActivity).currentAccount;
                    ks2Var.a(i19, profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.I2.linked_community_id)));
                    break;
                } else if (profileActivity.h1 != 0 && (b22 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1))) != null) {
                    i18 = ((e) profileActivity).currentAccount;
                    ks2Var.a(i18, profileActivity.getMessagesController().O0(Long.valueOf(b22.linked_community_id)));
                    break;
                }
                break;
            case 35:
                qc E0 = profileActivity.getMessagesController().E0();
                int i31 = i - profileActivity.q4;
                TL_agent.settings settingsVar = E0.d;
                if (settingsVar != null && i31 >= 0 && i31 < settingsVar.keys.size()) {
                    String str19 = E0.d.keys.get(i31).provider;
                    ((hd) view).a(E0.d(str19), str19, true, TextUtils.equals(str19, E0.d.active_provider), false, true);
                    break;
                }
                break;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View mr5Var;
        View y79Var;
        View view;
        int i2;
        byte b = 0;
        Context context = this.c;
        ProfileActivity profileActivity = this.e;
        switch (i) {
            case 1:
                mr5Var = new mr5(this.c, fqd.F6, 18, 7, false, profileActivity.D0);
                break;
            case 2:
            case 19:
            case q28.S /* 30 */:
                v79 v79Var = new v79(18, profileActivity.D0, this.c, i == 30, i == 19);
                v79Var.setContentDescriptionValueFirst(true);
                mr5Var = v79Var;
                break;
            case 3:
                w79 w79Var = new w79(this, context, profileActivity, profileActivity.D0);
                profileActivity.x6 = w79Var;
                view = w79Var;
                mr5Var = view;
                break;
            case 4:
                view = new yc2(this, context, profileActivity.D0);
                mr5Var = view;
                break;
            case 5:
                View wv3Var = new wv3(context, profileActivity.D0);
                wv3Var.setPadding(an.M(20.0f), an.M(4.0f), 0, 0);
                mr5Var = wv3Var;
                break;
            case 6:
                mr5Var = new x79(18, 70, profileActivity.D0, context, false);
                break;
            case 7:
                mr5Var = new iua(context, (dd9) null);
                break;
            case 8:
                mr5Var = new xde(profileActivity.H4 == -1 ? 9 : 6, 0, profileActivity.D0, this.c, true, false);
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                ond ondVar = new ond(10, profileActivity.D0, context);
                ondVar.getTextView().setGravity(1);
                hrd.X(ondVar.getTextView(), fqd.u6, profileActivity.D0);
                ondVar.getTextView().setMovementMethod(null);
                ondVar.setText(an.E0());
                ondVar.getTextView().setPadding(0, an.M(14.0f), 0, an.M(14.0f));
                mr5Var = ondVar;
                break;
            case 11:
            case 31:
                y79Var = new y79(context, an.M(i == 31 ? 12.0f : 6.0f));
                y79Var.setTag(-33024);
                mr5Var = y79Var;
                break;
            case 12:
                y79Var = new z79(this, context);
                y79Var.setBackground(new ColorDrawable(0));
                y79Var.setTag(-33024);
                mr5Var = y79Var;
                break;
            case 13:
                if (profileActivity.R.getParent() != null) {
                    ((ViewGroup) profileActivity.R.getParent()).removeView(profileActivity.R);
                }
                View view2 = profileActivity.R;
                view2.setTag(-33024);
                mr5Var = view2;
                break;
            case 15:
                view = new b89(this, context, profileActivity.D0);
                mr5Var = view;
                break;
            case 17:
                mr5Var = new ond(context, profileActivity.D0);
                break;
            case 18:
            case 24:
                mr5Var = new pb9(i == 18 ? (byte) 0 : (byte) 1, profileActivity.D0, context);
                break;
            case 20:
                mr5Var = new cnd(18, profileActivity.D0, context, false);
                break;
            case 21:
                mr5Var = new cb9(context, profileActivity.D0);
                break;
            case 22:
                mr5Var = new a89(context, profileActivity.D0);
                break;
            case 23:
                mr5Var = new s79(profileActivity);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                y71 y71Var = new y71(profileActivity.D0, context, true);
                y71Var.f();
                y71Var.i(oo6.M0(2131746272, null), false, true);
                y71Var.setOnClickListener(new p79(this, r6));
                frameLayout.addView(y71Var, hyg.d(-1, 48.0f, q28.D1, 18.0f, 14.0f, 18.0f, 14.0f));
                view = frameLayout;
                mr5Var = view;
                break;
            case 26:
                mr5Var = new ond(context, profileActivity.D0);
                break;
            case 27:
                mr5Var = new cc(context, profileActivity.D0);
                break;
            case 28:
                View fa2Var = new fa2(context, (byte) 21);
                fa2Var.setTag(-33024);
                mr5Var = fa2Var;
                break;
            case 32:
                mr5Var = new p89(profileActivity, context);
                break;
            case 33:
                mr5Var = new ks2(context, profileActivity.D0);
                break;
            case 34:
                FrameLayout frameLayout2 = new FrameLayout(context);
                y71 y71Var2 = new y71(profileActivity.D0, context, true);
                y71Var2.f();
                y71Var2.i(oo6.M0(2131754290, null), false, true);
                y71Var2.setOnClickListener(new p79(this, b));
                frameLayout2.addView(y71Var2, hyg.d(-1, 48.0f, q28.D1, 18.0f, 10.0f, 18.0f, 10.0f));
                view = frameLayout2;
                mr5Var = view;
                break;
            case 35:
                i2 = ((e) profileActivity).currentAccount;
                mr5Var = new hd(i2, profileActivity.D0, context);
                break;
        }
        if (i != 13) {
            mr5Var.setLayoutParams(new co9(-1, -2));
        }
        return new zm9(mr5Var);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        View view = qo9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.R) {
            profileActivity.T = true;
        }
        if (view instanceof ind) {
            ((ind) view).a.setLoading(profileActivity.x5);
            ((ind) view).b.setLoading(profileActivity.x5);
        }
    }

    @Override // un9
    public final void z(qo9 qo9Var) {
        View view = qo9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.R) {
            profileActivity.T = false;
        }
    }
}

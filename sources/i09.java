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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i09 extends jf9 {
    public final Context c;
    public final HashMap d = new HashMap();
    public final /* synthetic */ ProfileActivity e;

    public i09(ProfileActivity profileActivity, Context context) {
        this.e = profileActivity;
        this.c = context;
    }

    @Override // of9
    public final void A(kg9 kg9Var) {
        int b = kg9Var.b();
        ProfileActivity profileActivity = this.e;
        if (b == profileActivity.S2) {
            profileActivity.Q2 = null;
        }
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        ProfileActivity profileActivity = this.e;
        if (profileActivity.j3 != -1) {
            int b = kg9Var.b();
            if (b != profileActivity.j3 && b != profileActivity.X2 && b != profileActivity.l3 && b != profileActivity.k3 && b != profileActivity.Z2 && b != profileActivity.a3 && b != profileActivity.D3 && b != profileActivity.m3 && b != profileActivity.n3 && b != profileActivity.u3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.q3 && b != profileActivity.v3 && b != profileActivity.w3 && b != profileActivity.z3 && b != profileActivity.A3 && b != profileActivity.B3 && b != profileActivity.C3 && b != profileActivity.S2 && b != profileActivity.g4 && b != profileActivity.i4 && b != profileActivity.m4 && b != profileActivity.l4 && b != profileActivity.p3 && b != profileActivity.Y2 && b != profileActivity.U2 && b != profileActivity.j4 && b != profileActivity.k4 && b != profileActivity.w4) {
                return false;
            }
        } else {
            View view = kg9Var.a;
            if (view instanceof y5f) {
                Object currentObject = ((y5f) view).getCurrentObject();
                if ((currentObject instanceof qzc) && n6f.D((qzc) currentObject)) {
                    return false;
                }
            }
            int i = kg9Var.f;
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
                if (!((g1d) arrayList2.get(i)).active || (str != null && str.equals(((g1d) arrayList2.get(i)).username))) {
                    arrayList2.remove(i);
                    i--;
                }
                i++;
            }
            if (arrayList2.size() > 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    g1d g1dVar = (g1d) arrayList2.get(i2);
                    SpannableString spannableString = new SpannableString(h50.i("@", g1dVar.username));
                    HashMap hashMap = this.d;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(g1dVar);
                    if (clickableSpan == null) {
                        a09 a09Var = new a09(this, g1dVar, g1dVar.username);
                        hashMap.put(g1dVar, a09Var);
                        clickableSpan = a09Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new at4(aje.Rc, this.e.D0), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = ki6.M0(2131743117, null);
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

    @Override // of9
    public final int b() {
        return this.e.R2;
    }

    @Override // of9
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
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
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
        g1d g1dVar;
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
        kqc kqcVar;
        kqc kqcVar2;
        orb orbVar;
        qzc b2;
        kqc kqcVar3;
        qzc b22;
        int i18;
        int i19;
        ProfileActivity profileActivity = this.e;
        ArrayList arrayList = profileActivity.d5;
        HashSet hashSet = profileActivity.w5;
        int i20 = kg9Var.f;
        View view = kg9Var.a;
        String str10 = "";
        String str11 = null;
        r11 = null;
        String str12 = null;
        TLRPC.ChatParticipant chatParticipant = null;
        final byte b3 = 0;
        switch (i20) {
            case 1:
                zl5 zl5Var = (zl5) view;
                if (i == profileActivity.H3) {
                    if (!pe2.T(profileActivity.I2) || profileActivity.I2.megagroup || profileActivity.O3 == -1) {
                        zl5Var.setText(ki6.L0(2131748839));
                    } else {
                        zl5Var.setText(ki6.L0(2131745790));
                    }
                } else if (i == profileActivity.E4) {
                    zl5Var.setText(ki6.L0(2131752308));
                } else if (i == profileActivity.i3) {
                    zl5Var.setText(ki6.L0(2131745545));
                } else if (i == profileActivity.W2) {
                    zl5Var.setText(ki6.L0(2131754705));
                } else if (i == profileActivity.t3) {
                    zl5Var.setText(ki6.L0(2131745035));
                } else if (i == profileActivity.y3) {
                    zl5Var.setText(ki6.L0(2131745042));
                } else if (i == profileActivity.y4) {
                    zl5Var.setText(ki6.L0(2131752951));
                }
                int themedColor = profileActivity.getThemedColor(aje.F6);
                RectF rectF = ProfileActivity.o7;
                zl5Var.setTextColor(themedColor);
                break;
            case 2:
            case 19:
            case yv7.S /* 30 */:
                dge dgeVar = (dge) view;
                if (i == profileActivity.Y2) {
                    rzc c2 = profileActivity.getMessagesController().c2(profileActivity.h1);
                    if (c2 != null && c2.birthday != null) {
                        boolean e = ml0.e(c2);
                        gqb gqbVar = c2.birthday;
                        boolean z12 = (gqbVar.flags & 1) != 0;
                        int years = z12 ? Period.between(LocalDate.of(gqbVar.year, gqbVar.month, gqbVar.day), LocalDate.now()).getYears() : -1;
                        String l0 = UserInfoActivity.l0(c2.birthday);
                        dgeVar.c(nz3.q(z12 ? ki6.G(years, e ? "ProfileBirthdayTodayValueYear" : "ProfileBirthdayValueYear", l0) : ki6.Z(e ? 2131746287 : 2131746284, l0), dgeVar.a, new wz8(this, kg9Var, i, b3)), ki6.L0(e ? 2131746288 : 2131746290), (!profileActivity.t1 && profileActivity.S3 == -1 && profileActivity.T3 == -1) ? false : true);
                        if (!profileActivity.v1 && e && !profileActivity.getMessagesController().U3()) {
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
                        qzc b23 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                        if (b23 != null) {
                            if (!TextUtils.isEmpty(profileActivity.r5)) {
                                L02 = emb.l(new StringBuilder("+"), profileActivity.r5, sf8.g());
                                str8 = profileActivity.r5;
                            } else if (!TextUtils.isEmpty(b23.phone)) {
                                String l = emb.l(new StringBuilder("+"), b23.phone, sf8.g());
                                str8 = b23.phone;
                                L02 = l;
                            }
                            boolean z13 = str8 == null && str8.matches("888\\d{8}");
                            profileActivity.p5 = z13;
                            dgeVar.c(L02, ki6.L0(!z13 ? 2131754204 : 2131746856), false);
                        }
                        L02 = ki6.L0(2131746859);
                        str8 = null;
                        if (str8 == null) {
                        }
                        profileActivity.p5 = z13;
                        dgeVar.c(L02, ki6.L0(!z13 ? 2131754204 : 2131746856), false);
                    } else if (i == profileActivity.L3) {
                        rzc c22 = profileActivity.getMessagesController().c2(profileActivity.h1);
                        if (c22 != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = c22.note;
                            i4 = ((e) profileActivity).currentAccount;
                            if (b6f.h(i4).p()) {
                                i0 = xa7.i0(tL_textWithEntities, false);
                                if (!(i0 instanceof SpannableStringBuilder)) {
                                    i0 = new SpannableStringBuilder(i0);
                                }
                                nm.c((SpannableStringBuilder) i0, 1, false, false);
                            } else {
                                i0 = xa7.i0(xa7.M5(tL_textWithEntities), false);
                            }
                            dgeVar.d(i0, ki6.L0(2131746214), ki6.L0(2131746213));
                        }
                    } else if (i == profileActivity.P3) {
                        ArrayList arrayList2 = new ArrayList();
                        if (profileActivity.h1 != 0) {
                            qzc b24 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                            if (b24 != null) {
                                arrayList2.addAll(b24.usernames);
                                if (!TextUtils.isEmpty(b24.username)) {
                                    g1dVar = fj3.b(b24.username, arrayList2);
                                    str5 = b24.username;
                                    ArrayList arrayList3 = b24 != null ? new ArrayList() : new ArrayList(b24.usernames);
                                    if (TextUtils.isEmpty(str5)) {
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < arrayList3.size()) {
                                                g1d g1dVar2 = (g1d) arrayList3.get(i21);
                                                if (g1dVar2 == null || !g1dVar2.active || TextUtils.isEmpty(g1dVar2.username)) {
                                                    i21++;
                                                } else {
                                                    str5 = g1dVar2.username;
                                                    g1dVar = g1dVar2;
                                                }
                                            }
                                        }
                                    }
                                    String L04 = ki6.L0(2131743123);
                                    if (str5 == null) {
                                        String concat = "@".concat(str5);
                                        if (g1dVar == null || g1dVar.editable) {
                                            str7 = concat;
                                        } else {
                                            SpannableString spannableString = new SpannableString(concat);
                                            HashMap hashMap = this.d;
                                            ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(g1dVar);
                                            if (clickableSpan == null) {
                                                a09 a09Var = new a09(this, g1dVar, g1dVar.username);
                                                hashMap.put(g1dVar, a09Var);
                                                clickableSpan = a09Var;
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
                            g1dVar = null;
                            str5 = null;
                            if (b24 != null) {
                            }
                            if (TextUtils.isEmpty(str5)) {
                            }
                            String L042 = ki6.L0(2131743123);
                            if (str5 == null) {
                            }
                            z = !profileActivity.v1;
                            ArrayList arrayList42 = arrayList3;
                            str3 = str7;
                            arrayList2 = arrayList42;
                            str4 = L042;
                        } else if (profileActivity.I2 != null) {
                            tub O0 = profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1));
                            String K = pe2.K(O0, false);
                            if (O0 != null) {
                                arrayList2.addAll(O0.usernames);
                            }
                            if (pe2.t0(O0)) {
                                z2 = !profileActivity.v1;
                                StringBuilder sb = new StringBuilder();
                                vs8.A(profileActivity.getMessagesController().S2, "/", K, sb);
                                String str13 = str10;
                                if (profileActivity.j1 != 0) {
                                    str13 = "/" + profileActivity.j1;
                                }
                                sb.append(str13);
                                str6 = sb.toString();
                                str4 = ki6.L0(2131748791);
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
                                str4 = ki6.L0(2131748787);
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
                        dgeVar.c(str3, E(str5, arrayList2, str4), profileActivity.J3 == -1 && !(!profileActivity.t1 && profileActivity.S3 == -1 && profileActivity.T3 == -1) && profileActivity.Y2 < 0);
                    } else if (i == profileActivity.M3) {
                        vub vubVar = profileActivity.y2;
                        if (vubVar != null) {
                            iub iubVar = vubVar.location;
                            if (iubVar instanceof jub) {
                                dgeVar.c(((jub) iubVar).address, ki6.L0(2131753914), false);
                            }
                        }
                    } else if (i == profileActivity.X2) {
                        i3 = ((e) profileActivity).currentAccount;
                        qzc f = b6f.h(i3).f();
                        dgeVar.c((f == null || (str2 = f.phone) == null || str2.length() == 0) ? ki6.L0(2131747397) : emb.l(new StringBuilder("+"), f.phone, sf8.g()), ki6.L0(2131743709), true);
                        dgeVar.setContentDescriptionValueFirst(false);
                    } else if (i == profileActivity.Z2) {
                        i2 = ((e) profileActivity).currentAccount;
                        qzc f2 = b6f.h(i2).f();
                        String L05 = ki6.L0(2131743123);
                        if (f2 == null || f2.usernames.size() <= 0) {
                            String p = n6f.p(f2);
                            if (f2 == null || TextUtils.isEmpty(p)) {
                                L0 = ki6.L0(2131743110);
                                charSequence = L05;
                            } else {
                                L0 = h50.i("@", p);
                                charSequence = L05;
                            }
                        } else {
                            int i22 = 0;
                            while (true) {
                                if (i22 < f2.usernames.size()) {
                                    g1d g1dVar3 = f2.usernames.get(i22);
                                    if (g1dVar3 == null || !g1dVar3.active || TextUtils.isEmpty(g1dVar3.username)) {
                                        i22++;
                                    } else {
                                        str = g1dVar3.username;
                                    }
                                } else {
                                    str = null;
                                }
                            }
                            if (str == null) {
                                str = f2.username;
                            }
                            L0 = (str == null || TextUtils.isEmpty(str)) ? ki6.L0(2131743110) : "@".concat(str);
                            charSequence = E(str, f2.usernames, L05);
                        }
                        dgeVar.c(L0, charSequence, true);
                        dgeVar.setContentDescriptionValueFirst(true);
                    }
                    z = false;
                }
                if (b3 != 0) {
                    Drawable drawable = dgeVar.getContext().getDrawable(R.drawable.msg_input_gift);
                    int themedColor2 = profileActivity.getThemedColor(aje.P6);
                    RectF rectF2 = ProfileActivity.o7;
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    profileActivity.j7 = drawable;
                    if (n6f.c(profileActivity.z2)) {
                        dgeVar.setImage(null);
                        dgeVar.setImageClickListener(null);
                    } else {
                        dgeVar.b(drawable, ki6.L0(2131749369));
                        dgeVar.setImageClickListener(new rx8(profileActivity, (byte) 12));
                    }
                } else if (z) {
                    Drawable drawable2 = dgeVar.getContext().getDrawable(R.drawable.header_qr_24);
                    int themedColor3 = profileActivity.getThemedColor(aje.p8);
                    RectF rectF3 = ProfileActivity.o7;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
                    profileActivity.k7 = drawable2;
                    dgeVar.b(drawable2, ki6.L0(2131750352));
                    dgeVar.setImageClickListener(new rx8(profileActivity, (byte) 12));
                } else {
                    dgeVar.setImage(null);
                    dgeVar.setImageClickListener(null);
                }
                dgeVar.setTag(Integer.valueOf(i));
                dgeVar.a.setLoading(profileActivity.x5);
                dgeVar.b.setLoading(profileActivity.x5);
                break;
            case 3:
                s1 s1Var = (s1) view;
                if (i == profileActivity.N3) {
                    qzc qzcVar = profileActivity.z2.user;
                    if (qzcVar == null) {
                        qzcVar = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.z2.id));
                    }
                    s1Var.f(profileActivity.z2.about, ki6.L0(2131743214), profileActivity.v2 || !(qzcVar == null || !qzcVar.premium || profileActivity.z2.about == null));
                    break;
                } else if (i == profileActivity.O3) {
                    String str15 = profileActivity.y2.about;
                    while (str15.contains("\n\n\n")) {
                        str15 = str15.replace("\n\n\n", "\n\n");
                    }
                    s1Var.f(str15, ki6.L0(2131751382), pe2.T(profileActivity.I2) && !profileActivity.I2.megagroup);
                    break;
                } else if (i == profileActivity.a3) {
                    rzc rzcVar = profileActivity.z2;
                    if (rzcVar == null || !TextUtils.isEmpty(rzcVar.about)) {
                        rzc rzcVar2 = profileActivity.z2;
                        s1Var.f(rzcVar2 == null ? ki6.L0(2131748418) : rzcVar2.about, ki6.L0(2131743214), profileActivity.getUserConfig().p());
                        rzc rzcVar3 = profileActivity.z2;
                        profileActivity.D2 = rzcVar3 != null ? rzcVar3.about : null;
                    } else {
                        s1Var.f(ki6.L0(2131743214), ki6.L0(2131743213), false);
                        profileActivity.D2 = null;
                    }
                    s1Var.setMoreButtonDisabled(true);
                    break;
                }
                break;
            case 4:
            case 18:
            case 24:
                tfe tfeVar = (tfe) view;
                int i23 = aje.g6;
                int i24 = aje.A6;
                tfeVar.g(i23, i24);
                tfeVar.setTag(Integer.valueOf(i24));
                if (i == profileActivity.B4) {
                    int i25 = profileActivity.getMessagesController().c1(Integer.valueOf(fj3.h(profileActivity.l1))).ttl;
                    tfeVar.q(ki6.L0(2131748226), i25 == 0 ? ki6.L0(2131744917) : ki6.c0(i25), false, false);
                } else if (i == profileActivity.W4) {
                    tfeVar.k(ki6.L0(2131743360), false);
                    tfeVar.g(-1, aje.j7);
                } else if (i == profileActivity.C4) {
                    os5 os5Var = new os5();
                    TLRPC.EncryptedChat c1 = profileActivity.getMessagesController().c1(Integer.valueOf(fj3.h(profileActivity.l1)));
                    byte[] bArr = c1.key_hash;
                    os5Var.a = bArr;
                    if (bArr == null) {
                        byte[] bArr2 = c1.auth_key;
                        Typeface typeface = nm.a;
                        byte[] bArr3 = new byte[16];
                        System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                        os5Var.a = bArr3;
                        c1.key_hash = bArr3;
                    }
                    os5Var.invalidateSelf();
                    tfeVar.v(ki6.L0(2131751055), os5Var, false);
                    tfeVar.setValueImageAlignedToValue(true);
                } else if (i == profileActivity.X4) {
                    tfeVar.g(-1, aje.i6);
                    if (profileActivity.I2.megagroup) {
                        tfeVar.k(ki6.L0(2131746225), false);
                    } else {
                        tfeVar.k(ki6.L0(2131746226), false);
                    }
                } else if (i == profileActivity.I4) {
                    vub vubVar2 = profileActivity.y2;
                    tub tubVar = profileActivity.I2;
                    if (vubVar2 != null) {
                        if (!pe2.T(tubVar) || profileActivity.I2.megagroup) {
                            tfeVar.s(ki6.L0(2131752308), ki6.E(profileActivity.y2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.S4 + (-1));
                        } else {
                            tfeVar.s(ki6.L0(2131752214), ki6.E(profileActivity.y2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.S4 + (-1));
                        }
                    } else if (!pe2.T(tubVar) || profileActivity.I2.megagroup) {
                        tfeVar.o(R.drawable.msg_groups, ki6.L0(2131752308), i != profileActivity.S4 + (-1));
                    } else {
                        tfeVar.o(R.drawable.msg_groups, ki6.L0(2131752214), i != profileActivity.S4 + (-1));
                    }
                } else if (i == profileActivity.J4) {
                    if (profileActivity.y2 != null) {
                        tfeVar.s(ki6.L0(2131743885), String.format("%d", Integer.valueOf(profileActivity.y2.requests_pending)), R.drawable.msg_requests, i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.K4) {
                    if (profileActivity.y2 != null) {
                        tfeVar.s(ki6.L0(2131752454), String.format("%d", Integer.valueOf(profileActivity.y2.admins_count)), R.drawable.msg_admins, i != profileActivity.S4 - 1);
                    } else {
                        tfeVar.o(R.drawable.msg_admins, ki6.L0(2131752454), i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.L4) {
                    tfeVar.o(R.drawable.msg_customize, ki6.L0(2131752456), i != profileActivity.S4 - 1);
                } else if (i == profileActivity.O4) {
                    i15 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c = bv0.g(i15).c(-profileActivity.i1);
                    i16 = ((e) profileActivity).currentAccount;
                    long i26 = bv0.g(i16).i(-profileActivity.i1);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i26 > 0) {
                        double d = i26 / 1.0E9d;
                        if (d > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) nm.p0((int) d, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                        }
                    }
                    if (c.amount > 0) {
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append((CharSequence) " ");
                        }
                        spannableStringBuilder.append((CharSequence) "XTR ").append((CharSequence) s7b.Q0(c, 0.777f, ' '));
                    }
                    tfeVar.s(ki6.L0(2131752215), yk1.L(s7b.j1(false, spannableStringBuilder, 0.7f, null), tfeVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_feature_paid, true);
                } else if (i == profileActivity.s4) {
                    tfeVar.g(aje.p6, aje.o6);
                    tfeVar.o(R.drawable.ai_model_add, ki6.L0(2131754291), false);
                    tfeVar.y = 17;
                    tfeVar.s = 61;
                } else if (i == profileActivity.M4) {
                    i14 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c3 = bv0.g(i14).c(profileActivity.h1);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (c3.amount > 0) {
                        spannableStringBuilder2.append((CharSequence) "XTR ").append((CharSequence) s7b.Q0(c3, 0.777f, ' '));
                    }
                    tfeVar.s(ki6.L0(2131753066), yk1.L(s7b.j1(false, spannableStringBuilder2, 0.7f, null), tfeVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_premium_main, true);
                } else if (i == profileActivity.N4) {
                    i13 = ((e) profileActivity).currentAccount;
                    long i27 = bv0.g(i13).i(profileActivity.h1);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    if (i27 > 0) {
                        double d2 = i27 / 1.0E9d;
                        if (d2 > 1000.0d) {
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) nm.p0((int) d2, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols2 = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols2.setDecimalSeparator('.');
                            DecimalFormat decimalFormat2 = new DecimalFormat("#.##", decimalFormatSymbols2);
                            decimalFormat2.setMinimumFractionDigits(2);
                            decimalFormat2.setMaximumFractionDigits(3);
                            decimalFormat2.setGroupingUsed(false);
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) decimalFormat2.format(d2));
                        }
                    }
                    tfeVar.s(ki6.L0(2131753065), yk1.L(s7b.j1(false, spannableStringBuilder3, 0.7f, null), tfeVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.outline_gram_24, true);
                } else if (i == profileActivity.R4) {
                    if (profileActivity.y2 != null) {
                        String L06 = ki6.L0(2131752389);
                        vub vubVar3 = profileActivity.y2;
                        tfeVar.s(L06, String.format("%d", Integer.valueOf(Math.max(vubVar3.banned_count, vubVar3.kicked_count))), R.drawable.msg_user_remove, i != profileActivity.S4 - 1);
                    } else {
                        tfeVar.o(R.drawable.msg_user_remove, ki6.L0(2131752389), i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.H4) {
                    tfeVar.g(i23, i24);
                    int i28 = i + 1;
                    tfeVar.o(R.drawable.msg_contact_add, ki6.L0(2131754394), profileActivity.S4 == -1 || (i28 >= profileActivity.F4 && i28 < profileActivity.G4));
                } else if (i == profileActivity.Y3) {
                    tfeVar.k(ki6.L0(2131745155), true);
                } else if (i == profileActivity.d4) {
                    tfeVar.o(R.drawable.msg_contact_add, ki6.L0(2131754370), false);
                    tfeVar.g(i23, i24);
                } else if (i == profileActivity.a4) {
                    tfeVar.o(R.drawable.menu_reaction_delete_24, ki6.L0(2131751430), false);
                    tfeVar.g(aje.k7, aje.j7);
                } else if (i == profileActivity.b4) {
                    tub O02 = profileActivity.getMessagesController().O0(Long.valueOf(-profileActivity.o5));
                    if (O02 == null || !pe2.w(2, O02)) {
                        tfeVar.o(R.drawable.msg_report, ki6.L0(2131745773), false);
                    } else {
                        tfeVar.o(R.drawable.msg_block2, ki6.L0(2131745772), false);
                    }
                    tfeVar.g(aje.k7, aje.j7);
                } else if (i == profileActivity.Z3) {
                    tfeVar.k(ki6.L0(2131745748), false);
                    int i29 = aje.j7;
                    tfeVar.g(-1, i29);
                    tfeVar.g(-1, i29);
                } else if (i == profileActivity.k3) {
                    tfeVar.u(ki6.L0(2131748696), ki6.j0(), false, R.drawable.msg2_language, false);
                    tfeVar.setImageLeft(23);
                } else if (i == profileActivity.j3) {
                    tfeVar.o(R.drawable.msg2_notifications, ki6.L0(2131747487), true);
                } else if (i == profileActivity.l3) {
                    tfeVar.o(R.drawable.msg2_secret, ki6.L0(2131746337), true);
                } else if (i == profileActivity.m3) {
                    tfeVar.o(R.drawable.msg2_data, ki6.L0(2131751600), true);
                } else if (i == profileActivity.n3) {
                    tfeVar.o(R.drawable.msg2_discussion, ki6.L0(2131752134), true);
                } else if (i == profileActivity.o3) {
                    tfeVar.o(R.drawable.msg2_folder, ki6.L0(2131750614), true);
                } else if (i == profileActivity.q3) {
                    tfeVar.o(R.drawable.msg2_sticker, ki6.L0(2131744310), true);
                } else if (i == profileActivity.p3) {
                    tfeVar.o(R.drawable.msg2_battery, ki6.L0(2131746632), true);
                } else if (i == profileActivity.u3) {
                    tfeVar.o(R.drawable.msg2_ask_question, ki6.L0(2131753939), true);
                } else if (i == profileActivity.v3) {
                    tfeVar.o(R.drawable.msg2_help, ki6.L0(2131743691), true);
                } else if (i == profileActivity.w3) {
                    tfeVar.o(R.drawable.msg2_policy, ki6.L0(2131746349), false);
                } else if (i == profileActivity.z3) {
                    tfeVar.k(ki6.L0(2131751536), true);
                } else if (i == profileActivity.A3) {
                    tfeVar.k(ki6.L0(2131751537), true);
                } else if (i == profileActivity.B3) {
                    tfeVar.k(ki6.L0(2131751573), profileActivity.C3 != -1);
                } else if (i == profileActivity.C3) {
                    tfeVar.k("Switch Backend", false);
                } else if (i == profileActivity.r3) {
                    tfeVar.o(R.drawable.msg2_devices, ki6.L0(2131751378), true);
                } else if (i == profileActivity.S2) {
                    profileActivity.Z.L(86);
                    profileActivity.Z.H();
                    tfeVar.p(ki6.L0(2131745072), profileActivity.Z, false);
                    tfeVar.g(aje.p6, aje.o6);
                    tfeVar.getImageView().setPadding(0, 0, 0, nm.M(8.0f));
                    tfeVar.setImageLeft(12);
                    profileActivity.Q2 = tfeVar;
                } else if (i == profileActivity.e4) {
                    tfeVar.o(R.drawable.msg_contact_add, ki6.L0(2131753006), false);
                    tfeVar.g(aje.p6, aje.o6);
                } else if (i == profileActivity.g4) {
                    tfeVar.o(R.drawable.msg_groups_create, ki6.L0(2131754365), false);
                } else if (i == profileActivity.i4) {
                    tfeVar.p(ki6.L0(2131743680), new bn(nm.M(24.0f), nm.M(24.0f), pt8.d().f), true);
                    tfeVar.setImageLeft(23);
                } else if (i == profileActivity.j4) {
                    i12 = ((e) profileActivity).currentAccount;
                    o5b t = o5b.t(i12);
                    long j = t.m().amount;
                    String L07 = ki6.L0(2131748243);
                    CharSequence charSequence2 = str10;
                    if (t.e) {
                        charSequence2 = str10;
                        if (j > 0) {
                            charSequence2 = s7b.P0(t.m(), 0.85f, ' ');
                        }
                    }
                    tfeVar.t(L07, charSequence2, new bn(nm.M(24.0f), nm.M(24.0f), pt8.d().h), true);
                    tfeVar.setImageLeft(23);
                } else if (i == profileActivity.k4) {
                    i11 = ((e) profileActivity).currentAccount;
                    o5b I = o5b.I(i11);
                    long j2 = I.m().amount;
                    String L08 = ki6.L0(2131747934);
                    CharSequence charSequence3 = str10;
                    if (I.e) {
                        charSequence3 = str10;
                        if (j2 > 0) {
                            charSequence3 = s7b.P0(I.m(), 0.85f, ' ');
                        }
                    }
                    tfeVar.s(L08, charSequence3, R.drawable.settings_gram_24, true);
                    tfeVar.setImageLeft(23);
                } else if (i == profileActivity.l4) {
                    tfeVar.o(R.drawable.menu_shop, ki6.L0(2131743701), true);
                    tfeVar.setImageLeft(23);
                } else if (i == profileActivity.m4) {
                    tfeVar.o(R.drawable.menu_gift, ki6.L0(2131745195), false);
                    tfeVar.setImageLeft(23);
                } else {
                    i5 = profileActivity.botPermissionLocation;
                    if (i == i5) {
                        String L09 = ki6.L0(2131752952);
                        ps0 ps0Var = profileActivity.w2;
                        boolean z14 = ps0Var != null && ps0Var.f();
                        int themedColor4 = profileActivity.getThemedColor(aje.dk);
                        i10 = profileActivity.botPermissionBiometry;
                        tfeVar.m(L09, z14, R.drawable.filled_access_location, themedColor4, i10 != -1);
                    } else {
                        i6 = profileActivity.botPermissionBiometry;
                        if (i == i6) {
                            String L010 = ki6.L0(2131752954);
                            qq0 qq0Var = profileActivity.x2;
                            tfeVar.m(L010, qq0Var != null && qq0Var.e, R.drawable.filled_access_fingerprint, profileActivity.getThemedColor(aje.gk), false);
                        } else {
                            i7 = profileActivity.botPermissionEmojiStatus;
                            if (i == i7) {
                                String L011 = ki6.L0(2131752953);
                                rzc rzcVar4 = profileActivity.z2;
                                boolean z15 = rzcVar4 != null && rzcVar4.bot_can_manage_emoji_status;
                                int themedColor5 = profileActivity.getThemedColor(aje.bk);
                                i8 = profileActivity.botPermissionLocation;
                                if (i8 == -1) {
                                    i9 = profileActivity.botPermissionBiometry;
                                    if (i9 == -1) {
                                        z3 = false;
                                        tfeVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                                    }
                                }
                                z3 = true;
                                tfeVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                            }
                        }
                    }
                }
                cke.U(tfeVar.c, aje.C6, profileActivity.D0);
                break;
            case 6:
                kx7 kx7Var = (kx7) view;
                if (i == profileActivity.R3) {
                    i17 = ((e) profileActivity).currentAccount;
                    SharedPreferences A1 = gj7.A1(i17);
                    long j3 = profileActivity.l1;
                    if (j3 == 0) {
                        j3 = profileActivity.h1;
                        if (j3 == 0) {
                            j3 = -profileActivity.i1;
                        }
                    }
                    String p2 = xx7.p(j3, profileActivity.j1, false);
                    boolean z16 = A1.getBoolean("custom_" + p2, false);
                    boolean contains = A1.contains("notify2_" + p2);
                    int h = ss6.h("notify2_", p2, A1, 0);
                    int h2 = ss6.h("notifyuntil_", p2, A1, 0);
                    if (h == 3 && h2 != Integer.MAX_VALUE) {
                        int currentTime = h2 - profileActivity.getConnectionsManager().getCurrentTime();
                        if (currentTime <= 0) {
                            str11 = z16 ? ki6.L0(2131747483) : ki6.L0(2131747457);
                            z5 = true;
                        } else {
                            if (currentTime < 3600) {
                                str11 = ki6.Y(2131742211, "WillUnmuteIn", ki6.G(currentTime / 60, "Minutes", new Object[0]));
                            } else if (currentTime < 86400) {
                                str11 = ki6.Y(2131742211, "WillUnmuteIn", ki6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                            } else if (currentTime < 31536000) {
                                str11 = ki6.Y(2131742211, "WillUnmuteIn", ki6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                            }
                            z5 = false;
                        }
                    } else if (h == 0) {
                        if (!contains) {
                            z4 = profileActivity.getNotificationsController().w(j3);
                            if (z4) {
                                L03 = ki6.L0(2131747459);
                            } else if (z16) {
                                str11 = ki6.L0(2131747483);
                                z5 = z4;
                            } else {
                                L03 = ki6.L0(2131747457);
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
                        if (h != 1) {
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
                        str11 = ki6.L0(2131747459);
                    }
                    if (hashSet != null && !hashSet.isEmpty()) {
                        str11 = String.format(Locale.US, ki6.J0(hashSet.size(), "NotificationTopicExceptionsDesctription"), str11, Integer.valueOf(hashSet.size()));
                    }
                    String str16 = str11;
                    kx7Var.setAnimationsEnabled(profileActivity.A5);
                    kx7Var.b(ki6.L0(2131747489), str16, 0, z5, 0, false, profileActivity.o4 >= 0, false);
                    break;
                }
                break;
            case 7:
                view.setTag(Integer.valueOf(i));
                break;
            case 8:
                y5f y5fVar = (y5f) view;
                try {
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = profileActivity.c5;
                    chatParticipant = !isEmpty ? (TLRPC.ChatParticipant) arrayList5.get(((Integer) arrayList.get(i - profileActivity.F4)).intValue()) : (TLRPC.ChatParticipant) arrayList5.get(i - profileActivity.F4);
                } catch (Exception e2) {
                    tg4.f(e2);
                }
                if (chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str17 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = ki6.L0(2131752356);
                            }
                            z9 = false;
                            z10 = true;
                            z11 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = ki6.L0(2131752457);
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
                                str18 = ki6.L0(2131752356);
                            }
                            str9 = str18;
                            z6 = false;
                            z7 = true;
                            z8 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = ki6.L0(2131752457);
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
                    qzc b25 = profileActivity.getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                    y5fVar.a(str9, z7, z8, n6f.D(b25) && pe2.h(profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1))), new sz5(this, b25, str9, z7, z8, z6, (byte) 1));
                    y5fVar.d(b25, i != profileActivity.G4 + (-1));
                    break;
                }
                break;
            case 12:
                view.requestLayout();
                break;
            case 15:
                mka mkaVar = (mka) view;
                if (i == profileActivity.g3) {
                    mkaVar.setType(1);
                    break;
                } else if (i == profileActivity.e3) {
                    mkaVar.setType(0);
                    break;
                } else if (i == profileActivity.c3) {
                    mkaVar.setType(2);
                    break;
                }
                break;
            case 17:
                ((jge) view).setText(ki6.L0(2131753109));
                break;
            case 20:
                ((xfe) view).f(ki6.L0(2131747489), !profileActivity.getMessagesController().s2(profileActivity.a(), profileActivity.j1), false);
                break;
            case 21:
                g39 g39Var = (g39) view;
                rzc rzcVar5 = profileActivity.z2;
                g39Var.a(rzcVar5 != null ? rzcVar5.business_location : null, profileActivity.Q3 < 0 && !profileActivity.v1);
                break;
            case 22:
                b39 b39Var = (b39) view;
                b39Var.setOnTimezoneSwitchClick(new vz8(this, (byte) 2));
                rzc rzcVar6 = profileActivity.z2;
                b39Var.a(rzcVar6 != null ? rzcVar6.business_work_hours : null, profileActivity.Z4, profileActivity.a5, (profileActivity.Q3 < 0 && !profileActivity.v1) || profileActivity.T3 >= 0);
                break;
            case 23:
                h19 h19Var = (h19) view;
                tub O03 = profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.z2.personal_channel_id));
                g19 g19Var = profileActivity.A2;
                h19Var.a(O03, g19Var != null ? g19Var.d : null);
                break;
            case 26:
                jge jgeVar = (jge) view;
                jgeVar.setLinkTextRippleColor(null);
                int i30 = profileActivity.V3;
                if (i != i30 || profileActivity.p4 < 0) {
                    if (i == profileActivity.t4) {
                        jgeVar.setFixedSize(0);
                        jgeVar.setText(ki6.L0(2131754260));
                        break;
                    } else if (i == i30) {
                        profileActivity.getMessagesController().f2(profileActivity.a());
                        rzc rzcVar7 = profileActivity.z2;
                        if (rzcVar7 != null) {
                            orbVar = rzcVar7.bot_verification;
                        } else {
                            vub vubVar4 = profileActivity.y2;
                            orbVar = vubVar4 != null ? vubVar4.bot_verification : null;
                        }
                        Long valueOf = (rzcVar7 == null || !TLObject.hasFlag(rzcVar7.flags2, 33554432)) ? null : Long.valueOf(profileActivity.z2.bot_manager_id);
                        rzc rzcVar8 = profileActivity.z2;
                        kic kicVar = rzcVar8 != null ? rzcVar8.settings : null;
                        qzc b26 = (kicVar == null || kicVar.bot_inviter_id == 0) ? null : profileActivity.getMessagesController().b2(Long.valueOf(kicVar.bot_inviter_id));
                        qzc b27 = (kicVar == null || kicVar.bot_owner_id == 0) ? null : profileActivity.getMessagesController().b2(Long.valueOf(kicVar.bot_owner_id));
                        if (profileActivity.o4 >= 0 || orbVar != null || valueOf != null || b26 != null || b27 != null) {
                            jgeVar.setFixedSize(0);
                            qzc b28 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                            boolean z17 = b28 != null && b28.bot && b28.bot_can_edit;
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                            if (profileActivity.o4 >= 0) {
                                spannableStringBuilder4.append(nm.U2(ki6.L0(z17 ? 2131746269 : 2131746271), new dc8((Object) this, z17, (byte) 4)));
                                if (orbVar != null || valueOf != null) {
                                    spannableStringBuilder4.append("\n\n\n");
                                }
                            }
                            if (orbVar != null) {
                                spannableStringBuilder4.append("x");
                                spannableStringBuilder4.setSpan(new nn(orbVar.icon, jgeVar.getTextView().getPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                spannableStringBuilder4.append(" ");
                                SpannableString spannableString2 = new SpannableString(xa7.i0(orbVar.description, false));
                                try {
                                    nm.c(spannableString2, 1, false, false);
                                    for (URLSpan uRLSpan : (URLSpan[]) spannableString2.getSpans(0, spannableString2.length(), URLSpan.class)) {
                                        int spanStart = spannableString2.getSpanStart(uRLSpan);
                                        int spanEnd = spannableString2.getSpanEnd(uRLSpan);
                                        String url = uRLSpan.getURL();
                                        spannableString2.removeSpan(uRLSpan);
                                        spannableString2.setSpan(new zz8(this, url, url), spanStart, spanEnd, 33);
                                    }
                                } catch (Exception e3) {
                                    tg4.f(e3);
                                }
                                spannableStringBuilder4.append((CharSequence) spannableString2);
                            } else if (valueOf != null && (b2 = profileActivity.getMessagesController().b2(valueOf)) != null) {
                                int length = spannableStringBuilder4.length();
                                spannableStringBuilder4.append("</>");
                                spannableStringBuilder4.setSpan(new so2(R.drawable.managed_bot), length, spannableStringBuilder4.length(), 33);
                                spannableStringBuilder4.append(" ");
                                spannableStringBuilder4.append(nm.R2(ki6.Z(2131746273, n6f.p(b2)), aje.Rc, profileActivity.D0, new fw8(this, valueOf, (byte) 15), false));
                            }
                            if (b26 != null || b27 != null) {
                                if (spannableStringBuilder4.length() > 0) {
                                    spannableStringBuilder4.append("\n\n");
                                }
                                if (b26 != null) {
                                    final long j4 = b26.id;
                                    spannableStringBuilder4.append(nm.R2(ki6.Z(2131746276, n6f.r(b26)), aje.Rc, profileActivity.D0, new Runnable(this) { // from class: xz8
                                        public final /* synthetic */ i09 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            long j5 = j4;
                                            i09 i09Var = this.b;
                                            switch (b4) {
                                                case 0:
                                                    i09Var.e.presentFragment(ProfileActivity.m3(j5));
                                                    break;
                                                default:
                                                    i09Var.e.presentFragment(ProfileActivity.m3(j5));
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
                                    spannableStringBuilder4.append(nm.R2(ki6.Z(2131746277, n6f.r(b27)), aje.Rc, profileActivity.D0, new Runnable(this) { // from class: xz8
                                        public final /* synthetic */ i09 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b4;
                                            long j52 = j5;
                                            i09 i09Var = this.b;
                                            switch (b42) {
                                                case 0:
                                                    i09Var.e.presentFragment(ProfileActivity.m3(j52));
                                                    break;
                                                default:
                                                    i09Var.e.presentFragment(ProfileActivity.m3(j52));
                                                    break;
                                            }
                                        }
                                    }, false));
                                }
                            }
                            jgeVar.setLinkTextRippleColor(Integer.valueOf(aje.q1(0.2f, profileActivity.getThemedColor(aje.v6))));
                            jgeVar.setText(spannableStringBuilder4);
                            break;
                        } else {
                            jgeVar.setFixedSize(14);
                            jgeVar.setText(null);
                            break;
                        }
                    } else if (i == profileActivity.X3) {
                        qzc b29 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                        if (b29 == null || !b29.bot || !b29.bot_can_edit) {
                            jgeVar.setFixedSize(0);
                            String r = n6f.r(b29);
                            rzc rzcVar9 = profileActivity.z2;
                            jgeVar.setText(ki6.Z(2131746279, r, dc.R0((rzcVar9 == null || (kqcVar = rzcVar9.starref_program) == null) ? 0 : kqcVar.commission_permille)));
                            break;
                        } else {
                            jgeVar.setFixedSize(0);
                            String r2 = n6f.r(b29);
                            rzc rzcVar10 = profileActivity.z2;
                            jgeVar.setText(ki6.Z(2131746278, r2, dc.R0((rzcVar10 == null || (kqcVar2 = rzcVar10.starref_program) == null) ? 0 : kqcVar2.commission_permille)));
                            break;
                        }
                    }
                } else {
                    jgeVar.setFixedSize(0);
                    jgeVar.setText(ki6.L0(2131754261));
                    break;
                }
                break;
            case 27:
                ac acVar = (ac) view;
                acVar.a(profileActivity.getThemedColor(aje.dk), R.drawable.filled_affiliate, ki6.L0(2131746280), null);
                rzc rzcVar11 = profileActivity.z2;
                if (rzcVar11 != null && (kqcVar3 = rzcVar11.starref_program) != null) {
                    str12 = dc.R0(kqcVar3.commission_permille);
                }
                acVar.setPercent(str12);
                break;
            case 32:
                TextView textView = (TextView) view;
                textView.setPadding(nm.M(16.0f), nm.M(10.0f), nm.M(16.0f), nm.M(10.0f));
                if (i == profileActivity.u4) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("⚠️");
                    so2 so2Var = new so2(R.drawable.round_warn);
                    so2Var.d(nm.M(1.0f));
                    so2Var.y = aje.u0(aje.fk, profileActivity.D0);
                    profileActivity.m7 = so2Var;
                    spannableStringBuilder5.setSpan(so2Var, 0, spannableStringBuilder5.length(), 33);
                    spannableStringBuilder5.append((CharSequence) " ");
                    spannableStringBuilder5.append((CharSequence) ki6.Z(2131746185, n6f.l(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)))));
                    textView.setText(spannableStringBuilder5);
                    break;
                }
                break;
            case 33:
                wp2 wp2Var = (wp2) view;
                if (profileActivity.I2 != null) {
                    i19 = ((e) profileActivity).currentAccount;
                    wp2Var.a(i19, profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.I2.linked_community_id)));
                    break;
                } else if (profileActivity.h1 != 0 && (b22 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1))) != null) {
                    i18 = ((e) profileActivity).currentAccount;
                    wp2Var.a(i18, profileActivity.getMessagesController().O0(Long.valueOf(b22.linked_community_id)));
                    break;
                }
                break;
            case 35:
                nc E0 = profileActivity.getMessagesController().E0();
                int i31 = i - profileActivity.q4;
                e5d e5dVar = E0.d;
                if (e5dVar != null && i31 >= 0 && i31 < e5dVar.keys.size()) {
                    String str19 = E0.d.keys.get(i31).provider;
                    ((dd) view).a(E0.d(str19), str19, true, TextUtils.equals(str19, E0.d.active_provider), false, true);
                    break;
                }
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View zl5Var;
        View e09Var;
        View view;
        int i2;
        byte b = 0;
        Context context = this.c;
        ProfileActivity profileActivity = this.e;
        switch (i) {
            case 1:
                zl5Var = new zl5(this.c, aje.F6, 18, 7, false, profileActivity.D0);
                break;
            case 2:
            case 19:
            case yv7.S /* 30 */:
                b09 b09Var = new b09(18, profileActivity.D0, this.c, i == 30, i == 19);
                b09Var.setContentDescriptionValueFirst(true);
                zl5Var = b09Var;
                break;
            case 3:
                c09 c09Var = new c09(this, context, profileActivity, profileActivity.D0);
                profileActivity.x6 = c09Var;
                view = c09Var;
                zl5Var = view;
                break;
            case 4:
                view = new xa2(this, context, profileActivity.D0);
                zl5Var = view;
                break;
            case 5:
                View ws3Var = new ws3(context, profileActivity.D0);
                ws3Var.setPadding(nm.M(20.0f), nm.M(4.0f), 0, 0);
                zl5Var = ws3Var;
                break;
            case 6:
                zl5Var = new d09(18, 70, profileActivity.D0, context, false);
                break;
            case 7:
                zl5Var = new yka(context, (g59) null);
                break;
            case 8:
                zl5Var = new y5f(profileActivity.H4 == -1 ? 9 : 6, 0, profileActivity.D0, this.c, true, false);
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                jge jgeVar = new jge(10, profileActivity.D0, context);
                jgeVar.getTextView().setGravity(1);
                cke.X(jgeVar.getTextView(), aje.u6, profileActivity.D0);
                jgeVar.getTextView().setMovementMethod(null);
                jgeVar.setText(nm.E0());
                jgeVar.getTextView().setPadding(0, nm.M(14.0f), 0, nm.M(14.0f));
                zl5Var = jgeVar;
                break;
            case 11:
            case 31:
                e09Var = new e09(context, nm.M(i == 31 ? 12.0f : 6.0f));
                e09Var.setTag(-33024);
                zl5Var = e09Var;
                break;
            case 12:
                e09Var = new f09(this, context);
                e09Var.setBackground(new ColorDrawable(0));
                e09Var.setTag(-33024);
                zl5Var = e09Var;
                break;
            case 13:
                if (profileActivity.R.getParent() != null) {
                    ((ViewGroup) profileActivity.R.getParent()).removeView(profileActivity.R);
                }
                View view2 = profileActivity.R;
                view2.setTag(-33024);
                zl5Var = view2;
                break;
            case 15:
                view = new h09(this, context, profileActivity.D0);
                zl5Var = view;
                break;
            case 17:
                zl5Var = new jge(context, profileActivity.D0);
                break;
            case 18:
            case 24:
                zl5Var = new s39(i == 18 ? (byte) 0 : (byte) 1, profileActivity.D0, context);
                break;
            case 20:
                zl5Var = new xfe(18, profileActivity.D0, context, false);
                break;
            case 21:
                zl5Var = new g39(context, profileActivity.D0);
                break;
            case 22:
                zl5Var = new g09(context, profileActivity.D0);
                break;
            case 23:
                zl5Var = new yz8(profileActivity);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                v61 v61Var = new v61(profileActivity.D0, context, true);
                v61Var.f();
                v61Var.i(ki6.M0(2131746272, null), false, true);
                v61Var.setOnClickListener(new vz8(this, r6));
                frameLayout.addView(v61Var, nqh.d(-1, 48.0f, yv7.D1, 18.0f, 14.0f, 18.0f, 14.0f));
                view = frameLayout;
                zl5Var = view;
                break;
            case 26:
                zl5Var = new jge(context, profileActivity.D0);
                break;
            case 27:
                zl5Var = new ac(context, profileActivity.D0);
                break;
            case 28:
                View g82Var = new g82(context, (byte) 22);
                g82Var.setTag(-33024);
                zl5Var = g82Var;
                break;
            case 32:
                zl5Var = new u09(profileActivity, context);
                break;
            case 33:
                zl5Var = new wp2(context, profileActivity.D0);
                break;
            case 34:
                FrameLayout frameLayout2 = new FrameLayout(context);
                v61 v61Var2 = new v61(profileActivity.D0, context, true);
                v61Var2.f();
                v61Var2.i(ki6.M0(2131754290, null), false, true);
                v61Var2.setOnClickListener(new vz8(this, b));
                frameLayout2.addView(v61Var2, nqh.d(-1, 48.0f, yv7.D1, 18.0f, 10.0f, 18.0f, 10.0f));
                view = frameLayout2;
                zl5Var = view;
                break;
            case 35:
                i2 = ((e) profileActivity).currentAccount;
                zl5Var = new dd(i2, profileActivity.D0, context);
                break;
        }
        if (i != 13) {
            zl5Var.setLayoutParams(new wf9(-1, -2));
        }
        return new ue9(zl5Var);
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        View view = kg9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.R) {
            profileActivity.T = true;
        }
        if (view instanceof dge) {
            ((dge) view).a.setLoading(profileActivity.x5);
            ((dge) view).b.setLoading(profileActivity.x5);
        }
    }

    @Override // of9
    public final void z(kg9 kg9Var) {
        View view = kg9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.R) {
            profileActivity.T = false;
        }
    }
}

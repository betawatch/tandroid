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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qt8 extends z79 {
    public final Context c;
    public final HashMap d = new HashMap();
    public final /* synthetic */ ProfileActivity e;

    public qt8(ProfileActivity profileActivity, Context context) {
        this.e = profileActivity;
        this.c = context;
    }

    @Override // d89
    public final void A(z89 z89Var) {
        int b = z89Var.b();
        ProfileActivity profileActivity = this.e;
        if (b == profileActivity.S2) {
            profileActivity.Q2 = null;
        }
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        ProfileActivity profileActivity = this.e;
        if (profileActivity.j3 != -1) {
            int b = z89Var.b();
            if (b != profileActivity.j3 && b != profileActivity.X2 && b != profileActivity.l3 && b != profileActivity.k3 && b != profileActivity.Z2 && b != profileActivity.a3 && b != profileActivity.D3 && b != profileActivity.m3 && b != profileActivity.n3 && b != profileActivity.u3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.q3 && b != profileActivity.v3 && b != profileActivity.w3 && b != profileActivity.z3 && b != profileActivity.A3 && b != profileActivity.B3 && b != profileActivity.C3 && b != profileActivity.S2 && b != profileActivity.g4 && b != profileActivity.i4 && b != profileActivity.m4 && b != profileActivity.l4 && b != profileActivity.p3 && b != profileActivity.Y2 && b != profileActivity.U2 && b != profileActivity.j4 && b != profileActivity.k4 && b != profileActivity.w4) {
                return false;
            }
        } else {
            View view = z89Var.a;
            if (view instanceof vhf) {
                Object currentObject = ((vhf) view).getCurrentObject();
                if ((currentObject instanceof w8d) && hif.D((w8d) currentObject)) {
                    return false;
                }
            }
            int i = z89Var.f;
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
                if (!((wad) arrayList2.get(i)).active || (str != null && str.equals(((wad) arrayList2.get(i)).username))) {
                    arrayList2.remove(i);
                    i--;
                }
                i++;
            }
            if (arrayList2.size() > 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    wad wadVar = (wad) arrayList2.get(i2);
                    SpannableString spannableString = new SpannableString(b50.i("@", wadVar.username));
                    HashMap hashMap = this.d;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(wadVar);
                    if (clickableSpan == null) {
                        cm cmVar = new cm(this, wadVar, wadVar.username);
                        hashMap.put(wadVar, cmVar);
                        clickableSpan = cmVar;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new to4(eve.Rc, this.e.D0), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = md6.M0(2131743019, null);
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

    @Override // d89
    public final int b() {
        return this.e.R2;
    }

    @Override // d89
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
    /* JADX WARN: Removed duplicated region for block: B:310:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x106f  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x1073  */
    /* JADX WARN: Removed duplicated region for block: B:763:0x110f  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x1123  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x114c  */
    /* JADX WARN: Removed duplicated region for block: B:807:0x117d  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x1115  */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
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
        wad wadVar;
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
        zxc zxcVar;
        zxc zxcVar2;
        phb phbVar;
        w8d b2;
        zxc zxcVar3;
        w8d b22;
        int i18;
        int i19;
        ProfileActivity profileActivity = this.e;
        ArrayList arrayList = profileActivity.d5;
        HashSet hashSet = profileActivity.w5;
        int i20 = z89Var.f;
        View view = z89Var.a;
        String str10 = "";
        String str11 = null;
        r11 = null;
        String str12 = null;
        qnb qnbVar = null;
        final byte b3 = 0;
        switch (i20) {
            case 1:
                bh5 bh5Var = (bh5) view;
                if (i == profileActivity.H3) {
                    if (!lc2.T(profileActivity.I2) || profileActivity.I2.megagroup || profileActivity.O3 == -1) {
                        bh5Var.setText(md6.L0(2131748839));
                    } else {
                        bh5Var.setText(md6.L0(2131745757));
                    }
                } else if (i == profileActivity.E4) {
                    bh5Var.setText(md6.L0(2131752308));
                } else if (i == profileActivity.i3) {
                    bh5Var.setText(md6.L0(2131745512));
                } else if (i == profileActivity.W2) {
                    bh5Var.setText(md6.L0(2131754705));
                } else if (i == profileActivity.t3) {
                    bh5Var.setText(md6.L0(2131745002));
                } else if (i == profileActivity.y3) {
                    bh5Var.setText(md6.L0(2131745009));
                } else if (i == profileActivity.y4) {
                    bh5Var.setText(md6.L0(2131752951));
                }
                int themedColor = profileActivity.getThemedColor(eve.F6);
                RectF rectF = ProfileActivity.o7;
                bh5Var.setTextColor(themedColor);
                break;
            case 2:
            case 19:
            case jq7.S /* 30 */:
                gse gseVar = (gse) view;
                if (i == profileActivity.Y2) {
                    x8d c2 = profileActivity.getMessagesController().c2(profileActivity.h1);
                    if (c2 != null && c2.birthday != null) {
                        boolean e = el0.e(c2);
                        wfb wfbVar = c2.birthday;
                        boolean z12 = (wfbVar.flags & 1) != 0;
                        int years = z12 ? Period.between(LocalDate.of(wfbVar.year, wfbVar.month, wfbVar.day), LocalDate.now()).getYears() : -1;
                        String j0 = UserInfoActivity.j0(c2.birthday);
                        gseVar.c(lw3.q(z12 ? md6.G(years, e ? "ProfileBirthdayTodayValueYear" : "ProfileBirthdayValueYear", j0) : md6.Z(e ? 2131746254 : 2131746251, j0), gseVar.a, new ft8(this, z89Var, i, b3)), md6.L0(e ? 2131746255 : 2131746257), (!profileActivity.t1 && profileActivity.S3 == -1 && profileActivity.T3 == -1) ? false : true);
                        if (!profileActivity.v1 && e && !profileActivity.getMessagesController().S3()) {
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
                        w8d b23 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                        if (b23 != null) {
                            if (!TextUtils.isEmpty(profileActivity.r5)) {
                                L02 = dja.l(new StringBuilder("+"), profileActivity.r5, x98.g());
                                str8 = profileActivity.r5;
                            } else if (!TextUtils.isEmpty(b23.phone)) {
                                String l = dja.l(new StringBuilder("+"), b23.phone, x98.g());
                                str8 = b23.phone;
                                L02 = l;
                            }
                            boolean z13 = str8 == null && str8.matches("888\\d{8}");
                            profileActivity.p5 = z13;
                            gseVar.c(L02, md6.L0(!z13 ? 2131754204 : 2131746823), false);
                        }
                        L02 = md6.L0(2131746826);
                        str8 = null;
                        if (str8 == null) {
                        }
                        profileActivity.p5 = z13;
                        gseVar.c(L02, md6.L0(!z13 ? 2131754204 : 2131746823), false);
                    } else if (i == profileActivity.L3) {
                        x8d c22 = profileActivity.getMessagesController().c2(profileActivity.h1);
                        if (c22 != null) {
                            h1d h1dVar = c22.note;
                            i4 = ((e) profileActivity).currentAccount;
                            if (yhf.h(i4).p()) {
                                i0 = n57.i0(h1dVar, false);
                                if (!(i0 instanceof SpannableStringBuilder)) {
                                    i0 = new SpannableStringBuilder(i0);
                                }
                                pm.c((SpannableStringBuilder) i0, 1, false, false);
                            } else {
                                i0 = n57.i0(n57.N5(h1dVar), false);
                            }
                            gseVar.d(i0, md6.L0(2131746181), md6.L0(2131746180));
                        }
                    } else if (i == profileActivity.P3) {
                        ArrayList arrayList2 = new ArrayList();
                        if (profileActivity.h1 != 0) {
                            w8d b24 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                            if (b24 != null) {
                                arrayList2.addAll(b24.usernames);
                                if (!TextUtils.isEmpty(b24.username)) {
                                    wadVar = pth.b(b24.username, arrayList2);
                                    str5 = b24.username;
                                    ArrayList arrayList3 = b24 != null ? new ArrayList() : new ArrayList(b24.usernames);
                                    if (TextUtils.isEmpty(str5)) {
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < arrayList3.size()) {
                                                wad wadVar2 = (wad) arrayList3.get(i21);
                                                if (wadVar2 == null || !wadVar2.active || TextUtils.isEmpty(wadVar2.username)) {
                                                    i21++;
                                                } else {
                                                    str5 = wadVar2.username;
                                                    wadVar = wadVar2;
                                                }
                                            }
                                        }
                                    }
                                    String L04 = md6.L0(2131743025);
                                    if (str5 == null) {
                                        String concat = "@".concat(str5);
                                        if (wadVar == null || wadVar.editable) {
                                            str7 = concat;
                                        } else {
                                            SpannableString spannableString = new SpannableString(concat);
                                            HashMap hashMap = this.d;
                                            ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(wadVar);
                                            if (clickableSpan == null) {
                                                cm cmVar = new cm(this, wadVar, wadVar.username);
                                                hashMap.put(wadVar, cmVar);
                                                clickableSpan = cmVar;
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
                            wadVar = null;
                            str5 = null;
                            if (b24 != null) {
                            }
                            if (TextUtils.isEmpty(str5)) {
                            }
                            String L042 = md6.L0(2131743025);
                            if (str5 == null) {
                            }
                            z = !profileActivity.v1;
                            ArrayList arrayList42 = arrayList3;
                            str3 = str7;
                            arrayList2 = arrayList42;
                            str4 = L042;
                        } else if (profileActivity.I2 != null) {
                            jlb O0 = profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1));
                            String K = lc2.K(false, O0);
                            if (O0 != null) {
                                arrayList2.addAll(O0.usernames);
                            }
                            if (lc2.t0(O0)) {
                                z2 = !profileActivity.v1;
                                StringBuilder sb = new StringBuilder();
                                qm8.A(profileActivity.getMessagesController().S2, "/", K, sb);
                                String str13 = str10;
                                if (profileActivity.j1 != 0) {
                                    str13 = "/" + profileActivity.j1;
                                }
                                sb.append(str13);
                                str6 = sb.toString();
                                str4 = md6.L0(2131748791);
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
                                str4 = md6.L0(2131748787);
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
                        gseVar.c(str3, E(str5, arrayList2, str4), profileActivity.J3 == -1 && !(!profileActivity.t1 && profileActivity.S3 == -1 && profileActivity.T3 == -1) && profileActivity.Y2 < 0);
                    } else if (i == profileActivity.M3) {
                        nlb nlbVar = profileActivity.y2;
                        if (nlbVar != null) {
                            ykb ykbVar = nlbVar.location;
                            if (ykbVar instanceof zkb) {
                                gseVar.c(((zkb) ykbVar).address, md6.L0(2131753914), false);
                            }
                        }
                    } else if (i == profileActivity.X2) {
                        i3 = ((e) profileActivity).currentAccount;
                        w8d f = yhf.h(i3).f();
                        gseVar.c((f == null || (str2 = f.phone) == null || str2.length() == 0) ? md6.L0(2131747364) : dja.l(new StringBuilder("+"), f.phone, x98.g()), md6.L0(2131743611), true);
                        gseVar.setContentDescriptionValueFirst(false);
                    } else if (i == profileActivity.Z2) {
                        i2 = ((e) profileActivity).currentAccount;
                        w8d f2 = yhf.h(i2).f();
                        String L05 = md6.L0(2131743025);
                        if (f2 == null || f2.usernames.size() <= 0) {
                            String p = hif.p(f2);
                            if (f2 == null || TextUtils.isEmpty(p)) {
                                L0 = md6.L0(2131743012);
                                charSequence = L05;
                            } else {
                                L0 = b50.i("@", p);
                                charSequence = L05;
                            }
                        } else {
                            int i22 = 0;
                            while (true) {
                                if (i22 < f2.usernames.size()) {
                                    wad wadVar3 = f2.usernames.get(i22);
                                    if (wadVar3 == null || !wadVar3.active || TextUtils.isEmpty(wadVar3.username)) {
                                        i22++;
                                    } else {
                                        str = wadVar3.username;
                                    }
                                } else {
                                    str = null;
                                }
                            }
                            if (str == null) {
                                str = f2.username;
                            }
                            L0 = (str == null || TextUtils.isEmpty(str)) ? md6.L0(2131743012) : "@".concat(str);
                            charSequence = E(str, f2.usernames, L05);
                        }
                        gseVar.c(L0, charSequence, true);
                        gseVar.setContentDescriptionValueFirst(true);
                    }
                    z = false;
                }
                if (b3 != 0) {
                    Drawable drawable = gseVar.getContext().getDrawable(R.drawable.msg_input_gift);
                    int themedColor2 = profileActivity.getThemedColor(eve.P6);
                    RectF rectF2 = ProfileActivity.o7;
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    profileActivity.j7 = drawable;
                    if (hif.c(profileActivity.z2)) {
                        gseVar.setImage(null);
                        gseVar.setImageClickListener(null);
                    } else {
                        gseVar.b(drawable, md6.L0(2131749369));
                        gseVar.setImageClickListener(new gr8(profileActivity, (byte) 12));
                    }
                } else if (z) {
                    Drawable drawable2 = gseVar.getContext().getDrawable(R.drawable.header_qr_24);
                    int themedColor3 = profileActivity.getThemedColor(eve.p8);
                    RectF rectF3 = ProfileActivity.o7;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
                    profileActivity.k7 = drawable2;
                    gseVar.b(drawable2, md6.L0(2131750352));
                    gseVar.setImageClickListener(new gr8(profileActivity, (byte) 12));
                } else {
                    gseVar.setImage(null);
                    gseVar.setImageClickListener(null);
                }
                gseVar.setTag(Integer.valueOf(i));
                gseVar.a.setLoading(profileActivity.x5);
                gseVar.b.setLoading(profileActivity.x5);
                break;
            case 3:
                s1 s1Var = (s1) view;
                if (i == profileActivity.N3) {
                    w8d w8dVar = profileActivity.z2.user;
                    if (w8dVar == null) {
                        w8dVar = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.z2.id));
                    }
                    s1Var.f(profileActivity.z2.about, md6.L0(2131743116), profileActivity.v2 || !(w8dVar == null || !w8dVar.premium || profileActivity.z2.about == null));
                    break;
                } else if (i == profileActivity.O3) {
                    String str15 = profileActivity.y2.about;
                    while (str15.contains("\n\n\n")) {
                        str15 = str15.replace("\n\n\n", "\n\n");
                    }
                    s1Var.f(str15, md6.L0(2131751382), lc2.T(profileActivity.I2) && !profileActivity.I2.megagroup);
                    break;
                } else if (i == profileActivity.a3) {
                    x8d x8dVar = profileActivity.z2;
                    if (x8dVar == null || !TextUtils.isEmpty(x8dVar.about)) {
                        x8d x8dVar2 = profileActivity.z2;
                        s1Var.f(x8dVar2 == null ? md6.L0(2131748415) : x8dVar2.about, md6.L0(2131743116), profileActivity.getUserConfig().p());
                        x8d x8dVar3 = profileActivity.z2;
                        profileActivity.D2 = x8dVar3 != null ? x8dVar3.about : null;
                    } else {
                        s1Var.f(md6.L0(2131743116), md6.L0(2131743115), false);
                        profileActivity.D2 = null;
                    }
                    s1Var.setMoreButtonDisabled(true);
                    break;
                }
                break;
            case 4:
            case 18:
            case 24:
                wre wreVar = (wre) view;
                int i23 = eve.g6;
                int i24 = eve.A6;
                wreVar.g(i23, i24);
                wreVar.setTag(Integer.valueOf(i24));
                if (i == profileActivity.B4) {
                    int i25 = profileActivity.getMessagesController().c1(Integer.valueOf(pth.h(profileActivity.l1))).ttl;
                    wreVar.q(md6.L0(2131748193), i25 == 0 ? md6.L0(2131744884) : md6.c0(i25), false, false);
                } else if (i == profileActivity.W4) {
                    wreVar.k(md6.L0(2131743262), false);
                    wreVar.g(-1, eve.j7);
                } else if (i == profileActivity.C4) {
                    sd sdVar = new sd((byte) 3);
                    eub c1 = profileActivity.getMessagesController().c1(Integer.valueOf(pth.h(profileActivity.l1)));
                    byte[] bArr = c1.key_hash;
                    sdVar.b = bArr;
                    if (bArr == null) {
                        byte[] bArr2 = c1.auth_key;
                        Typeface typeface = pm.a;
                        byte[] bArr3 = new byte[16];
                        System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                        sdVar.b = bArr3;
                        c1.key_hash = bArr3;
                    }
                    sdVar.invalidateSelf();
                    wreVar.v(md6.L0(2131751055), sdVar, false);
                    wreVar.setValueImageAlignedToValue(true);
                } else if (i == profileActivity.X4) {
                    wreVar.g(-1, eve.i6);
                    if (profileActivity.I2.megagroup) {
                        wreVar.k(md6.L0(2131746192), false);
                    } else {
                        wreVar.k(md6.L0(2131746193), false);
                    }
                } else if (i == profileActivity.I4) {
                    nlb nlbVar2 = profileActivity.y2;
                    jlb jlbVar = profileActivity.I2;
                    if (nlbVar2 != null) {
                        if (!lc2.T(jlbVar) || profileActivity.I2.megagroup) {
                            wreVar.s(md6.L0(2131752308), md6.E(profileActivity.y2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.S4 + (-1));
                        } else {
                            wreVar.s(md6.L0(2131752214), md6.E(profileActivity.y2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.S4 + (-1));
                        }
                    } else if (!lc2.T(jlbVar) || profileActivity.I2.megagroup) {
                        wreVar.o(R.drawable.msg_groups, md6.L0(2131752308), i != profileActivity.S4 + (-1));
                    } else {
                        wreVar.o(R.drawable.msg_groups, md6.L0(2131752214), i != profileActivity.S4 + (-1));
                    }
                } else if (i == profileActivity.J4) {
                    if (profileActivity.y2 != null) {
                        wreVar.s(md6.L0(2131743787), String.format("%d", Integer.valueOf(profileActivity.y2.requests_pending)), R.drawable.msg_requests, i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.K4) {
                    if (profileActivity.y2 != null) {
                        wreVar.s(md6.L0(2131752454), String.format("%d", Integer.valueOf(profileActivity.y2.admins_count)), R.drawable.msg_admins, i != profileActivity.S4 - 1);
                    } else {
                        wreVar.o(R.drawable.msg_admins, md6.L0(2131752454), i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.L4) {
                    wreVar.o(R.drawable.msg_customize, md6.L0(2131752456), i != profileActivity.S4 - 1);
                } else if (i == profileActivity.O4) {
                    i15 = ((e) profileActivity).currentAccount;
                    ayc c = nu0.g(i15).c(-profileActivity.i1);
                    i16 = ((e) profileActivity).currentAccount;
                    long i26 = nu0.g(i16).i(-profileActivity.i1);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i26 > 0) {
                        double d = i26 / 1.0E9d;
                        if (d > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) pm.p0((int) d, 0));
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
                        spannableStringBuilder.append((CharSequence) "XTR ").append((CharSequence) oxa.Q0(c, 0.777f, ' '));
                    }
                    wreVar.s(md6.L0(2131752215), zj1.L(oxa.j1(false, spannableStringBuilder, 0.7f, null), wreVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_feature_paid, true);
                } else if (i == profileActivity.s4) {
                    wreVar.g(eve.p6, eve.o6);
                    wreVar.o(R.drawable.ai_model_add, md6.L0(2131754291), false);
                    wreVar.y = 17;
                    wreVar.s = 61;
                } else if (i == profileActivity.M4) {
                    i14 = ((e) profileActivity).currentAccount;
                    ayc c3 = nu0.g(i14).c(profileActivity.h1);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (c3.amount > 0) {
                        spannableStringBuilder2.append((CharSequence) "XTR ").append((CharSequence) oxa.Q0(c3, 0.777f, ' '));
                    }
                    wreVar.s(md6.L0(2131753066), zj1.L(oxa.j1(false, spannableStringBuilder2, 0.7f, null), wreVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_premium_main, true);
                } else if (i == profileActivity.N4) {
                    i13 = ((e) profileActivity).currentAccount;
                    long i27 = nu0.g(i13).i(profileActivity.h1);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    if (i27 > 0) {
                        double d2 = i27 / 1.0E9d;
                        if (d2 > 1000.0d) {
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) pm.p0((int) d2, 0));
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
                    wreVar.s(md6.L0(2131753065), zj1.L(oxa.j1(false, spannableStringBuilder3, 0.7f, null), wreVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.outline_gram_24, true);
                } else if (i == profileActivity.R4) {
                    if (profileActivity.y2 != null) {
                        String L06 = md6.L0(2131752389);
                        nlb nlbVar3 = profileActivity.y2;
                        wreVar.s(L06, String.format("%d", Integer.valueOf(Math.max(nlbVar3.banned_count, nlbVar3.kicked_count))), R.drawable.msg_user_remove, i != profileActivity.S4 - 1);
                    } else {
                        wreVar.o(R.drawable.msg_user_remove, md6.L0(2131752389), i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.H4) {
                    wreVar.g(i23, i24);
                    int i28 = i + 1;
                    wreVar.o(R.drawable.msg_contact_add, md6.L0(2131754394), profileActivity.S4 == -1 || (i28 >= profileActivity.F4 && i28 < profileActivity.G4));
                } else if (i == profileActivity.Y3) {
                    wreVar.k(md6.L0(2131745122), true);
                } else if (i == profileActivity.d4) {
                    wreVar.o(R.drawable.msg_contact_add, md6.L0(2131754370), false);
                    wreVar.g(i23, i24);
                } else if (i == profileActivity.a4) {
                    wreVar.o(R.drawable.menu_reaction_delete_24, md6.L0(2131751430), false);
                    wreVar.g(eve.k7, eve.j7);
                } else if (i == profileActivity.b4) {
                    jlb O02 = profileActivity.getMessagesController().O0(Long.valueOf(-profileActivity.o5));
                    if (O02 == null || !lc2.w(2, O02)) {
                        wreVar.o(R.drawable.msg_report, md6.L0(2131745740), false);
                    } else {
                        wreVar.o(R.drawable.msg_block2, md6.L0(2131745739), false);
                    }
                    wreVar.g(eve.k7, eve.j7);
                } else if (i == profileActivity.Z3) {
                    wreVar.k(md6.L0(2131745715), false);
                    int i29 = eve.j7;
                    wreVar.g(-1, i29);
                    wreVar.g(-1, i29);
                } else if (i == profileActivity.k3) {
                    wreVar.u(md6.L0(2131748696), md6.j0(), false, R.drawable.msg2_language, false);
                    wreVar.setImageLeft(23);
                } else if (i == profileActivity.j3) {
                    wreVar.o(R.drawable.msg2_notifications, md6.L0(2131747454), true);
                } else if (i == profileActivity.l3) {
                    wreVar.o(R.drawable.msg2_secret, md6.L0(2131746304), true);
                } else if (i == profileActivity.m3) {
                    wreVar.o(R.drawable.msg2_data, md6.L0(2131751600), true);
                } else if (i == profileActivity.n3) {
                    wreVar.o(R.drawable.msg2_discussion, md6.L0(2131752134), true);
                } else if (i == profileActivity.o3) {
                    wreVar.o(R.drawable.msg2_folder, md6.L0(2131750614), true);
                } else if (i == profileActivity.q3) {
                    wreVar.o(R.drawable.msg2_sticker, md6.L0(2131744240), true);
                } else if (i == profileActivity.p3) {
                    wreVar.o(R.drawable.msg2_battery, md6.L0(2131746599), true);
                } else if (i == profileActivity.u3) {
                    wreVar.o(R.drawable.msg2_ask_question, md6.L0(2131753939), true);
                } else if (i == profileActivity.v3) {
                    wreVar.o(R.drawable.msg2_help, md6.L0(2131743593), true);
                } else if (i == profileActivity.w3) {
                    wreVar.o(R.drawable.msg2_policy, md6.L0(2131746316), false);
                } else if (i == profileActivity.z3) {
                    wreVar.k(md6.L0(2131751536), true);
                } else if (i == profileActivity.A3) {
                    wreVar.k(md6.L0(2131751537), true);
                } else if (i == profileActivity.B3) {
                    wreVar.k(md6.L0(2131751573), profileActivity.C3 != -1);
                } else if (i == profileActivity.C3) {
                    wreVar.k("Switch Backend", false);
                } else if (i == profileActivity.r3) {
                    wreVar.o(R.drawable.msg2_devices, md6.L0(2131751378), true);
                } else if (i == profileActivity.S2) {
                    profileActivity.Z.L(86);
                    profileActivity.Z.H();
                    wreVar.p(md6.L0(2131745039), profileActivity.Z, false);
                    wreVar.g(eve.p6, eve.o6);
                    wreVar.getImageView().setPadding(0, 0, 0, pm.M(8.0f));
                    wreVar.setImageLeft(12);
                    profileActivity.Q2 = wreVar;
                } else if (i == profileActivity.e4) {
                    wreVar.o(R.drawable.msg_contact_add, md6.L0(2131753006), false);
                    wreVar.g(eve.p6, eve.o6);
                } else if (i == profileActivity.g4) {
                    wreVar.o(R.drawable.msg_groups_create, md6.L0(2131754365), false);
                } else if (i == profileActivity.i4) {
                    wreVar.p(md6.L0(2131743582), new dn(pm.M(24.0f), pm.M(24.0f), kn8.d().f), true);
                    wreVar.setImageLeft(23);
                } else if (i == profileActivity.j4) {
                    i12 = ((e) profileActivity).currentAccount;
                    nva t = nva.t(i12);
                    long j = t.m().amount;
                    String L07 = md6.L0(2131748210);
                    CharSequence charSequence2 = str10;
                    if (t.e) {
                        charSequence2 = str10;
                        if (j > 0) {
                            charSequence2 = oxa.P0(t.m(), 0.85f, ' ');
                        }
                    }
                    wreVar.t(L07, charSequence2, new dn(pm.M(24.0f), pm.M(24.0f), kn8.d().h), true);
                    wreVar.setImageLeft(23);
                } else if (i == profileActivity.k4) {
                    i11 = ((e) profileActivity).currentAccount;
                    nva I = nva.I(i11);
                    long j2 = I.m().amount;
                    String L08 = md6.L0(2131747901);
                    CharSequence charSequence3 = str10;
                    if (I.e) {
                        charSequence3 = str10;
                        if (j2 > 0) {
                            charSequence3 = oxa.P0(I.m(), 0.85f, ' ');
                        }
                    }
                    wreVar.s(L08, charSequence3, R.drawable.settings_gram_24, true);
                    wreVar.setImageLeft(23);
                } else if (i == profileActivity.l4) {
                    wreVar.o(R.drawable.menu_shop, md6.L0(2131743603), true);
                    wreVar.setImageLeft(23);
                } else if (i == profileActivity.m4) {
                    wreVar.o(R.drawable.menu_gift, md6.L0(2131745162), false);
                    wreVar.setImageLeft(23);
                } else {
                    i5 = profileActivity.botPermissionLocation;
                    if (i == i5) {
                        String L09 = md6.L0(2131752952);
                        ds0 ds0Var = profileActivity.w2;
                        boolean z14 = ds0Var != null && ds0Var.f();
                        int themedColor4 = profileActivity.getThemedColor(eve.dk);
                        i10 = profileActivity.botPermissionBiometry;
                        wreVar.m(L09, z14, R.drawable.filled_access_location, themedColor4, i10 != -1);
                    } else {
                        i6 = profileActivity.botPermissionBiometry;
                        if (i == i6) {
                            String L010 = md6.L0(2131752954);
                            fq0 fq0Var = profileActivity.x2;
                            wreVar.m(L010, fq0Var != null && fq0Var.e, R.drawable.filled_access_fingerprint, profileActivity.getThemedColor(eve.gk), false);
                        } else {
                            i7 = profileActivity.botPermissionEmojiStatus;
                            if (i == i7) {
                                String L011 = md6.L0(2131752953);
                                x8d x8dVar4 = profileActivity.z2;
                                boolean z15 = x8dVar4 != null && x8dVar4.bot_can_manage_emoji_status;
                                int themedColor5 = profileActivity.getThemedColor(eve.bk);
                                i8 = profileActivity.botPermissionLocation;
                                if (i8 == -1) {
                                    i9 = profileActivity.botPermissionBiometry;
                                    if (i9 == -1) {
                                        z3 = false;
                                        wreVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                                    }
                                }
                                z3 = true;
                                wreVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                            }
                        }
                    }
                }
                fwe.U(wreVar.c, eve.C6, profileActivity.D0);
                break;
            case 6:
                vr7 vr7Var = (vr7) view;
                if (i == profileActivity.R3) {
                    i17 = ((e) profileActivity).currentAccount;
                    SharedPreferences A1 = rd7.A1(i17);
                    long j3 = profileActivity.l1;
                    if (j3 == 0) {
                        j3 = profileActivity.h1;
                        if (j3 == 0) {
                            j3 = -profileActivity.i1;
                        }
                    }
                    String r = is7.r(j3, profileActivity.j1, false);
                    boolean z16 = A1.getBoolean("custom_" + r, false);
                    boolean contains = A1.contains("notify2_" + r);
                    int j4 = tm6.j("notify2_", r, A1, 0);
                    int j5 = tm6.j("notifyuntil_", r, A1, 0);
                    if (j4 == 3 && j5 != Integer.MAX_VALUE) {
                        int currentTime = j5 - profileActivity.getConnectionsManager().getCurrentTime();
                        if (currentTime <= 0) {
                            str11 = z16 ? md6.L0(2131747450) : md6.L0(2131747424);
                            z5 = true;
                        } else {
                            if (currentTime < 3600) {
                                str11 = md6.Y(2131742112, "WillUnmuteIn", md6.G(currentTime / 60, "Minutes", new Object[0]));
                            } else if (currentTime < 86400) {
                                str11 = md6.Y(2131742112, "WillUnmuteIn", md6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                            } else if (currentTime < 31536000) {
                                str11 = md6.Y(2131742112, "WillUnmuteIn", md6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                            }
                            z5 = false;
                        }
                    } else if (j4 == 0) {
                        if (!contains) {
                            z4 = profileActivity.getNotificationsController().z(j3);
                            if (z4) {
                                L03 = md6.L0(2131747426);
                            } else if (z16) {
                                str11 = md6.L0(2131747450);
                                z5 = z4;
                            } else {
                                L03 = md6.L0(2131747424);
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
                        if (j4 != 1) {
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
                        str11 = md6.L0(2131747426);
                    }
                    if (hashSet != null && !hashSet.isEmpty()) {
                        str11 = String.format(Locale.US, md6.J0(hashSet.size(), "NotificationTopicExceptionsDesctription"), str11, Integer.valueOf(hashSet.size()));
                    }
                    String str16 = str11;
                    vr7Var.setAnimationsEnabled(profileActivity.A5);
                    vr7Var.b(md6.L0(2131747456), str16, 0, z5, 0, false, profileActivity.o4 >= 0, false);
                    break;
                }
                break;
            case 7:
                view.setTag(Integer.valueOf(i));
                break;
            case 8:
                vhf vhfVar = (vhf) view;
                try {
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = profileActivity.c5;
                    qnbVar = !isEmpty ? (qnb) arrayList5.get(((Integer) arrayList.get(i - profileActivity.F4)).intValue()) : (qnb) arrayList5.get(i - profileActivity.F4);
                } catch (Exception e2) {
                    xc4.f(e2);
                }
                if (qnbVar != null) {
                    if (qnbVar instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) qnbVar).channelParticipant;
                        String str17 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = md6.L0(2131752356);
                            }
                            z9 = false;
                            z10 = true;
                            z11 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = md6.L0(2131752457);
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
                        String str18 = qnbVar.rank;
                        if (qnbVar instanceof unb) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = md6.L0(2131752356);
                            }
                            str9 = str18;
                            z6 = false;
                            z7 = true;
                            z8 = true;
                        } else if (qnbVar instanceof snb) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = md6.L0(2131752457);
                            }
                            z6 = qnbVar.inviter_id == profileActivity.getUserConfig().e();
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
                    w8d b25 = profileActivity.getMessagesController().b2(Long.valueOf(qnbVar.user_id));
                    vhfVar.a(str9, z7, z8, hif.D(b25) && lc2.h(profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1))), new gu5(this, b25, str9, z7, z8, z6, (byte) 1));
                    vhfVar.d(b25, i != profileActivity.G4 + (-1));
                    break;
                }
                break;
            case 12:
                view.requestLayout();
                break;
            case 15:
                kba kbaVar = (kba) view;
                if (i == profileActivity.g3) {
                    kbaVar.setType(1);
                    break;
                } else if (i == profileActivity.e3) {
                    kbaVar.setType(0);
                    break;
                } else if (i == profileActivity.c3) {
                    kbaVar.setType(2);
                    break;
                }
                break;
            case 17:
                ((mse) view).setText(md6.L0(2131753109));
                break;
            case 20:
                ((ase) view).f(md6.L0(2131747456), !profileActivity.getMessagesController().s2(profileActivity.a(), profileActivity.j1), false);
                break;
            case 21:
                kw8 kw8Var = (kw8) view;
                x8d x8dVar5 = profileActivity.z2;
                kw8Var.a(x8dVar5 != null ? x8dVar5.business_location : null, profileActivity.Q3 < 0 && !profileActivity.v1);
                break;
            case 22:
                fw8 fw8Var = (fw8) view;
                fw8Var.setOnTimezoneSwitchClick(new et8(this, (byte) 2));
                x8d x8dVar6 = profileActivity.z2;
                fw8Var.a(x8dVar6 != null ? x8dVar6.business_work_hours : null, profileActivity.Z4, profileActivity.a5, (profileActivity.Q3 < 0 && !profileActivity.v1) || profileActivity.T3 >= 0);
                break;
            case 23:
                ht8 ht8Var = (ht8) view;
                jlb O03 = profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.z2.personal_channel_id));
                mu8 mu8Var = profileActivity.A2;
                ht8Var.a(O03, mu8Var != null ? mu8Var.d : null);
                break;
            case 26:
                mse mseVar = (mse) view;
                mseVar.setLinkTextRippleColor(null);
                int i30 = profileActivity.V3;
                if (i != i30 || profileActivity.p4 < 0) {
                    if (i == profileActivity.t4) {
                        mseVar.setFixedSize(0);
                        mseVar.setText(md6.L0(2131754260));
                        break;
                    } else if (i == i30) {
                        profileActivity.getMessagesController().f2(profileActivity.a());
                        x8d x8dVar7 = profileActivity.z2;
                        if (x8dVar7 != null) {
                            phbVar = x8dVar7.bot_verification;
                        } else {
                            nlb nlbVar4 = profileActivity.y2;
                            phbVar = nlbVar4 != null ? nlbVar4.bot_verification : null;
                        }
                        Long valueOf = (x8dVar7 == null || !TLObject.hasFlag(x8dVar7.flags2, 33554432)) ? null : Long.valueOf(profileActivity.z2.bot_manager_id);
                        x8d x8dVar8 = profileActivity.z2;
                        kmc kmcVar = x8dVar8 != null ? x8dVar8.settings : null;
                        w8d b26 = (kmcVar == null || kmcVar.bot_inviter_id == 0) ? null : profileActivity.getMessagesController().b2(Long.valueOf(kmcVar.bot_inviter_id));
                        w8d b27 = (kmcVar == null || kmcVar.bot_owner_id == 0) ? null : profileActivity.getMessagesController().b2(Long.valueOf(kmcVar.bot_owner_id));
                        if (profileActivity.o4 >= 0 || phbVar != null || valueOf != null || b26 != null || b27 != null) {
                            mseVar.setFixedSize(0);
                            w8d b28 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                            boolean z17 = b28 != null && b28.bot && b28.bot_can_edit;
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                            if (profileActivity.o4 >= 0) {
                                spannableStringBuilder4.append(pm.U2(md6.L0(z17 ? 2131746236 : 2131746238), new hu7((Object) this, z17, (byte) 6)));
                                if (phbVar != null || valueOf != null) {
                                    spannableStringBuilder4.append("\n\n\n");
                                }
                            }
                            if (phbVar != null) {
                                spannableStringBuilder4.append("x");
                                spannableStringBuilder4.setSpan(new pn(phbVar.icon, mseVar.getTextView().getPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                spannableStringBuilder4.append(" ");
                                SpannableString spannableString2 = new SpannableString(n57.i0(phbVar.description, false));
                                try {
                                    pm.c(spannableString2, 1, false, false);
                                    for (URLSpan uRLSpan : (URLSpan[]) spannableString2.getSpans(0, spannableString2.length(), URLSpan.class)) {
                                        int spanStart = spannableString2.getSpanStart(uRLSpan);
                                        int spanEnd = spannableString2.getSpanEnd(uRLSpan);
                                        String url = uRLSpan.getURL();
                                        spannableString2.removeSpan(uRLSpan);
                                        spannableString2.setSpan(new it8(this, url, url), spanStart, spanEnd, 33);
                                    }
                                } catch (Exception e3) {
                                    xc4.f(e3);
                                }
                                spannableStringBuilder4.append((CharSequence) spannableString2);
                            } else if (valueOf != null && (b2 = profileActivity.getMessagesController().b2(valueOf)) != null) {
                                int length = spannableStringBuilder4.length();
                                spannableStringBuilder4.append("</>");
                                spannableStringBuilder4.setSpan(new jm2(R.drawable.managed_bot), length, spannableStringBuilder4.length(), 33);
                                spannableStringBuilder4.append(" ");
                                spannableStringBuilder4.append(pm.R2(md6.Z(2131746240, hif.p(b2)), eve.Rc, profileActivity.D0, new xo8(this, valueOf, (byte) 20), false));
                            }
                            if (b26 != null || b27 != null) {
                                if (spannableStringBuilder4.length() > 0) {
                                    spannableStringBuilder4.append("\n\n");
                                }
                                if (b26 != null) {
                                    final long j6 = b26.id;
                                    spannableStringBuilder4.append(pm.R2(md6.Z(2131746243, hif.r(b26)), eve.Rc, profileActivity.D0, new Runnable(this) { // from class: gt8
                                        public final /* synthetic */ qt8 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            long j7 = j6;
                                            qt8 qt8Var = this.b;
                                            switch (b4) {
                                                case 0:
                                                    qt8Var.e.presentFragment(ProfileActivity.m3(j7));
                                                    break;
                                                default:
                                                    qt8Var.e.presentFragment(ProfileActivity.m3(j7));
                                                    break;
                                            }
                                        }
                                    }, false));
                                }
                                if (b27 != null) {
                                    if (b26 != null) {
                                        spannableStringBuilder4.append("\n");
                                    }
                                    final long j7 = b27.id;
                                    final byte b4 = 1;
                                    spannableStringBuilder4.append(pm.R2(md6.Z(2131746244, hif.r(b27)), eve.Rc, profileActivity.D0, new Runnable(this) { // from class: gt8
                                        public final /* synthetic */ qt8 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b4;
                                            long j72 = j7;
                                            qt8 qt8Var = this.b;
                                            switch (b42) {
                                                case 0:
                                                    qt8Var.e.presentFragment(ProfileActivity.m3(j72));
                                                    break;
                                                default:
                                                    qt8Var.e.presentFragment(ProfileActivity.m3(j72));
                                                    break;
                                            }
                                        }
                                    }, false));
                                }
                            }
                            mseVar.setLinkTextRippleColor(Integer.valueOf(eve.q1(0.2f, profileActivity.getThemedColor(eve.v6))));
                            mseVar.setText(spannableStringBuilder4);
                            break;
                        } else {
                            mseVar.setFixedSize(14);
                            mseVar.setText(null);
                            break;
                        }
                    } else if (i == profileActivity.X3) {
                        w8d b29 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                        if (b29 == null || !b29.bot || !b29.bot_can_edit) {
                            mseVar.setFixedSize(0);
                            String r2 = hif.r(b29);
                            x8d x8dVar9 = profileActivity.z2;
                            mseVar.setText(md6.Z(2131746246, r2, fc.R0((x8dVar9 == null || (zxcVar = x8dVar9.starref_program) == null) ? 0 : zxcVar.commission_permille)));
                            break;
                        } else {
                            mseVar.setFixedSize(0);
                            String r3 = hif.r(b29);
                            x8d x8dVar10 = profileActivity.z2;
                            mseVar.setText(md6.Z(2131746245, r3, fc.R0((x8dVar10 == null || (zxcVar2 = x8dVar10.starref_program) == null) ? 0 : zxcVar2.commission_permille)));
                            break;
                        }
                    }
                } else {
                    mseVar.setFixedSize(0);
                    mseVar.setText(md6.L0(2131754261));
                    break;
                }
                break;
            case 27:
                cc ccVar = (cc) view;
                ccVar.a(profileActivity.getThemedColor(eve.dk), R.drawable.filled_affiliate, md6.L0(2131746247), null);
                x8d x8dVar11 = profileActivity.z2;
                if (x8dVar11 != null && (zxcVar3 = x8dVar11.starref_program) != null) {
                    str12 = fc.R0(zxcVar3.commission_permille);
                }
                ccVar.setPercent(str12);
                break;
            case 32:
                TextView textView = (TextView) view;
                textView.setPadding(pm.M(16.0f), pm.M(10.0f), pm.M(16.0f), pm.M(10.0f));
                if (i == profileActivity.u4) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("⚠️");
                    jm2 jm2Var = new jm2(R.drawable.round_warn);
                    jm2Var.d(pm.M(1.0f));
                    jm2Var.y = eve.u0(eve.fk, profileActivity.D0);
                    profileActivity.m7 = jm2Var;
                    spannableStringBuilder5.setSpan(jm2Var, 0, spannableStringBuilder5.length(), 33);
                    spannableStringBuilder5.append((CharSequence) " ");
                    spannableStringBuilder5.append((CharSequence) md6.Z(2131746152, hif.l(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)))));
                    textView.setText(spannableStringBuilder5);
                    break;
                }
                break;
            case 33:
                nn2 nn2Var = (nn2) view;
                if (profileActivity.I2 != null) {
                    i19 = ((e) profileActivity).currentAccount;
                    nn2Var.a(i19, profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.I2.linked_community_id)));
                    break;
                } else if (profileActivity.h1 != 0 && (b22 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1))) != null) {
                    i18 = ((e) profileActivity).currentAccount;
                    nn2Var.a(i18, profileActivity.getMessagesController().O0(Long.valueOf(b22.linked_community_id)));
                    break;
                }
                break;
            case 35:
                oc E0 = profileActivity.getMessagesController().E0();
                int i31 = i - profileActivity.q4;
                dgd dgdVar = (dgd) E0.h;
                if (dgdVar != null && i31 >= 0 && i31 < dgdVar.keys.size()) {
                    String str19 = ((dgd) E0.h).keys.get(i31).provider;
                    ((fd) view).a(E0.d(str19), str19, true, TextUtils.equals(str19, ((dgd) E0.h).active_provider), false, true);
                    break;
                }
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View bh5Var;
        View mt8Var;
        View view;
        int i2;
        byte b = 0;
        Context context = this.c;
        ProfileActivity profileActivity = this.e;
        switch (i) {
            case 1:
                bh5Var = new bh5(this.c, eve.F6, 18, 7, false, profileActivity.D0);
                break;
            case 2:
            case 19:
            case jq7.S /* 30 */:
                jt8 jt8Var = new jt8(18, profileActivity.D0, this.c, i == 30, i == 19);
                jt8Var.setContentDescriptionValueFirst(true);
                bh5Var = jt8Var;
                break;
            case 3:
                kt8 kt8Var = new kt8(this, context, profileActivity, profileActivity.D0);
                profileActivity.x6 = kt8Var;
                view = kt8Var;
                bh5Var = view;
                break;
            case 4:
                view = new y82(this, context, profileActivity.D0);
                bh5Var = view;
                break;
            case 5:
                View yp3Var = new yp3(context, profileActivity.D0);
                yp3Var.setPadding(pm.M(20.0f), pm.M(4.0f), 0, 0);
                bh5Var = yp3Var;
                break;
            case 6:
                bh5Var = new lt8(18, 70, profileActivity.D0, context, false);
                break;
            case 7:
                bh5Var = new uba(context, (s98) null);
                break;
            case 8:
                bh5Var = new vhf(profileActivity.H4 == -1 ? 9 : 6, 0, profileActivity.D0, this.c, true, false);
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                mse mseVar = new mse(10, profileActivity.D0, context);
                mseVar.getTextView().setGravity(1);
                fwe.X(mseVar.getTextView(), eve.u6, profileActivity.D0);
                mseVar.getTextView().setMovementMethod(null);
                mseVar.setText(pm.E0());
                mseVar.getTextView().setPadding(0, pm.M(14.0f), 0, pm.M(14.0f));
                bh5Var = mseVar;
                break;
            case 11:
            case 31:
                mt8Var = new mt8(context, pm.M(i == 31 ? 12.0f : 6.0f));
                mt8Var.setTag(-33024);
                bh5Var = mt8Var;
                break;
            case 12:
                mt8Var = new nt8(this, context);
                mt8Var.setBackground(new ColorDrawable(0));
                mt8Var.setTag(-33024);
                bh5Var = mt8Var;
                break;
            case 13:
                if (profileActivity.R.getParent() != null) {
                    ((ViewGroup) profileActivity.R.getParent()).removeView(profileActivity.R);
                }
                View view2 = profileActivity.R;
                view2.setTag(-33024);
                bh5Var = view2;
                break;
            case 15:
                view = new pt8(this, context, profileActivity.D0);
                bh5Var = view;
                break;
            case 17:
                bh5Var = new mse(context, profileActivity.D0);
                break;
            case 18:
            case 24:
                bh5Var = new vw8(i == 18 ? (byte) 0 : (byte) 1, profileActivity.D0, context);
                break;
            case 20:
                bh5Var = new ase(18, profileActivity.D0, context, false);
                break;
            case 21:
                bh5Var = new kw8(context, profileActivity.D0);
                break;
            case 22:
                bh5Var = new ot8(context, profileActivity.D0);
                break;
            case 23:
                view = new ht8(this, profileActivity);
                bh5Var = view;
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                e61 e61Var = new e61(profileActivity.D0, context, true);
                e61Var.f();
                e61Var.i(md6.M0(2131746239, null), false, true);
                e61Var.setOnClickListener(new et8(this, r6));
                frameLayout.addView(e61Var, f2i.d(-1, 48.0f, jq7.D1, 18.0f, 14.0f, 18.0f, 14.0f));
                view = frameLayout;
                bh5Var = view;
                break;
            case 26:
                bh5Var = new mse(context, profileActivity.D0);
                break;
            case 27:
                bh5Var = new cc(context, profileActivity.D0);
                break;
            case 28:
                View m62Var = new m62(context, (byte) 22);
                m62Var.setTag(-33024);
                bh5Var = m62Var;
                break;
            case 32:
                bh5Var = new cu8(profileActivity, context);
                break;
            case 33:
                bh5Var = new nn2(context, profileActivity.D0);
                break;
            case 34:
                FrameLayout frameLayout2 = new FrameLayout(context);
                e61 e61Var2 = new e61(profileActivity.D0, context, true);
                e61Var2.f();
                e61Var2.i(md6.M0(2131754290, null), false, true);
                e61Var2.setOnClickListener(new et8(this, b));
                frameLayout2.addView(e61Var2, f2i.d(-1, 48.0f, jq7.D1, 18.0f, 10.0f, 18.0f, 10.0f));
                view = frameLayout2;
                bh5Var = view;
                break;
            case 35:
                i2 = ((e) profileActivity).currentAccount;
                bh5Var = new fd(i2, profileActivity.D0, context);
                break;
        }
        if (i != 13) {
            bh5Var.setLayoutParams(new l89(-1, -2));
        }
        return new k79(bh5Var);
    }

    @Override // d89
    public final void y(z89 z89Var) {
        View view = z89Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.R) {
            profileActivity.T = true;
        }
        if (view instanceof gse) {
            ((gse) view).a.setLoading(profileActivity.x5);
            ((gse) view).b.setLoading(profileActivity.x5);
        }
    }

    @Override // d89
    public final void z(z89 z89Var) {
        View view = z89Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.R) {
            profileActivity.T = false;
        }
    }
}

// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class po8 extends e6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ po8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03df  */
    @Override // e6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        dv8 dv8Var;
        a aVar;
        e6 e6Var;
        a aVar2;
        int i2;
        int i3;
        wue wueVar;
        File file;
        String b;
        int i4;
        byte b2 = 7;
        byte b3 = 4;
        byte b4 = 3;
        byte b5 = 2;
        final byte b6 = 0;
        boolean z = true;
        switch (this.a) {
            case 0:
                qo8 qo8Var = (qo8) this.b;
                if (i != -1) {
                    if (i == 1) {
                        qo8Var.k0();
                        break;
                    }
                } else if (qo8Var.onBackPressed(true)) {
                    qo8Var.finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((gq8) this.b).dismiss();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((PremiumPreviewFragment) this.b).finishFragment();
                    break;
                }
                break;
            case 3:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                if (i != -1) {
                    if (i == 1) {
                        privacyControlActivity.R0();
                        break;
                    }
                } else if (privacyControlActivity.H0(true)) {
                    privacyControlActivity.finishFragment();
                    break;
                }
                break;
            case 4:
                if (i == -1) {
                    ((PrivacySettingsActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 5:
                if (i == -1) {
                    ((xs8) this.b).finishFragment();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((ct8) this.b).a(false, false);
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((itf) this.b).a(false, false);
                    break;
                }
                break;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                if (i != 1592593678) {
                    if (i == -1) {
                        dv8 dv8Var2 = profileActivity.R;
                        if (dv8Var2 == null || !dv8Var2.E(true)) {
                            if (!profileActivity.M0 && (dv8Var = profileActivity.R) != null && dv8Var.v0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.M0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.i1);
                                bundle.putLong("user_id", profileActivity.h1);
                                profileActivity.presentFragment(new t49(bundle));
                                break;
                            }
                        }
                    } else {
                        aVar = ((e) profileActivity).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) profileActivity).actionBar;
                            e6Var = aVar2.getActionBarMenuOnItemClick();
                        } else {
                            e6Var = null;
                        }
                        if (e6Var != null) {
                            e6Var.b(i);
                            break;
                        }
                    }
                } else {
                    dv8 dv8Var3 = profileActivity.R;
                    if (dv8Var3 != null) {
                        sja sjaVar = dv8Var3.O;
                        if (sjaVar != null && sjaVar.h()) {
                            sjaVar.j();
                        }
                        uja ujaVar = dv8Var3.P;
                        if (ujaVar != null && ujaVar.f) {
                            dv8Var3.x1(true);
                            break;
                        }
                    }
                }
                break;
            case 9:
                if (i == -1) {
                    ((ProxyListActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 10:
                n29 n29Var = (n29) this.b;
                boolean z2 = n29Var.M;
                nia niaVar = n29Var.N;
                if (i != -1) {
                    if (i == 1 && n29Var.getParentActivity() != null) {
                        x96 a = i29.a();
                        a.o(n29Var.w);
                        String obj = n29Var.a[0].getText().toString();
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        a.b = n29Var.w == 3 ? 0 : Utilities.A(n29Var.a[1].getText().toString()).intValue();
                        String obj2 = n29Var.w == 1 ? n29Var.a[2].getText().toString() : "";
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.d = obj2;
                        String obj3 = n29Var.w == 1 ? n29Var.a[3].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.e = obj3;
                        String obj4 = n29Var.w != 1 ? n29Var.a[4].getText().toString() : "";
                        a.f = obj4 != null ? obj4 : "";
                        niaVar.a = a.c();
                        SharedPreferences g1 = gg7.g1();
                        SharedPreferences.Editor edit = g1.edit();
                        if (z2) {
                            oia.a(niaVar);
                            oia.x1 = niaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = g1.getBoolean("proxy_enabled", false);
                            oia.A();
                        }
                        if (z2 || oia.x1 == niaVar) {
                            niaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, niaVar.a);
                        }
                        edit.commit();
                        ws7.e().k(ws7.J4, new Object[0]);
                        n29Var.finishFragment();
                        break;
                    }
                } else {
                    n29Var.finishFragment();
                    break;
                }
                break;
            case 11:
                y59 y59Var = (y59) this.b;
                ArrayList arrayList = y59Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, y59Var.getResourceProvider(), y59Var.getParentActivity());
                            alertDialog$Builder.a.V = rf6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            alertDialog$Builder.a.X = rf6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(rf6.M0(2131745852, null), new s09(this, b4));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            y59Var.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) y59Var).currentAccount;
                        b69 c = c69.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = y59Var.getParentActivity();
                            i3 = ((e) y59Var).currentAccount;
                            wueVar = ((e) y59Var).resourceProvider;
                            y59.o0(parentActivity, i3, null, c, wueVar, new xr0(this, intValue, b3));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    y59Var.l0();
                    break;
                } else {
                    y59Var.finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((g99) this.b).finishFragment();
                    break;
                }
                break;
            case 13:
                if (i == -1) {
                    ((uh9) this.b).finishFragment();
                    break;
                }
                break;
            case 14:
                if (i == -1) {
                    ((mi9) this.b).finishFragment();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((lt9) this.b).finishFragment();
                    break;
                }
                break;
            case 16:
                final ev9 ev9Var = (ev9) this.b;
                ed2 ed2Var = ev9Var.c;
                ev9Var.j();
                if (i != -1) {
                    if (i != 1) {
                        if (i != 9) {
                            if (i != 10) {
                                if (i != 11) {
                                    if (i == 12) {
                                        AlertDialog$Builder c2 = ev9Var.c();
                                        bf bfVar = c2.a;
                                        boolean W = gd2.W(ev9Var.d);
                                        bfVar.V = rf6.M0(W ? 2131742890 : 2131742789, null);
                                        bfVar.X = rf6.M0(W ? 2131742891 : 2131742790, null);
                                        c2.j(rf6.M0(2131742791, null), new vu9(ev9Var));
                                        c2.g(rf6.M0(2131752532, null), null);
                                        ev9.o(bfVar);
                                        View d = bfVar.d(-1);
                                        if (d instanceof TextView) {
                                            ((TextView) d).setTextColor(ave.v0(null, ave.eh, false));
                                            break;
                                        }
                                    }
                                } else {
                                    AlertDialog$Builder c3 = ev9Var.c();
                                    bf bfVar2 = c3.a;
                                    if (!ed2Var.w) {
                                        bfVar2.V = rf6.M0(2131742734, null);
                                        bfVar2.X = rf6.M0(2131742736, null);
                                        final EditTextBoldCursor d2 = ev9Var.d(c3, rf6.M0(2131742751, null));
                                        c3.j(rf6.M0(2131744333, null), new te() { // from class: uu9
                                            @Override // te
                                            public final void q(bf bfVar3, int i5) {
                                                byte b7 = b6;
                                                EditTextBoldCursor editTextBoldCursor = d2;
                                                ev9 ev9Var2 = ev9Var;
                                                switch (b7) {
                                                    case 0:
                                                        pm.x1(editTextBoldCursor);
                                                        ev9Var2.c.C(2, editTextBoldCursor.getText().toString());
                                                        ev9Var2.M.j(100, 0L, null);
                                                        if (VoIPService.getSharedInstance() != null) {
                                                            VoIPService.getSharedInstance().playStartRecordSound();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        pm.x1(editTextBoldCursor);
                                                        ev9Var2.c.z(editTextBoldCursor.getText().toString());
                                                        break;
                                                }
                                            }
                                        });
                                        c3.g(rf6.M0(2131752532, null), new tg4(d2, b4));
                                        bfVar2.setOnShowListener(new vg4(d2, b5));
                                        d2.setOnEditorActionListener(new wu9(bfVar2, b6));
                                        ev9.o(bfVar2);
                                        break;
                                    } else {
                                        boolean z3 = ed2Var.b.record_video_active;
                                        bfVar2.V = rf6.M0(2131742729, null);
                                        bfVar2.X = rf6.M0(gd2.W(ev9Var.d) ? 2131742862 : 2131742730, null);
                                        c3.j(rf6.M0(2131744259, null), new y51(ev9Var, z3, (byte) 13));
                                        c3.g(rf6.M0(2131752532, null), null);
                                        ev9.o(bfVar2);
                                        break;
                                    }
                                }
                            } else {
                                AlertDialog$Builder c4 = ev9Var.c();
                                bf bfVar3 = c4.a;
                                bfVar3.V = rf6.M0(gd2.W(ev9Var.d) ? 2131742861 : 2131742728, null);
                                iqb iqbVar = ev9Var.d;
                                final EditTextBoldCursor d3 = ev9Var.d(c4, iqbVar != null ? iqbVar.title : "");
                                d3.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
                                if (!TextUtils.isEmpty(ed2Var.b.title)) {
                                    d3.setText(ed2Var.b.title);
                                    d3.setSelection(d3.length());
                                }
                                String M0 = rf6.M0(2131745475, null);
                                final char c5 = 1 == true ? 1 : 0;
                                c4.j(M0, new te() { // from class: uu9
                                    @Override // te
                                    public final void q(bf bfVar32, int i5) {
                                        byte b7 = c5;
                                        EditTextBoldCursor editTextBoldCursor = d3;
                                        ev9 ev9Var2 = ev9Var;
                                        switch (b7) {
                                            case 0:
                                                pm.x1(editTextBoldCursor);
                                                ev9Var2.c.C(2, editTextBoldCursor.getText().toString());
                                                ev9Var2.M.j(100, 0L, null);
                                                if (VoIPService.getSharedInstance() != null) {
                                                    VoIPService.getSharedInstance().playStartRecordSound();
                                                    break;
                                                }
                                                break;
                                            default:
                                                pm.x1(editTextBoldCursor);
                                                ev9Var2.c.z(editTextBoldCursor.getText().toString());
                                                break;
                                        }
                                    }
                                });
                                c4.g(rf6.M0(2131752532, null), new tg4(d3, b3));
                                bfVar3.setOnShowListener(new vg4(d3, b5));
                                d3.setOnEditorActionListener(new wu9(bfVar3, b6));
                                ev9.o(bfVar3);
                                break;
                            }
                        } else {
                            ev9Var.f();
                            break;
                        }
                    } else {
                        iv9.d(ev9Var.a);
                        break;
                    }
                } else {
                    ev9Var.onBackPressed();
                    break;
                }
                break;
            case 17:
                if (i == -1) {
                    ((SaveToGallerySettingsActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 18:
                if (i == -1) {
                    ((SecretMediaViewer) this.b).c(true, false);
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((SessionsActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 20:
                jfa jfaVar = (jfa) this.b;
                if (i != -1) {
                    if (i == 2) {
                        jfaVar.r0(new wl6(null));
                        break;
                    }
                } else if (!jfaVar.R) {
                    jfaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", jfaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    jfaVar.presentFragment(new t49(bundle2));
                    break;
                }
                break;
            case 21:
                ((bia) this.b).onBackPressed();
                break;
            case 22:
                if (i == -1) {
                    ((t4b) this.b).finishFragment();
                    break;
                }
                break;
            case 23:
                StickersActivity stickersActivity = (StickersActivity) this.b;
                if (i != -1) {
                    stickersActivity.v0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 24:
                if (i == -1) {
                    ((cib) this.b).finishFragment();
                    break;
                }
                break;
            case 25:
                if (i == -1) {
                    ((ThemeActivity) this.b).finishFragment();
                    break;
                } else if (i == 1) {
                    ((ThemeActivity) this.b).C0();
                    break;
                } else if (i == 2) {
                    yue i5 = ave.B0().i(false);
                    c1d c1dVar = i5.r;
                    ThemeActivity themeActivity = (ThemeActivity) this.b;
                    if (c1dVar != null) {
                        String str = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + i5.r.slug;
                        ((ThemeActivity) this.b).showDialog(new bia(((ThemeActivity) this.b).getParentActivity(), null, str, false, str, false, null));
                        break;
                    } else {
                        themeActivity.getMessagesController().O4(i5.b, i5);
                        ws7.e().k(ws7.B4, i5.b, i5);
                        break;
                    }
                } else if (i == 3) {
                    ((ThemeActivity) this.b).D0();
                    break;
                } else if (i == 4) {
                    if (((ThemeActivity) this.b).getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(((ThemeActivity) this.b).getParentActivity());
                        alertDialog$Builder2.a.V = rf6.M0(2131743559, "ThemeResetToDefaultsTitle");
                        alertDialog$Builder2.a.X = rf6.M0(2131743560, "ThemeResetToDefaultsText");
                        alertDialog$Builder2.j(rf6.M0(2131745646, "Reset"), new i9b(this, b2));
                        alertDialog$Builder2.g(rf6.M0(2131752532, "Cancel"), null);
                        bf bfVar4 = alertDialog$Builder2.a;
                        ((ThemeActivity) this.b).showDialog(bfVar4);
                        TextView textView = (TextView) bfVar4.d(-1);
                        if (textView != null) {
                            bwe.X(textView, ave.k7, null);
                            break;
                        }
                    }
                } else if (i == 5) {
                    SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0);
                    String str2 = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (ave.Q0(string) == null || ave.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str3 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (ave.Q0(string2) == null || !ave.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    zue zueVar = ave.I;
                    if (!string.equals(string2)) {
                        str3 = string2;
                    } else if (zueVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str3 = string2;
                        boolean equals = str2.equals(zueVar.k());
                        zue Q0 = !equals ? ave.Q0(str3) : ave.Q0(str2);
                        int[] iArr = {(((ThemeActivity) this.b).s.getIconView().getMeasuredWidth() / 2) + r4, (((ThemeActivity) this.b).s.getIconView().getMeasuredHeight() / 2) + r4};
                        ((ThemeActivity) this.b).s.getIconView().getLocationInWindow(iArr);
                        int i6 = iArr[0];
                        int i7 = iArr[1];
                        ws7.e().k(ws7.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), ((ThemeActivity) this.b).s.getIconView());
                        ((ThemeActivity) this.b).O0(true);
                        ave.M1((ThemeActivity) this.b);
                        break;
                    }
                    str2 = string;
                    boolean equals2 = str2.equals(zueVar.k());
                    if (!equals2) {
                    }
                    int[] iArr2 = {(((ThemeActivity) this.b).s.getIconView().getMeasuredWidth() / 2) + i6, (((ThemeActivity) this.b).s.getIconView().getMeasuredHeight() / 2) + i7};
                    ((ThemeActivity) this.b).s.getIconView().getLocationInWindow(iArr2);
                    int i62 = iArr2[0];
                    int i72 = iArr2[1];
                    ws7.e().k(ws7.C4, Q0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(equals2), ((ThemeActivity) this.b).s.getIconView());
                    ((ThemeActivity) this.b).O0(true);
                    ave.M1((ThemeActivity) this.b);
                }
                break;
            case 26:
                kxe kxeVar = (kxe) this.b;
                if (i != -1) {
                    if (i >= 1 && i <= 3) {
                        kxeVar.l1(i, true);
                        break;
                    } else if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i == 7) {
                                    Object obj5 = kxeVar.G1;
                                    if ((obj5 instanceof h5g) && (file = ((h5g) obj5).e) != null) {
                                        ds6 ds6Var = new ds6(0, file.getAbsolutePath(), 0, false, 0, 0);
                                        ds6Var.b = false;
                                        ds6Var.c = null;
                                        ArrayList arrayList2 = new ArrayList();
                                        arrayList2.add(ds6Var);
                                        PhotoViewer.q0().U1(kxeVar.getParentActivity(), null, null);
                                        PhotoViewer.q0().p1(arrayList2, 0, 3, false, new dxe(this, ds6Var), null);
                                        break;
                                    }
                                }
                            } else {
                                if (oia.Q <= 3) {
                                    oia.Q = 10;
                                    SharedPreferences.Editor edit2 = gg7.g1().edit();
                                    int i8 = oia.Q + 1;
                                    oia.Q = i8;
                                    edit2.putInt("dayNightWallpaperSwitchHint", i8);
                                    edit2.apply();
                                }
                                boolean a2 = kxeVar.u1.a();
                                gxe gxeVar = kxeVar.u1;
                                if (gxeVar != null) {
                                    if (!gxeVar.h()) {
                                        kxeVar.u1();
                                        break;
                                    } else {
                                        kxeVar.u1.i(true);
                                        a79 a79Var = kxeVar.S1;
                                        a79Var.h = true;
                                        if (a2) {
                                            a79Var.L(0);
                                        } else {
                                            a79Var.L(36);
                                        }
                                        kxeVar.S1.start();
                                        if (kxeVar.R1) {
                                            gxe gxeVar2 = kxeVar.u1;
                                            if (gxeVar2 == null || !gxeVar2.a()) {
                                                kxeVar.W1.a(0.0f);
                                            } else {
                                                kxeVar.W1.setVisibility(0);
                                                kxeVar.W1.a(kxeVar.s1);
                                            }
                                            ValueAnimator valueAnimator = kxeVar.U1;
                                            if (valueAnimator != null) {
                                                valueAnimator.removeAllListeners();
                                                kxeVar.U1.cancel();
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(kxeVar.t1, kxeVar.u1.a() ? 1.0f : 0.0f);
                                            kxeVar.U1 = ofFloat;
                                            ofFloat.addUpdateListener(new fbb(this, (byte) 8));
                                            kxeVar.U1.addListener(new msa(this, (byte) 15));
                                            kxeVar.U1.setDuration(250L);
                                            kxeVar.U1.setInterpolator(t43.f);
                                            kxeVar.U1.start();
                                            break;
                                        }
                                    }
                                }
                            }
                        } else if (kxeVar.getParentActivity() != null) {
                            StringBuilder sb = new StringBuilder();
                            if (kxeVar.K1) {
                                sb.append("blur");
                            }
                            if (kxeVar.J1) {
                                if (sb.length() > 0) {
                                    sb.append("+");
                                }
                                sb.append("motion");
                            }
                            Object obj6 = kxeVar.G1;
                            if (!(obj6 instanceof mbd)) {
                                if (!(obj6 instanceof g5g)) {
                                    boolean z4 = n21.a;
                                    break;
                                } else {
                                    mbd mbdVar = kxeVar.b1;
                                    g5g g5gVar = new g5g(mbdVar != null ? mbdVar.slug : "c", kxeVar.e1, kxeVar.g1, kxeVar.h1, kxeVar.i1, kxeVar.m1, kxeVar.q1, kxeVar.J1);
                                    g5gVar.g = mbdVar;
                                    b = g5gVar.b();
                                }
                            } else {
                                StringBuilder sb2 = new StringBuilder("https://");
                                i4 = ((e) kxeVar).currentAccount;
                                sb2.append(gg7.w1(i4).S2);
                                sb2.append("/bg/");
                                sb2.append(((mbd) obj6).slug);
                                b = sb2.toString();
                                if (sb.length() > 0) {
                                    StringBuilder l = c50.l(b, "?mode=");
                                    l.append(sb.toString());
                                    b = l.toString();
                                }
                            }
                            kxeVar.showDialog(new v((Object) this, kxeVar.getParentActivity(), b, b, (byte) 14));
                            break;
                        }
                    } else {
                        if (kxeVar.x) {
                            ave.u1(false);
                        }
                        yue yueVar = kxeVar.w;
                        mbd mbdVar2 = kxeVar.b1;
                        yueVar.o = mbdVar2 != null ? mbdVar2.slug : "";
                        yueVar.p = kxeVar.q1;
                        yueVar.q = kxeVar.J1;
                        if (((int) yueVar.j) == 0) {
                            yueVar.j = 4294967296L;
                        }
                        if (((int) yueVar.k) == 0) {
                            yueVar.k = 4294967296L;
                        }
                        if (((int) yueVar.l) == 0) {
                            yueVar.l = 4294967296L;
                        }
                        if (((int) yueVar.m) == 0) {
                            yueVar.m = 4294967296L;
                        }
                        kxeVar.j1();
                        ws7.e().n(kxeVar, ws7.n4);
                        ave.y1(kxeVar.j0, true, false, false, true, false);
                        ave.o();
                        ws7.e().k(ws7.C4, kxeVar.j0, Boolean.valueOf(kxeVar.k0), null, -1);
                        kxeVar.finishFragment();
                        break;
                    }
                } else if (kxeVar.Z0(true)) {
                    kxeVar.X0(false);
                    break;
                }
                break;
            case 27:
                uxe uxeVar = (uxe) this.b;
                if (i != -1) {
                    if (i == 1) {
                        uxeVar.l0();
                        break;
                    }
                } else {
                    uxeVar.finishFragment();
                    break;
                }
                break;
            case 28:
                if (i == -1) {
                    ((xz7) this.b).finishFragment();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ((a4f) this.b).finishFragment();
                    break;
                }
                break;
        }
    }
}

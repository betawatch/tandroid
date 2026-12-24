// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fy8 extends ai9 {
    public final Context c;
    public final /* synthetic */ PrivacySettingsActivity d;

    public fy8(PrivacySettingsActivity privacySettingsActivity, Context context) {
        this.d = privacySettingsActivity;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int b = cj9Var.b();
        PrivacySettingsActivity privacySettingsActivity = this.d;
        i = privacySettingsActivity.passcodeRow;
        if (b != i) {
            i2 = privacySettingsActivity.passwordRow;
            if (b != i2) {
                i3 = privacySettingsActivity.passkeysRow;
                if (b != i3) {
                    i4 = privacySettingsActivity.blockedRow;
                    if (b != i4 && b != privacySettingsActivity.s) {
                        i5 = privacySettingsActivity.secretWebpageRow;
                        if (b != i5) {
                            i6 = privacySettingsActivity.webSessionsRow;
                            if (b != i6 && (b != privacySettingsActivity.n || privacySettingsActivity.getContactsController().t(1))) {
                                i7 = privacySettingsActivity.lastSeenRow;
                                if (b != i7 || privacySettingsActivity.getContactsController().t(0)) {
                                    i8 = privacySettingsActivity.callsRow;
                                    if (b != i8 || privacySettingsActivity.getContactsController().t(2)) {
                                        i9 = privacySettingsActivity.profilePhotoRow;
                                        if (b != i9 || privacySettingsActivity.getContactsController().t(4)) {
                                            i10 = privacySettingsActivity.bioRow;
                                            if (b != i10 || privacySettingsActivity.getContactsController().t(9)) {
                                                i11 = privacySettingsActivity.musicRow;
                                                if (b != i11 || privacySettingsActivity.getContactsController().t(14)) {
                                                    i12 = privacySettingsActivity.birthdayRow;
                                                    if (b != i12 || privacySettingsActivity.getContactsController().t(11)) {
                                                        i13 = privacySettingsActivity.giftsRow;
                                                        if (b != i13 || privacySettingsActivity.getContactsController().t(12)) {
                                                            i14 = privacySettingsActivity.forwardsRow;
                                                            if (b != i14 || privacySettingsActivity.getContactsController().t(5)) {
                                                                i15 = privacySettingsActivity.phoneNumberRow;
                                                                if (b != i15 || privacySettingsActivity.getContactsController().t(6)) {
                                                                    i16 = privacySettingsActivity.voicesRow;
                                                                    if (b != i16 || privacySettingsActivity.getContactsController().t(8)) {
                                                                        i17 = privacySettingsActivity.noncontactsRow;
                                                                        if (b != i17) {
                                                                            i18 = privacySettingsActivity.deleteAccountRow;
                                                                            if (b == i18 && privacySettingsActivity.getContactsController().H == 2) {
                                                                                return true;
                                                                            }
                                                                            i19 = privacySettingsActivity.newChatsRow;
                                                                            if (b != i19 || privacySettingsActivity.getContactsController().G != 2) {
                                                                                i20 = privacySettingsActivity.emailLoginRow;
                                                                                if (b != i20) {
                                                                                    i21 = privacySettingsActivity.paymentsClearRow;
                                                                                    if (b != i21) {
                                                                                        i22 = privacySettingsActivity.secretMapRow;
                                                                                        if (b != i22) {
                                                                                            i23 = privacySettingsActivity.contactsSyncRow;
                                                                                            if (b != i23 && b != privacySettingsActivity.H) {
                                                                                                i24 = privacySettingsActivity.contactsDeleteRow;
                                                                                                if (b != i24) {
                                                                                                    i25 = privacySettingsActivity.contactsSuggestRow;
                                                                                                    if (b != i25) {
                                                                                                        i26 = privacySettingsActivity.autoDeleteMesages;
                                                                                                        if (b != i26 && b != privacySettingsActivity.I) {
                                                                                                            return false;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // gi9
    public final int b() {
        return this.d.P;
    }

    @Override // gi9
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        PrivacySettingsActivity privacySettingsActivity = this.d;
        if (i == privacySettingsActivity.H) {
            return 0;
        }
        i2 = privacySettingsActivity.lastSeenRow;
        if (i == i2) {
            return 0;
        }
        i3 = privacySettingsActivity.phoneNumberRow;
        if (i == i3) {
            return 0;
        }
        i4 = privacySettingsActivity.deleteAccountRow;
        if (i == i4) {
            return 0;
        }
        i5 = privacySettingsActivity.webSessionsRow;
        if (i == i5 || i == privacySettingsActivity.n) {
            return 0;
        }
        i6 = privacySettingsActivity.paymentsClearRow;
        if (i == i6) {
            return 0;
        }
        i7 = privacySettingsActivity.secretMapRow;
        if (i == i7) {
            return 0;
        }
        i8 = privacySettingsActivity.contactsDeleteRow;
        if (i == i8 || i == privacySettingsActivity.I) {
            return 0;
        }
        if (i == privacySettingsActivity.h || i == privacySettingsActivity.F || i == privacySettingsActivity.r || i == privacySettingsActivity.w || i == privacySettingsActivity.O || i == privacySettingsActivity.J || i == privacySettingsActivity.M || i == privacySettingsActivity.y) {
            return 1;
        }
        if (i == 0 || i == privacySettingsActivity.E || i == privacySettingsActivity.f || i == privacySettingsActivity.N || i == privacySettingsActivity.G || i == privacySettingsActivity.L || i == privacySettingsActivity.x) {
            return 2;
        }
        i9 = privacySettingsActivity.secretWebpageRow;
        if (i == i9) {
            return 3;
        }
        i10 = privacySettingsActivity.contactsSyncRow;
        if (i == i10) {
            return 3;
        }
        i11 = privacySettingsActivity.contactsSuggestRow;
        if (i == i11) {
            return 3;
        }
        i12 = privacySettingsActivity.newChatsRow;
        if (i == i12) {
            return 3;
        }
        if (i == privacySettingsActivity.K) {
            return 4;
        }
        i13 = privacySettingsActivity.autoDeleteMesages;
        if (i == i13 || i == privacySettingsActivity.s) {
            return 5;
        }
        i14 = privacySettingsActivity.emailLoginRow;
        if (i == i14) {
            return 5;
        }
        i15 = privacySettingsActivity.passwordRow;
        if (i == i15) {
            return 5;
        }
        i16 = privacySettingsActivity.passkeysRow;
        if (i == i16) {
            return 5;
        }
        i17 = privacySettingsActivity.passcodeRow;
        if (i == i17) {
            return 5;
        }
        i18 = privacySettingsActivity.blockedRow;
        return i == i18 ? 5 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z;
        int i18;
        String M0;
        boolean z2;
        int i19;
        boolean z3;
        String B0;
        String B02;
        String B03;
        String B04;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        String str;
        String str2;
        String str3;
        int i30;
        String str4;
        boolean z4;
        String str5;
        String str6;
        String c0;
        int i31 = cj9Var.f;
        byte b = 16;
        String str7 = null;
        boolean z5 = false;
        if (i31 == 0) {
            boolean z6 = cj9Var.a.getTag() != null && ((Integer) cj9Var.a.getTag()).intValue() == i;
            cj9Var.a.setTag(Integer.valueOf(i));
            fzb fzbVar = (fzb) cj9Var.a;
            fzbVar.setBetterLayout(true);
            i2 = this.d.webSessionsRow;
            if (i == i2) {
                fzbVar.b(wi6.M0(2131742285, "WebSessionsTitle"), false);
            } else {
                i3 = this.d.phoneNumberRow;
                PrivacySettingsActivity privacySettingsActivity = this.d;
                if (i == i3) {
                    if (privacySettingsActivity.getContactsController().t(6)) {
                        z3 = true;
                        b = 30;
                    } else {
                        str7 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 6);
                        z3 = false;
                    }
                    fzbVar.c(wi6.M0(2131746384, "PrivacyPhone"), str7, false, true);
                } else {
                    i4 = privacySettingsActivity.lastSeenRow;
                    PrivacySettingsActivity privacySettingsActivity2 = this.d;
                    if (i == i4) {
                        if (privacySettingsActivity2.getContactsController().t(0)) {
                            z3 = true;
                            b = 30;
                        } else {
                            str7 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 0);
                            z3 = false;
                        }
                        fzbVar.c(wi6.M0(2131746409, "PrivacyLastSeen"), str7, false, true);
                    } else {
                        if (i == privacySettingsActivity2.n) {
                            if (privacySettingsActivity2.getContactsController().t(1)) {
                                B04 = null;
                                z = true;
                                b = 30;
                            } else {
                                B04 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 1);
                                z = false;
                            }
                            fzbVar.c(wi6.M0(2131746411, null), B04, false, false);
                        } else {
                            i5 = privacySettingsActivity2.callsRow;
                            PrivacySettingsActivity privacySettingsActivity3 = this.d;
                            if (i == i5) {
                                if (privacySettingsActivity3.getContactsController().t(2)) {
                                    z3 = true;
                                    b = 30;
                                } else {
                                    str7 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 2);
                                    z3 = false;
                                }
                                fzbVar.c(wi6.M0(2131752571, "Calls"), str7, false, true);
                            } else {
                                i6 = privacySettingsActivity3.profilePhotoRow;
                                PrivacySettingsActivity privacySettingsActivity4 = this.d;
                                if (i == i6) {
                                    if (privacySettingsActivity4.getContactsController().t(4)) {
                                        z3 = true;
                                        b = 30;
                                    } else {
                                        str7 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 4);
                                        z3 = false;
                                    }
                                    fzbVar.c(wi6.M0(2131746371, "PrivacyProfilePhoto"), str7, false, true);
                                } else {
                                    i7 = privacySettingsActivity4.bioRow;
                                    PrivacySettingsActivity privacySettingsActivity5 = this.d;
                                    if (i == i7) {
                                        if (privacySettingsActivity5.getContactsController().t(9)) {
                                            z3 = true;
                                            b = 30;
                                        } else {
                                            str7 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 9);
                                            z3 = false;
                                        }
                                        fzbVar.c(wi6.M0(2131746461, "PrivacyBio"), str7, false, true);
                                    } else {
                                        i8 = privacySettingsActivity5.musicRow;
                                        PrivacySettingsActivity privacySettingsActivity6 = this.d;
                                        if (i == i8) {
                                            if (privacySettingsActivity6.getContactsController().t(14)) {
                                                B03 = null;
                                                z = true;
                                                b = 30;
                                            } else {
                                                B03 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 14);
                                                z = false;
                                            }
                                            fzbVar.c(wi6.M0(2131746398, null), B03, false, true);
                                        } else {
                                            i9 = privacySettingsActivity6.birthdayRow;
                                            PrivacySettingsActivity privacySettingsActivity7 = this.d;
                                            if (i == i9) {
                                                if (privacySettingsActivity7.getContactsController().t(11)) {
                                                    B02 = null;
                                                    z = true;
                                                    b = 30;
                                                } else {
                                                    B02 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 11);
                                                    z = false;
                                                }
                                                fzbVar.c(wi6.M0(2131746454, null), B02, false, true);
                                            } else {
                                                i10 = privacySettingsActivity7.giftsRow;
                                                PrivacySettingsActivity privacySettingsActivity8 = this.d;
                                                if (i == i10) {
                                                    if (privacySettingsActivity8.getContactsController().t(12)) {
                                                        B0 = null;
                                                        z = true;
                                                        b = 30;
                                                    } else {
                                                        B0 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 12);
                                                        z = false;
                                                    }
                                                    fzbVar.c(wi6.M0(2131746423, null), B0, false, true);
                                                } else {
                                                    i11 = privacySettingsActivity8.forwardsRow;
                                                    PrivacySettingsActivity privacySettingsActivity9 = this.d;
                                                    if (i == i11) {
                                                        if (privacySettingsActivity9.getContactsController().t(5)) {
                                                            z3 = true;
                                                            b = 30;
                                                        } else {
                                                            str7 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 5);
                                                            z3 = false;
                                                        }
                                                        fzbVar.c(wi6.M0(2131746431, "PrivacyForwards"), str7, false, true);
                                                    } else {
                                                        i12 = privacySettingsActivity9.voicesRow;
                                                        PrivacySettingsActivity privacySettingsActivity10 = this.d;
                                                        int i32 = 2131747346;
                                                        if (i == i12) {
                                                            if (privacySettingsActivity10.getContactsController().t(8)) {
                                                                M0 = null;
                                                                z2 = true;
                                                                b = 30;
                                                            } else {
                                                                M0 = !this.d.getUserConfig().p() ? wi6.M0(2131747346, null) : PrivacySettingsActivity.B0(this.d.getAccountInstance(), 8);
                                                                z2 = false;
                                                            }
                                                            SpannableStringBuilder A0 = this.d.A0(wi6.M0(2131746352, null));
                                                            i19 = this.d.noncontactsRow;
                                                            fzbVar.c(A0, M0, false, i19 != -1);
                                                            r1c.s(fzbVar.getValueImageView(), p0c.g6, null, PorterDuff.Mode.MULTIPLY);
                                                            z5 = z2;
                                                        } else {
                                                            i13 = privacySettingsActivity10.noncontactsRow;
                                                            PrivacySettingsActivity privacySettingsActivity11 = this.d;
                                                            if (i == i13) {
                                                                if (privacySettingsActivity11.Z) {
                                                                    i32 = 2131751735;
                                                                } else if (privacySettingsActivity11.Y) {
                                                                    i32 = 2131751734;
                                                                }
                                                                String M02 = wi6.M0(i32, null);
                                                                CharSequence A02 = (!this.d.getMessagesController().n4.C2.f || this.d.getMessagesController().n4.Z1.f) ? this.d.A0(wi6.M0(2131746404, null)) : wi6.M0(2131746404, null);
                                                                i18 = this.d.musicRow;
                                                                fzbVar.c(A02, M02, false, i18 != -1);
                                                            } else if (i == privacySettingsActivity11.H) {
                                                                fzbVar.b(wi6.M0(2131743714, "TelegramPassport"), true);
                                                            } else {
                                                                i14 = privacySettingsActivity11.deleteAccountRow;
                                                                PrivacySettingsActivity privacySettingsActivity12 = this.d;
                                                                if (i == i14) {
                                                                    if (privacySettingsActivity12.getContactsController().H != 2) {
                                                                        z = true;
                                                                    } else {
                                                                        int i33 = this.d.getContactsController().I;
                                                                        str7 = i33 <= 182 ? wi6.G(i33 / 30, "Months", new Object[0]) : i33 == 365 ? wi6.G(12, "Months", new Object[0]) : i33 == 548 ? wi6.G(18, "Months", new Object[0]) : i33 == 730 ? wi6.G(24, "Months", new Object[0]) : i33 > 30 ? wi6.G((int) Math.round(i33 / 30.0d), "Months", new Object[0]) : wi6.G(i33, "Days", new Object[0]);
                                                                        z = false;
                                                                    }
                                                                    fzbVar.c(wi6.M0(2131751551, "DeleteAccountIfAwayFor3"), str7, this.d.R, false);
                                                                    this.d.R = false;
                                                                } else {
                                                                    i15 = privacySettingsActivity12.paymentsClearRow;
                                                                    if (i == i15) {
                                                                        fzbVar.b(wi6.M0(2131746391, "PrivacyPaymentsClear"), true);
                                                                    } else {
                                                                        PrivacySettingsActivity privacySettingsActivity13 = this.d;
                                                                        if (i == privacySettingsActivity13.I) {
                                                                            fzbVar.b(wi6.M0(2131746456, null), true);
                                                                        } else {
                                                                            i16 = privacySettingsActivity13.secretMapRow;
                                                                            if (i == i16) {
                                                                                int i34 = hqa.j0;
                                                                                fzbVar.c(wi6.M0(2131748358, "MapPreviewProvider"), i34 != 0 ? i34 != 1 ? i34 != 2 ? wi6.M0(2131748353, "MapPreviewProviderYandex") : wi6.M0(2131748356, "MapPreviewProviderNobody") : wi6.M0(2131748357, "MapPreviewProviderGoogle") : wi6.M0(2131748355, "MapPreviewProviderTelegram"), this.d.S, true);
                                                                                this.d.S = false;
                                                                            } else {
                                                                                i17 = this.d.contactsDeleteRow;
                                                                                if (i == i17) {
                                                                                    fzbVar.b(wi6.M0(2131743773, "SyncContactsDelete"), true);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z5 = z;
                    }
                }
                z5 = z3;
            }
            fzbVar.r = z5;
            fzbVar.E = b;
            if (z6) {
                fzbVar.F = true;
            } else {
                fzbVar.y = z5 ? 1.0f : 0.0f;
            }
            fzbVar.invalidate();
            return;
        }
        if (i31 == 1) {
            wxb wxbVar = (wxb) cj9Var.a;
            PrivacySettingsActivity privacySettingsActivity14 = this.d;
            if (i == privacySettingsActivity14.F) {
                wxbVar.setText(wi6.M0(2131751553, "DeleteAccountHelp"));
                return;
            }
            if (i == privacySettingsActivity14.r) {
                wxbVar.setText(wi6.M0(2131749053, "GroupsAndChannelsHelp"));
                return;
            }
            if (i == privacySettingsActivity14.w) {
                wxbVar.setText(wi6.M0(2131745136, "SessionsSettingsInfo"));
                return;
            }
            if (i == privacySettingsActivity14.O) {
                wxbVar.setText(wi6.M0(2131745273, "SecretWebPageInfo"));
                return;
            }
            if (i == privacySettingsActivity14.J) {
                wxbVar.setText(wi6.M0(2131746443, "PrivacyBotsInfo"));
                return;
            }
            if (i == privacySettingsActivity14.h) {
                wxbVar.setText(wi6.M0(2131746410, null));
                return;
            } else if (i == privacySettingsActivity14.M) {
                wxbVar.setText(wi6.M0(2131743887, "SuggestContactsInfo"));
                return;
            } else {
                if (i == privacySettingsActivity14.y) {
                    wxbVar.setText(wi6.M0(2131754155, "ArchiveAndMuteInfo"));
                    return;
                }
                return;
            }
        }
        if (i31 == 2) {
            jm5 jm5Var = (jm5) cj9Var.a;
            PrivacySettingsActivity privacySettingsActivity15 = this.d;
            if (i == privacySettingsActivity15.f) {
                jm5Var.setText(wi6.M0(2131746363, "PrivacyTitle"));
                return;
            }
            if (i == 0) {
                jm5Var.setText(wi6.M0(2131745266, "SecurityTitle"));
                return;
            }
            if (i == privacySettingsActivity15.E) {
                jm5Var.setText(wi6.M0(2131751474, "DeleteMyAccount"));
                return;
            }
            if (i == privacySettingsActivity15.N) {
                jm5Var.setText(wi6.M0(2131745285, "SecretChat"));
                return;
            }
            if (i == privacySettingsActivity15.G) {
                jm5Var.setText(wi6.M0(2131746444, "PrivacyBots"));
                return;
            } else if (i == privacySettingsActivity15.L) {
                jm5Var.setText(wi6.M0(2131751736, "Contacts"));
                return;
            } else {
                if (i == privacySettingsActivity15.x) {
                    jm5Var.setText(wi6.M0(2131747947, "NewChatsFromNonContacts"));
                    return;
                }
                return;
            }
        }
        if (i31 == 3) {
            kxb kxbVar = (kxb) cj9Var.a;
            i20 = this.d.secretWebpageRow;
            if (i == i20) {
                kxbVar.f(wi6.M0(2131745274, "SecretWebPage"), this.d.getMessagesController().B2 == 1, false);
                return;
            }
            i21 = this.d.contactsSyncRow;
            if (i == i21) {
                kxbVar.f(wi6.M0(2131743775, "SyncContacts"), this.d.U, true);
                return;
            }
            i22 = this.d.contactsSuggestRow;
            if (i == i22) {
                kxbVar.f(wi6.M0(2131743889, "SuggestContacts"), this.d.W, false);
                return;
            }
            i23 = this.d.newChatsRow;
            if (i == i23) {
                kxbVar.f(wi6.M0(2131754156, "ArchiveAndMute"), this.d.X, false);
                return;
            }
            return;
        }
        if (i31 == 5) {
            View view = cj9Var.a;
            gxb gxbVar = (gxb) view;
            boolean z7 = view.getTag() != null && ((Integer) cj9Var.a.getTag()).intValue() == i;
            cj9Var.a.setTag(Integer.valueOf(i));
            gxbVar.setPrioritizeTitleOverValue(false);
            i24 = this.d.autoDeleteMesages;
            PrivacySettingsActivity privacySettingsActivity16 = this.d;
            if (i == i24) {
                int i35 = privacySettingsActivity16.getUserConfig().q0;
                if (i35 == -1) {
                    c0 = null;
                    z5 = true;
                } else {
                    c0 = i35 > 0 ? wi6.c0(i35 * 60) : wi6.M0(2131747032, "PasswordOff");
                }
                gxbVar.u(wi6.M0(2131753836, "AutoDeleteMessages"), c0, true, R.drawable.msg2_autodelete, true);
            } else {
                String str8 = "";
                if (i == privacySettingsActivity16.s) {
                    if (privacySettingsActivity16.b0.i0() != 0) {
                        str6 = String.format(wi6.D0().y, "%d", Integer.valueOf(this.d.b0.i0()));
                    } else if (this.d.getMessagesController().a == 0) {
                        z5 = true;
                        str6 = str8;
                    } else {
                        str6 = String.format(wi6.D0().y, "%d", Integer.valueOf(this.d.getMessagesController().a));
                    }
                    this.d.getMessagesController().a = this.d.b0.i0();
                    gxbVar.u(wi6.M0(2131745135, null), str6, true, R.drawable.msg2_devices, false);
                } else {
                    i25 = privacySettingsActivity16.emailLoginRow;
                    PrivacySettingsActivity privacySettingsActivity17 = this.d;
                    if (i == i25) {
                        TL_account.Password password = privacySettingsActivity17.d;
                        if (password == null) {
                            z4 = true;
                            str5 = str8;
                        } else {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(password.login_email_pattern);
                            int indexOf = this.d.d.login_email_pattern.indexOf(42);
                            int lastIndexOf = this.d.d.login_email_pattern.lastIndexOf(42);
                            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                gzb gzbVar = new gzb();
                                gzbVar.a |= 256;
                                gzbVar.b = indexOf;
                                int i36 = lastIndexOf + 1;
                                gzbVar.c = i36;
                                valueOf.setSpan(new hzb(gzbVar, 0), indexOf, i36, 0);
                            }
                            z4 = false;
                            str5 = valueOf;
                        }
                        gxbVar.setPrioritizeTitleOverValue(true);
                        String M03 = wi6.M0(2131751158, null);
                        gxbVar.y = gxbVar.getDefaultImageLeft();
                        gxbVar.s = gxbVar.c(false);
                        xxa xxaVar = gxbVar.a;
                        xxaVar.l(M03, false);
                        xxaVar.i(null);
                        xxa xxaVar2 = gxbVar.d;
                        xxaVar2.setVisibility(0);
                        xxaVar2.l(str5, false);
                        gxbVar.c.setVisibility(8);
                        gxbVar.h.setVisibility(8);
                        fd9 fd9Var = gxbVar.e;
                        fd9Var.setVisibility(0);
                        fd9Var.setTranslationX(0.0f);
                        fd9Var.setTranslationY(0.0f);
                        fd9Var.setPadding(0, bm.M(7.0f), 0, 0);
                        fd9Var.setImageResource(R.drawable.msg2_email);
                        gxbVar.r = true;
                        gxbVar.setWillNotDraw(false);
                        Switch r1 = gxbVar.f;
                        if (r1 != null) {
                            r1.setVisibility(8);
                        }
                        om omVar = gxbVar.M;
                        if (omVar != null) {
                            omVar.g(null, false);
                        }
                        z5 = z4;
                    } else {
                        i26 = privacySettingsActivity17.passwordRow;
                        PrivacySettingsActivity privacySettingsActivity18 = this.d;
                        if (i == i26) {
                            TL_account.Password password2 = privacySettingsActivity18.d;
                            int i37 = R.drawable.menu_2sv;
                            if (password2 == null) {
                                i30 = R.drawable.menu_2sv;
                                z5 = true;
                                str4 = str8;
                            } else {
                                if (password2.has_password) {
                                    String M04 = wi6.M0(2131747031, null);
                                    i37 = R.drawable.menu_2sv_on;
                                    str3 = M04;
                                } else {
                                    str3 = wi6.M0(2131747032, null);
                                }
                                i30 = i37;
                                str4 = str3;
                            }
                            gxbVar.u(wi6.M0(2131743415, null), str4, true, i30, true);
                        } else {
                            i27 = privacySettingsActivity18.passkeysRow;
                            PrivacySettingsActivity privacySettingsActivity19 = this.d;
                            if (i == i27) {
                                ArrayList arrayList = privacySettingsActivity19.e;
                                if (arrayList == null) {
                                    z5 = true;
                                    str2 = str8;
                                } else if (arrayList.size() == 1 && gxbVar.c.getPaint().measureText(((TL_account.Passkey) this.d.e.get(0)).name) < bm.q.x / 3.0f) {
                                    str2 = ((TL_account.Passkey) this.d.e.get(0)).name;
                                } else if (this.d.e.size() > 0) {
                                    str2 = this.d.e.size() + "";
                                } else {
                                    str2 = wi6.M0(2131747032, null);
                                }
                                gxbVar.u(wi6.M0(2131747244, null), str2, true, R.drawable.msg2_permissions, true);
                            } else {
                                i28 = privacySettingsActivity19.passcodeRow;
                                if (i == i28) {
                                    gxbVar.u(wi6.M0(2131747250, null), hqa.q.length() != 0 ? wi6.M0(2131747031, null) : wi6.M0(2131747032, null), true, R.drawable.msg2_secret, true);
                                } else {
                                    i29 = this.d.blockedRow;
                                    if (i == i29) {
                                        int i38 = this.d.getMessagesController().A0;
                                        if (i38 == 0) {
                                            str = wi6.M0(2131753668, "BlockedEmpty");
                                        } else if (i38 > 0) {
                                            str = String.format(wi6.D0().y, "%d", Integer.valueOf(i38));
                                        } else {
                                            z5 = true;
                                            str = str8;
                                        }
                                        gxbVar.u(wi6.M0(2131753667, "BlockedUsers"), str, true, R.drawable.msg2_block2, true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            gxbVar.h(16, z5, z7);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return new lh9(i != 0 ? i != 1 ? i != 2 ? i != 4 ? i != 5 ? new kxb(context) : new gxb(context) : new aoa(context, (nu9) null) : new jm5(context) : new wxb(context) : new fzb(context));
    }
}

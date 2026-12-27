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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q39 extends on9 {
    public final Context c;
    public final /* synthetic */ PrivacySettingsActivity d;

    public q39(PrivacySettingsActivity privacySettingsActivity, Context context) {
        this.d = privacySettingsActivity;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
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
        int b = qo9Var.b();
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
                                                                            if (b == i18 && privacySettingsActivity.getContactsController().K == 2) {
                                                                                return true;
                                                                            }
                                                                            i19 = privacySettingsActivity.newChatsRow;
                                                                            if (b != i19 || privacySettingsActivity.getContactsController().J != 2) {
                                                                                i20 = privacySettingsActivity.emailLoginRow;
                                                                                if (b != i20) {
                                                                                    i21 = privacySettingsActivity.paymentsClearRow;
                                                                                    if (b != i21) {
                                                                                        i22 = privacySettingsActivity.secretMapRow;
                                                                                        if (b != i22) {
                                                                                            i23 = privacySettingsActivity.contactsSyncRow;
                                                                                            if (b != i23 && b != privacySettingsActivity.K) {
                                                                                                i24 = privacySettingsActivity.contactsDeleteRow;
                                                                                                if (b != i24) {
                                                                                                    i25 = privacySettingsActivity.contactsSuggestRow;
                                                                                                    if (b != i25) {
                                                                                                        i26 = privacySettingsActivity.autoDeleteMesages;
                                                                                                        if (b != i26 && b != privacySettingsActivity.L) {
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

    @Override // un9
    public final int b() {
        return this.d.S;
    }

    @Override // un9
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
        if (i == privacySettingsActivity.K) {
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
        if (i == i8 || i == privacySettingsActivity.L) {
            return 0;
        }
        if (i == privacySettingsActivity.h || i == privacySettingsActivity.I || i == privacySettingsActivity.r || i == privacySettingsActivity.w || i == privacySettingsActivity.R || i == privacySettingsActivity.M || i == privacySettingsActivity.P || i == privacySettingsActivity.y) {
            return 1;
        }
        if (i == 0 || i == privacySettingsActivity.H || i == privacySettingsActivity.f || i == privacySettingsActivity.Q || i == privacySettingsActivity.J || i == privacySettingsActivity.O || i == privacySettingsActivity.x) {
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
        if (i == privacySettingsActivity.N) {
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
    @Override // un9
    public final void t(qo9 qo9Var, int i) {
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
        String I0;
        String I02;
        String I03;
        String I04;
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
        int i31 = qo9Var.f;
        byte b = 16;
        String str7 = null;
        boolean z5 = false;
        if (i31 == 0) {
            boolean z6 = qo9Var.a.getTag() != null && ((Integer) qo9Var.a.getTag()).intValue() == i;
            qo9Var.a.setTag(Integer.valueOf(i));
            wod wodVar = (wod) qo9Var.a;
            wodVar.setBetterLayout(true);
            i2 = this.d.webSessionsRow;
            if (i == i2) {
                wodVar.b(oo6.M0(2131742257, "WebSessionsTitle"), false);
            } else {
                i3 = this.d.phoneNumberRow;
                PrivacySettingsActivity privacySettingsActivity = this.d;
                if (i == i3) {
                    if (privacySettingsActivity.getContactsController().t(6)) {
                        z3 = true;
                        b = 30;
                    } else {
                        str7 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 6);
                        z3 = false;
                    }
                    wodVar.c(oo6.M0(2131746356, "PrivacyPhone"), str7, false, true);
                } else {
                    i4 = privacySettingsActivity.lastSeenRow;
                    PrivacySettingsActivity privacySettingsActivity2 = this.d;
                    if (i == i4) {
                        if (privacySettingsActivity2.getContactsController().t(0)) {
                            z3 = true;
                            b = 30;
                        } else {
                            str7 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 0);
                            z3 = false;
                        }
                        wodVar.c(oo6.M0(2131746381, "PrivacyLastSeen"), str7, false, true);
                    } else {
                        if (i == privacySettingsActivity2.n) {
                            if (privacySettingsActivity2.getContactsController().t(1)) {
                                I04 = null;
                                z = true;
                                b = 30;
                            } else {
                                I04 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 1);
                                z = false;
                            }
                            wodVar.c(oo6.M0(2131746383, null), I04, false, false);
                        } else {
                            i5 = privacySettingsActivity2.callsRow;
                            PrivacySettingsActivity privacySettingsActivity3 = this.d;
                            if (i == i5) {
                                if (privacySettingsActivity3.getContactsController().t(2)) {
                                    z3 = true;
                                    b = 30;
                                } else {
                                    str7 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 2);
                                    z3 = false;
                                }
                                wodVar.c(oo6.M0(2131752539, "Calls"), str7, false, true);
                            } else {
                                i6 = privacySettingsActivity3.profilePhotoRow;
                                PrivacySettingsActivity privacySettingsActivity4 = this.d;
                                if (i == i6) {
                                    if (privacySettingsActivity4.getContactsController().t(4)) {
                                        z3 = true;
                                        b = 30;
                                    } else {
                                        str7 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 4);
                                        z3 = false;
                                    }
                                    wodVar.c(oo6.M0(2131746343, "PrivacyProfilePhoto"), str7, false, true);
                                } else {
                                    i7 = privacySettingsActivity4.bioRow;
                                    PrivacySettingsActivity privacySettingsActivity5 = this.d;
                                    if (i == i7) {
                                        if (privacySettingsActivity5.getContactsController().t(9)) {
                                            z3 = true;
                                            b = 30;
                                        } else {
                                            str7 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 9);
                                            z3 = false;
                                        }
                                        wodVar.c(oo6.M0(2131746433, "PrivacyBio"), str7, false, true);
                                    } else {
                                        i8 = privacySettingsActivity5.musicRow;
                                        PrivacySettingsActivity privacySettingsActivity6 = this.d;
                                        if (i == i8) {
                                            if (privacySettingsActivity6.getContactsController().t(14)) {
                                                I03 = null;
                                                z = true;
                                                b = 30;
                                            } else {
                                                I03 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 14);
                                                z = false;
                                            }
                                            wodVar.c(oo6.M0(2131746370, null), I03, false, true);
                                        } else {
                                            i9 = privacySettingsActivity6.birthdayRow;
                                            PrivacySettingsActivity privacySettingsActivity7 = this.d;
                                            if (i == i9) {
                                                if (privacySettingsActivity7.getContactsController().t(11)) {
                                                    I02 = null;
                                                    z = true;
                                                    b = 30;
                                                } else {
                                                    I02 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 11);
                                                    z = false;
                                                }
                                                wodVar.c(oo6.M0(2131746426, null), I02, false, true);
                                            } else {
                                                i10 = privacySettingsActivity7.giftsRow;
                                                PrivacySettingsActivity privacySettingsActivity8 = this.d;
                                                if (i == i10) {
                                                    if (privacySettingsActivity8.getContactsController().t(12)) {
                                                        I0 = null;
                                                        z = true;
                                                        b = 30;
                                                    } else {
                                                        I0 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 12);
                                                        z = false;
                                                    }
                                                    wodVar.c(oo6.M0(2131746395, null), I0, false, true);
                                                } else {
                                                    i11 = privacySettingsActivity8.forwardsRow;
                                                    PrivacySettingsActivity privacySettingsActivity9 = this.d;
                                                    if (i == i11) {
                                                        if (privacySettingsActivity9.getContactsController().t(5)) {
                                                            z3 = true;
                                                            b = 30;
                                                        } else {
                                                            str7 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 5);
                                                            z3 = false;
                                                        }
                                                        wodVar.c(oo6.M0(2131746403, "PrivacyForwards"), str7, false, true);
                                                    } else {
                                                        i12 = privacySettingsActivity9.voicesRow;
                                                        PrivacySettingsActivity privacySettingsActivity10 = this.d;
                                                        int i32 = 2131747318;
                                                        if (i == i12) {
                                                            if (privacySettingsActivity10.getContactsController().t(8)) {
                                                                M0 = null;
                                                                z2 = true;
                                                                b = 30;
                                                            } else {
                                                                M0 = !this.d.getUserConfig().p() ? oo6.M0(2131747318, null) : PrivacySettingsActivity.I0(this.d.getAccountInstance(), 8);
                                                                z2 = false;
                                                            }
                                                            SpannableStringBuilder H0 = this.d.H0(oo6.M0(2131746324, null));
                                                            i19 = this.d.noncontactsRow;
                                                            wodVar.c(H0, M0, false, i19 != -1);
                                                            hrd.s(wodVar.getValueImageView(), fqd.g6, null, PorterDuff.Mode.MULTIPLY);
                                                            z5 = z2;
                                                        } else {
                                                            i13 = privacySettingsActivity10.noncontactsRow;
                                                            PrivacySettingsActivity privacySettingsActivity11 = this.d;
                                                            if (i == i13) {
                                                                if (privacySettingsActivity11.c0) {
                                                                    i32 = 2131751702;
                                                                } else if (privacySettingsActivity11.b0) {
                                                                    i32 = 2131751701;
                                                                }
                                                                String M02 = oo6.M0(i32, null);
                                                                CharSequence H02 = (!this.d.getMessagesController().r4.D2.f || this.d.getMessagesController().r4.a2.f) ? this.d.H0(oo6.M0(2131746376, null)) : oo6.M0(2131746376, null);
                                                                i18 = this.d.musicRow;
                                                                wodVar.c(H02, M02, false, i18 != -1);
                                                            } else if (i == privacySettingsActivity11.K) {
                                                                wodVar.b(oo6.M0(2131743686, "TelegramPassport"), true);
                                                            } else {
                                                                i14 = privacySettingsActivity11.deleteAccountRow;
                                                                PrivacySettingsActivity privacySettingsActivity12 = this.d;
                                                                if (i == i14) {
                                                                    if (privacySettingsActivity12.getContactsController().K != 2) {
                                                                        z = true;
                                                                    } else {
                                                                        int i33 = this.d.getContactsController().L;
                                                                        str7 = i33 <= 182 ? oo6.G(i33 / 30, "Months", new Object[0]) : i33 == 365 ? oo6.G(12, "Months", new Object[0]) : i33 == 548 ? oo6.G(18, "Months", new Object[0]) : i33 == 730 ? oo6.G(24, "Months", new Object[0]) : i33 > 30 ? oo6.G((int) Math.round(i33 / 30.0d), "Months", new Object[0]) : oo6.G(i33, "Days", new Object[0]);
                                                                        z = false;
                                                                    }
                                                                    wodVar.c(oo6.M0(2131751518, "DeleteAccountIfAwayFor3"), str7, this.d.U, false);
                                                                    this.d.U = false;
                                                                } else {
                                                                    i15 = privacySettingsActivity12.paymentsClearRow;
                                                                    if (i == i15) {
                                                                        wodVar.b(oo6.M0(2131746363, "PrivacyPaymentsClear"), true);
                                                                    } else {
                                                                        PrivacySettingsActivity privacySettingsActivity13 = this.d;
                                                                        if (i == privacySettingsActivity13.L) {
                                                                            wodVar.b(oo6.M0(2131746428, null), true);
                                                                        } else {
                                                                            i16 = privacySettingsActivity13.secretMapRow;
                                                                            if (i == i16) {
                                                                                int i34 = pwa.j0;
                                                                                wodVar.c(oo6.M0(2131748328, "MapPreviewProvider"), i34 != 0 ? i34 != 1 ? i34 != 2 ? oo6.M0(2131748323, "MapPreviewProviderYandex") : oo6.M0(2131748326, "MapPreviewProviderNobody") : oo6.M0(2131748327, "MapPreviewProviderGoogle") : oo6.M0(2131748325, "MapPreviewProviderTelegram"), this.d.V, true);
                                                                                this.d.V = false;
                                                                            } else {
                                                                                i17 = this.d.contactsDeleteRow;
                                                                                if (i == i17) {
                                                                                    wodVar.b(oo6.M0(2131743745, "SyncContactsDelete"), true);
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
            wodVar.r = z5;
            wodVar.H = b;
            if (z6) {
                wodVar.I = true;
            } else {
                wodVar.y = z5 ? 1.0f : 0.0f;
            }
            wodVar.invalidate();
            return;
        }
        if (i31 == 1) {
            ond ondVar = (ond) qo9Var.a;
            PrivacySettingsActivity privacySettingsActivity14 = this.d;
            if (i == privacySettingsActivity14.I) {
                ondVar.setText(oo6.M0(2131751520, "DeleteAccountHelp"));
                return;
            }
            if (i == privacySettingsActivity14.r) {
                ondVar.setText(oo6.M0(2131749023, "GroupsAndChannelsHelp"));
                return;
            }
            if (i == privacySettingsActivity14.w) {
                ondVar.setText(oo6.M0(2131745108, "SessionsSettingsInfo"));
                return;
            }
            if (i == privacySettingsActivity14.R) {
                ondVar.setText(oo6.M0(2131745245, "SecretWebPageInfo"));
                return;
            }
            if (i == privacySettingsActivity14.M) {
                ondVar.setText(oo6.M0(2131746415, "PrivacyBotsInfo"));
                return;
            }
            if (i == privacySettingsActivity14.h) {
                ondVar.setText(oo6.M0(2131746382, null));
                return;
            } else if (i == privacySettingsActivity14.P) {
                ondVar.setText(oo6.M0(2131743859, "SuggestContactsInfo"));
                return;
            } else {
                if (i == privacySettingsActivity14.y) {
                    ondVar.setText(oo6.M0(2131754123, "ArchiveAndMuteInfo"));
                    return;
                }
                return;
            }
        }
        if (i31 == 2) {
            mr5 mr5Var = (mr5) qo9Var.a;
            PrivacySettingsActivity privacySettingsActivity15 = this.d;
            if (i == privacySettingsActivity15.f) {
                mr5Var.setText(oo6.M0(2131746335, "PrivacyTitle"));
                return;
            }
            if (i == 0) {
                mr5Var.setText(oo6.M0(2131745238, "SecurityTitle"));
                return;
            }
            if (i == privacySettingsActivity15.H) {
                mr5Var.setText(oo6.M0(2131751441, "DeleteMyAccount"));
                return;
            }
            if (i == privacySettingsActivity15.Q) {
                mr5Var.setText(oo6.M0(2131745257, "SecretChat"));
                return;
            }
            if (i == privacySettingsActivity15.J) {
                mr5Var.setText(oo6.M0(2131746416, "PrivacyBots"));
                return;
            } else if (i == privacySettingsActivity15.O) {
                mr5Var.setText(oo6.M0(2131751703, "Contacts"));
                return;
            } else {
                if (i == privacySettingsActivity15.x) {
                    mr5Var.setText(oo6.M0(2131747919, "NewChatsFromNonContacts"));
                    return;
                }
                return;
            }
        }
        if (i31 == 3) {
            cnd cndVar = (cnd) qo9Var.a;
            i20 = this.d.secretWebpageRow;
            if (i == i20) {
                cndVar.f(oo6.M0(2131745246, "SecretWebPage"), this.d.getMessagesController().E2 == 1, false);
                return;
            }
            i21 = this.d.contactsSyncRow;
            if (i == i21) {
                cndVar.f(oo6.M0(2131743747, "SyncContacts"), this.d.X, true);
                return;
            }
            i22 = this.d.contactsSuggestRow;
            if (i == i22) {
                cndVar.f(oo6.M0(2131743861, "SuggestContacts"), this.d.Z, false);
                return;
            }
            i23 = this.d.newChatsRow;
            if (i == i23) {
                cndVar.f(oo6.M0(2131754124, "ArchiveAndMute"), this.d.a0, false);
                return;
            }
            return;
        }
        if (i31 == 5) {
            View view = qo9Var.a;
            ymd ymdVar = (ymd) view;
            boolean z7 = view.getTag() != null && ((Integer) qo9Var.a.getTag()).intValue() == i;
            qo9Var.a.setTag(Integer.valueOf(i));
            ymdVar.setPrioritizeTitleOverValue(false);
            i24 = this.d.autoDeleteMesages;
            PrivacySettingsActivity privacySettingsActivity16 = this.d;
            if (i == i24) {
                int i35 = privacySettingsActivity16.getUserConfig().t0;
                if (i35 == -1) {
                    c0 = null;
                    z5 = true;
                } else {
                    c0 = i35 > 0 ? oo6.c0(i35 * 60) : oo6.M0(2131747004, "PasswordOff");
                }
                ymdVar.u(oo6.M0(2131753804, "AutoDeleteMessages"), c0, true, R.drawable.msg2_autodelete, true);
            } else {
                String str8 = "";
                if (i == privacySettingsActivity16.s) {
                    if (privacySettingsActivity16.e0.q0() != 0) {
                        str6 = String.format(oo6.D0().y, "%d", Integer.valueOf(this.d.e0.q0()));
                    } else if (this.d.getMessagesController().a == 0) {
                        z5 = true;
                        str6 = str8;
                    } else {
                        str6 = String.format(oo6.D0().y, "%d", Integer.valueOf(this.d.getMessagesController().a));
                    }
                    this.d.getMessagesController().a = this.d.e0.q0();
                    ymdVar.u(oo6.M0(2131745107, null), str6, true, R.drawable.msg2_devices, false);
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
                                xod xodVar = new xod();
                                xodVar.a |= 256;
                                xodVar.b = indexOf;
                                int i36 = lastIndexOf + 1;
                                xodVar.c = i36;
                                valueOf.setSpan(new yod(xodVar, 0), indexOf, i36, 0);
                            }
                            z4 = false;
                            str5 = valueOf;
                        }
                        ymdVar.setPrioritizeTitleOverValue(true);
                        String M03 = oo6.M0(2131751125, null);
                        ymdVar.y = ymdVar.getDefaultImageLeft();
                        ymdVar.s = ymdVar.c(false);
                        j4b j4bVar = ymdVar.a;
                        j4bVar.l(M03, false);
                        j4bVar.i(null);
                        j4b j4bVar2 = ymdVar.d;
                        j4bVar2.setVisibility(0);
                        j4bVar2.l(str5, false);
                        ymdVar.c.setVisibility(8);
                        ymdVar.h.setVisibility(8);
                        ti9 ti9Var = ymdVar.e;
                        ti9Var.setVisibility(0);
                        ti9Var.setTranslationX(0.0f);
                        ti9Var.setTranslationY(0.0f);
                        ti9Var.setPadding(0, an.M(7.0f), 0, 0);
                        ti9Var.setImageResource(R.drawable.msg2_email);
                        ymdVar.r = true;
                        ymdVar.setWillNotDraw(false);
                        Switch r1 = ymdVar.f;
                        if (r1 != null) {
                            r1.setVisibility(8);
                        }
                        nn nnVar = ymdVar.P;
                        if (nnVar != null) {
                            nnVar.g(null, false);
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
                                    String M04 = oo6.M0(2131747003, null);
                                    i37 = R.drawable.menu_2sv_on;
                                    str3 = M04;
                                } else {
                                    str3 = oo6.M0(2131747004, null);
                                }
                                i30 = i37;
                                str4 = str3;
                            }
                            ymdVar.u(oo6.M0(2131743387, null), str4, true, i30, true);
                        } else {
                            i27 = privacySettingsActivity18.passkeysRow;
                            PrivacySettingsActivity privacySettingsActivity19 = this.d;
                            if (i == i27) {
                                ArrayList arrayList = privacySettingsActivity19.e;
                                if (arrayList == null) {
                                    z5 = true;
                                    str2 = str8;
                                } else if (arrayList.size() == 1 && ymdVar.c.getPaint().measureText(((e5c) this.d.e.get(0)).name) < an.q.x / 3.0f) {
                                    str2 = ((e5c) this.d.e.get(0)).name;
                                } else if (this.d.e.size() > 0) {
                                    str2 = this.d.e.size() + "";
                                } else {
                                    str2 = oo6.M0(2131747004, null);
                                }
                                ymdVar.u(oo6.M0(2131747216, null), str2, true, R.drawable.msg2_permissions, true);
                            } else {
                                i28 = privacySettingsActivity19.passcodeRow;
                                if (i == i28) {
                                    ymdVar.u(oo6.M0(2131747222, null), pwa.q.length() != 0 ? oo6.M0(2131747003, null) : oo6.M0(2131747004, null), true, R.drawable.msg2_secret, true);
                                } else {
                                    i29 = this.d.blockedRow;
                                    if (i == i29) {
                                        int i38 = this.d.getMessagesController().D0;
                                        if (i38 == 0) {
                                            str = oo6.M0(2131753636, "BlockedEmpty");
                                        } else if (i38 > 0) {
                                            str = String.format(oo6.D0().y, "%d", Integer.valueOf(i38));
                                        } else {
                                            z5 = true;
                                            str = str8;
                                        }
                                        ymdVar.u(oo6.M0(2131753635, "BlockedUsers"), str, true, R.drawable.msg2_block2, true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ymdVar.h(16, z5, z7);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return new zm9(i != 0 ? i != 1 ? i != 2 ? i != 4 ? i != 5 ? new cnd(context) : new ymd(context) : new iua(context, (dd9) null) : new mr5(context) : new ond(context) : new wod(context));
    }
}

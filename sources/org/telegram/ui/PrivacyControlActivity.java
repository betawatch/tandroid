package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_setGlobalPrivacySettings;
import org.telegram.tlgen.TLMethod_account_setPrivacy;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class PrivacyControlActivity extends org.telegram.ui.ActionBar.e implements r28, h06 {
    public yg0 A0;
    public xy2 B0;
    public TLRPC.PhotoSize C0;
    public TLRPC.Photo D0;
    public SpannableString E0;
    public boolean F0;
    public boolean G0;
    public final int H;
    public boolean H0;
    public final boolean[] I;
    public boolean I0;
    public final boolean[] J;
    public boolean J0;
    public final boolean[] K;
    public boolean K0;
    public ArrayList L;
    public boolean L0;
    public ArrayList M;
    public boolean M0;
    public byte N;
    public boolean N0;
    public byte O;
    public boolean O0;
    public long P;
    public boolean P0;
    public long Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public boolean S0;
    public int T;
    public int T0;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public r39 a;
    public int a0;
    public y3b b;
    public int b0;
    public un9 c;
    public int c0;
    private int currentPhotoForRestRow;
    public s39 d;
    public int d0;
    public ss5 e;
    public int e0;
    private int everybodyRow;
    public final int[] f;
    public int f0;
    public int g0;
    private int giftTypesHeaderRow;
    public byte h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public byte n;
    public int n0;
    private int nobodyRow;
    public int o0;
    public int p0;
    private int photoForRestRow;
    private int priceRow;
    public int q0;
    public final ArrayList r;
    public int r0;
    private int readRow;
    public final ArrayList s;
    public int s0;
    private int setBirthdayRow;
    private int showGiftIconRow;
    public int t0;
    public int u0;
    public int v0;
    public final boolean[] w;
    public int w0;
    public final boolean[] x;
    public final i06 x0;
    public final boolean[] y;
    public vi9 y0;
    public w3c z0;

    public PrivacyControlActivity(int i, boolean z) {
        super(null);
        TLRPC.PhotoSize y;
        this.f = new int[2];
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new boolean[4];
        this.x = new boolean[4];
        this.y = new boolean[4];
        this.I = new boolean[4];
        this.J = new boolean[4];
        this.K = new boolean[4];
        this.Q = 10L;
        this.T0 = 4;
        this.H = i;
        if (z) {
            h03.r(this.currentAccount).D(false);
        }
        if (i == 4) {
            i06 i06Var = new i06(0, true, true);
            this.x0 = i06Var;
            i06Var.a = this;
            i06Var.b = this;
            TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().n);
            if (!lvc.s(c2) || (y = mk4.y(c2.fallback_photo.sizes, 1000, false, null, false)) == null) {
                return;
            }
            this.C0 = y;
            this.D0 = c2.fallback_photo;
        }
    }

    @Override // h06
    public final boolean C() {
        return false;
    }

    public final void F0() {
        final AtomicInteger atomicInteger;
        byte b = 12;
        final byte b2 = 1;
        int i = this.H;
        if (i == 10) {
            boolean[] zArr = {true, false};
            if (this.N == 3) {
                ArrayList arrayList = this.r;
                Collections.sort(arrayList);
                Collections.sort(this.L);
                if (!arrayList.equals(this.L)) {
                    zArr[0] = false;
                    TLMethod_account_setPrivacy tLMethod_account_setPrivacy = new TLMethod_account_setPrivacy();
                    tLMethod_account_setPrivacy.key = new TLRPC.TL_inputPrivacyKeyNoPaidMessages();
                    tLMethod_account_setPrivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowContacts());
                    if (this.N != 0 && this.L.size() > 0) {
                        TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = new TLRPC.TL_inputPrivacyValueAllowUsers();
                        TLRPC.TL_inputPrivacyValueAllowChatParticipants tL_inputPrivacyValueAllowChatParticipants = new TLRPC.TL_inputPrivacyValueAllowChatParticipants();
                        for (int i2 = 0; i2 < this.L.size(); i2++) {
                            Long l = (Long) this.L.get(i2);
                            long longValue = l.longValue();
                            if (im3.D(longValue)) {
                                TLRPC.User b22 = cq7.w1(this.currentAccount).b2(l);
                                if (b22 != null) {
                                    tL_inputPrivacyValueAllowUsers.users.add(cq7.w1(this.currentAccount).u1(b22));
                                }
                            } else {
                                tL_inputPrivacyValueAllowChatParticipants.chats.add(Long.valueOf(-longValue));
                            }
                        }
                        tLMethod_account_setPrivacy.rules.add(tL_inputPrivacyValueAllowUsers);
                        tLMethod_account_setPrivacy.rules.add(tL_inputPrivacyValueAllowChatParticipants);
                    }
                    getConnectionsManager().sendRequest(tLMethod_account_setPrivacy, new ao7(this, zArr, b));
                }
            }
            TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings = new TLMethod_account_setGlobalPrivacySettings();
            tLMethod_account_setGlobalPrivacySettings.settings = new TLRPC.TL_globalPrivacySettings();
            TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().b0;
            if (globalPrivacySettings != null) {
                TLRPC.GlobalPrivacySettings globalPrivacySettings2 = tLMethod_account_setGlobalPrivacySettings.settings;
                globalPrivacySettings2.flags = globalPrivacySettings.flags;
                globalPrivacySettings2.disallowed_stargifts = globalPrivacySettings.disallowed_stargifts;
                globalPrivacySettings2.archive_and_mute_new_noncontact_peers = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
                globalPrivacySettings2.noncontact_peers_paid_stars = globalPrivacySettings.noncontact_peers_paid_stars;
                globalPrivacySettings2.keep_archived_folders = globalPrivacySettings.keep_archived_folders;
                globalPrivacySettings2.keep_archived_unmuted = globalPrivacySettings.keep_archived_unmuted;
                globalPrivacySettings2.hide_read_marks = globalPrivacySettings.hide_read_marks;
            }
            byte b3 = this.N;
            TLRPC.GlobalPrivacySettings globalPrivacySettings3 = tLMethod_account_setGlobalPrivacySettings.settings;
            if (b3 == 3) {
                globalPrivacySettings3.flags |= 32;
                globalPrivacySettings3.noncontact_peers_paid_stars = this.Q;
                globalPrivacySettings3.new_noncontact_peers_require_premium = false;
            } else {
                globalPrivacySettings3.flags |= 32;
                globalPrivacySettings3.noncontact_peers_paid_stars = 0L;
                globalPrivacySettings3.new_noncontact_peers_require_premium = b3 == 2;
            }
            getConnectionsManager().sendRequest(tLMethod_account_setGlobalPrivacySettings, new vw0((Object) this, (Object) zArr, (Object) globalPrivacySettings, (Object) tLMethod_account_setGlobalPrivacySettings, (byte) 16));
            return;
        }
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        TLMethod_account_setPrivacy tLMethod_account_setPrivacy2 = new TLMethod_account_setPrivacy();
        if (i == 6) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyPhoneNumber();
            if (this.N == 1) {
                TLMethod_account_setPrivacy tLMethod_account_setPrivacy3 = new TLMethod_account_setPrivacy();
                tLMethod_account_setPrivacy3.key = new TLRPC.TL_inputPrivacyKeyAddedByPhone();
                byte b4 = this.O;
                ArrayList<TLRPC.InputPrivacyRule> arrayList2 = tLMethod_account_setPrivacy3.rules;
                if (b4 == 0) {
                    arrayList2.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                } else {
                    arrayList2.add(new TLRPC.TL_inputPrivacyValueAllowContacts());
                }
                atomicInteger2.incrementAndGet();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_setPrivacy3, new RequestDelegate(this) { // from class: f39
                    public final /* synthetic */ PrivacyControlActivity b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                final byte b5 = 0;
                                final PrivacyControlActivity privacyControlActivity = this.b;
                                final AtomicInteger atomicInteger3 = atomicInteger2;
                                cn.g3(new Runnable() { // from class: k39
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        AtomicInteger atomicInteger4 = atomicInteger3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                        switch (b6) {
                                            case 0:
                                                privacyControlActivity2.M0(tL_error2, tLObject2, atomicInteger4);
                                                break;
                                            default:
                                                privacyControlActivity2.N0(tL_error2, tLObject2, atomicInteger4);
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b6 = 1;
                                final PrivacyControlActivity privacyControlActivity2 = this.b;
                                final AtomicInteger atomicInteger4 = atomicInteger2;
                                cn.g3(new Runnable() { // from class: k39
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        AtomicInteger atomicInteger42 = atomicInteger4;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                        switch (b62) {
                                            case 0:
                                                privacyControlActivity22.M0(tL_error2, tLObject2, atomicInteger42);
                                                break;
                                            default:
                                                privacyControlActivity22.N0(tL_error2, tLObject2, atomicInteger42);
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                }, 2);
            }
        } else if (i == 5) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyForwards();
        } else if (i == 4) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyProfilePhoto();
        } else if (i == 9) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyAbout();
        } else if (i == 14) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeySavedMusic();
        } else if (i == 3) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyPhoneP2P();
        } else if (i == 2) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyPhoneCall();
        } else if (i == 1) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyChatInvite();
        } else if (i == 8) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyVoiceMessages();
        } else if (i == 11) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyBirthday();
        } else if (i == 12) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyStarGiftsAutoSave();
        } else {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
        }
        if (this.N != 0 && this.L.size() > 0) {
            TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers2 = new TLRPC.TL_inputPrivacyValueAllowUsers();
            TLRPC.TL_inputPrivacyValueAllowChatParticipants tL_inputPrivacyValueAllowChatParticipants2 = new TLRPC.TL_inputPrivacyValueAllowChatParticipants();
            for (int i3 = 0; i3 < this.L.size(); i3++) {
                Long l2 = (Long) this.L.get(i3);
                long longValue2 = l2.longValue();
                if (im3.D(longValue2)) {
                    TLRPC.User b23 = cq7.w1(this.currentAccount).b2(l2);
                    if (b23 != null) {
                        tL_inputPrivacyValueAllowUsers2.users.add(cq7.w1(this.currentAccount).u1(b23));
                    }
                } else {
                    tL_inputPrivacyValueAllowChatParticipants2.chats.add(Long.valueOf(-longValue2));
                }
            }
            tLMethod_account_setPrivacy2.rules.add(tL_inputPrivacyValueAllowUsers2);
            tLMethod_account_setPrivacy2.rules.add(tL_inputPrivacyValueAllowChatParticipants2);
        }
        if (this.N != 1 && this.M.size() > 0) {
            TLRPC.TL_inputPrivacyValueDisallowUsers tL_inputPrivacyValueDisallowUsers = new TLRPC.TL_inputPrivacyValueDisallowUsers();
            TLRPC.TL_inputPrivacyValueDisallowChatParticipants tL_inputPrivacyValueDisallowChatParticipants = new TLRPC.TL_inputPrivacyValueDisallowChatParticipants();
            for (int i4 = 0; i4 < this.M.size(); i4++) {
                Long l3 = (Long) this.M.get(i4);
                long longValue3 = l3.longValue();
                if (im3.D(longValue3)) {
                    TLRPC.User b24 = getMessagesController().b2(l3);
                    if (b24 != null) {
                        tL_inputPrivacyValueDisallowUsers.users.add(getMessagesController().u1(b24));
                    }
                } else {
                    tL_inputPrivacyValueDisallowChatParticipants.chats.add(Long.valueOf(-longValue3));
                }
            }
            tLMethod_account_setPrivacy2.rules.add(tL_inputPrivacyValueDisallowUsers);
            tLMethod_account_setPrivacy2.rules.add(tL_inputPrivacyValueDisallowChatParticipants);
        }
        byte b5 = this.N;
        if (b5 == 0) {
            tLMethod_account_setPrivacy2.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
        } else if (b5 == 1) {
            tLMethod_account_setPrivacy2.rules.add(new TLRPC.TL_inputPrivacyValueDisallowAll());
        } else if (b5 == 2) {
            tLMethod_account_setPrivacy2.rules.add(new TLRPC.TL_inputPrivacyValueAllowContacts());
        }
        byte b6 = this.N;
        if (b6 != 0) {
            if (this.I[b6 != 2 ? (byte) 1 : (byte) 0]) {
                tLMethod_account_setPrivacy2.rules.add(new TLRPC.TL_inputPrivacyValueAllowPremium());
            }
        }
        byte b7 = this.N;
        if (this.J[b7]) {
            ArrayList<TLRPC.InputPrivacyRule> arrayList3 = tLMethod_account_setPrivacy2.rules;
            if (b7 == 0) {
                arrayList3.add(new TLRPC.TL_inputPrivacyValueDisallowBots());
            } else {
                arrayList3.add(new TLRPC.TL_inputPrivacyValueAllowBots());
            }
        }
        atomicInteger2.incrementAndGet();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_setPrivacy2, new RequestDelegate(this) { // from class: f39
            public final /* synthetic */ PrivacyControlActivity b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                switch (b2) {
                    case 0:
                        final byte b52 = 0;
                        final PrivacyControlActivity privacyControlActivity = this.b;
                        final AtomicInteger atomicInteger3 = atomicInteger2;
                        cn.g3(new Runnable() { // from class: k39
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b62 = b52;
                                AtomicInteger atomicInteger42 = atomicInteger3;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                switch (b62) {
                                    case 0:
                                        privacyControlActivity22.M0(tL_error2, tLObject2, atomicInteger42);
                                        break;
                                    default:
                                        privacyControlActivity22.N0(tL_error2, tLObject2, atomicInteger42);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b62 = 1;
                        final PrivacyControlActivity privacyControlActivity2 = this.b;
                        final AtomicInteger atomicInteger4 = atomicInteger2;
                        cn.g3(new Runnable() { // from class: k39
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b622 = b62;
                                AtomicInteger atomicInteger42 = atomicInteger4;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                switch (b622) {
                                    case 0:
                                        privacyControlActivity22.M0(tL_error2, tLObject2, atomicInteger42);
                                        break;
                                    default:
                                        privacyControlActivity22.N0(tL_error2, tLObject2, atomicInteger42);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        }, 2);
        if (i != 0 || this.G0 == this.F0) {
            atomicInteger = atomicInteger2;
        } else {
            atomicInteger2.incrementAndGet();
            final TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings2 = new TLMethod_account_setGlobalPrivacySettings();
            tLMethod_account_setGlobalPrivacySettings2.settings = new TLRPC.TL_globalPrivacySettings();
            final TLRPC.GlobalPrivacySettings globalPrivacySettings4 = getContactsController().b0;
            TLRPC.GlobalPrivacySettings globalPrivacySettings5 = tLMethod_account_setGlobalPrivacySettings2.settings;
            globalPrivacySettings5.archive_and_mute_new_noncontact_peers = globalPrivacySettings4.archive_and_mute_new_noncontact_peers;
            globalPrivacySettings5.keep_archived_folders = globalPrivacySettings4.keep_archived_folders;
            globalPrivacySettings5.keep_archived_unmuted = globalPrivacySettings4.keep_archived_unmuted;
            globalPrivacySettings5.new_noncontact_peers_require_premium = globalPrivacySettings4.new_noncontact_peers_require_premium;
            globalPrivacySettings5.noncontact_peers_paid_stars = globalPrivacySettings4.noncontact_peers_paid_stars;
            globalPrivacySettings5.hide_read_marks = this.G0;
            globalPrivacySettings5.display_gifts_button = globalPrivacySettings4.display_gifts_button;
            atomicInteger = atomicInteger2;
            final byte b8 = 0;
            getConnectionsManager().sendRequest(tLMethod_account_setGlobalPrivacySettings2, new RequestDelegate(this) { // from class: g39
                public final /* synthetic */ PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b8) {
                        case 0:
                            final byte b9 = 0;
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final TLRPC.GlobalPrivacySettings globalPrivacySettings6 = globalPrivacySettings4;
                            final TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings3 = tLMethod_account_setGlobalPrivacySettings2;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            cn.g3(new Runnable() { // from class: h39
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TLRPC.UserFull c2;
                                    byte b10 = b9;
                                    AtomicInteger atomicInteger4 = atomicInteger3;
                                    TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings4 = tLMethod_account_setGlobalPrivacySettings3;
                                    TLRPC.GlobalPrivacySettings globalPrivacySettings7 = globalPrivacySettings6;
                                    PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                    switch (b10) {
                                        case 0:
                                            boolean z = tLMethod_account_setGlobalPrivacySettings4.settings.hide_read_marks;
                                            privacyControlActivity2.F0 = z;
                                            globalPrivacySettings7.hide_read_marks = z;
                                            if (atomicInteger4.decrementAndGet() == 0) {
                                                privacyControlActivity2.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (globalPrivacySettings7.display_gifts_button != tLMethod_account_setGlobalPrivacySettings4.settings.display_gifts_button && (c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = tLMethod_account_setGlobalPrivacySettings4.settings.display_gifts_button;
                                                privacyControlActivity2.getMessagesStorage().p2(c2, false);
                                            }
                                            boolean z2 = tLMethod_account_setGlobalPrivacySettings4.settings.display_gifts_button;
                                            privacyControlActivity2.H0 = z2;
                                            globalPrivacySettings7.display_gifts_button = z2;
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = globalPrivacySettings7.disallowed_stargifts;
                                            if (disallowedGiftsSettings == null) {
                                                disallowedGiftsSettings = new TLRPC.DisallowedGiftsSettings();
                                                globalPrivacySettings7.disallowed_stargifts = disallowedGiftsSettings;
                                            }
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2 = tLMethod_account_setGlobalPrivacySettings4.settings.disallowed_stargifts;
                                            if (disallowedGiftsSettings2 != null) {
                                                globalPrivacySettings7.flags |= 64;
                                                boolean z3 = disallowedGiftsSettings2.disallow_unlimited_stargifts;
                                                disallowedGiftsSettings.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity2.J0 = !z3;
                                                boolean z4 = disallowedGiftsSettings2.disallow_limited_stargifts;
                                                disallowedGiftsSettings.disallow_limited_stargifts = z4;
                                                privacyControlActivity2.L0 = !z4;
                                                boolean z5 = disallowedGiftsSettings2.disallow_unique_stargifts;
                                                disallowedGiftsSettings.disallow_unique_stargifts = z5;
                                                privacyControlActivity2.N0 = !z5;
                                                boolean z6 = disallowedGiftsSettings2.disallow_stargifts_from_channels;
                                                disallowedGiftsSettings.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity2.P0 = !z6;
                                                boolean z7 = disallowedGiftsSettings2.disallow_premium_gifts;
                                                disallowedGiftsSettings.disallow_premium_gifts = z7;
                                                privacyControlActivity2.R0 = !z7;
                                            }
                                            if (atomicInteger4.decrementAndGet() == 0) {
                                                privacyControlActivity2.J0();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b10 = 1;
                            final PrivacyControlActivity privacyControlActivity2 = this.b;
                            final TLRPC.GlobalPrivacySettings globalPrivacySettings7 = globalPrivacySettings4;
                            final TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings4 = tLMethod_account_setGlobalPrivacySettings2;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            cn.g3(new Runnable() { // from class: h39
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TLRPC.UserFull c2;
                                    byte b102 = b10;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings42 = tLMethod_account_setGlobalPrivacySettings4;
                                    TLRPC.GlobalPrivacySettings globalPrivacySettings72 = globalPrivacySettings7;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b102) {
                                        case 0:
                                            boolean z = tLMethod_account_setGlobalPrivacySettings42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z;
                                            globalPrivacySettings72.hide_read_marks = z;
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (globalPrivacySettings72.display_gifts_button != tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().p2(c2, false);
                                            }
                                            boolean z2 = tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z2;
                                            globalPrivacySettings72.display_gifts_button = z2;
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = globalPrivacySettings72.disallowed_stargifts;
                                            if (disallowedGiftsSettings == null) {
                                                disallowedGiftsSettings = new TLRPC.DisallowedGiftsSettings();
                                                globalPrivacySettings72.disallowed_stargifts = disallowedGiftsSettings;
                                            }
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2 = tLMethod_account_setGlobalPrivacySettings42.settings.disallowed_stargifts;
                                            if (disallowedGiftsSettings2 != null) {
                                                globalPrivacySettings72.flags |= 64;
                                                boolean z3 = disallowedGiftsSettings2.disallow_unlimited_stargifts;
                                                disallowedGiftsSettings.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity22.J0 = !z3;
                                                boolean z4 = disallowedGiftsSettings2.disallow_limited_stargifts;
                                                disallowedGiftsSettings.disallow_limited_stargifts = z4;
                                                privacyControlActivity22.L0 = !z4;
                                                boolean z5 = disallowedGiftsSettings2.disallow_unique_stargifts;
                                                disallowedGiftsSettings.disallow_unique_stargifts = z5;
                                                privacyControlActivity22.N0 = !z5;
                                                boolean z6 = disallowedGiftsSettings2.disallow_stargifts_from_channels;
                                                disallowedGiftsSettings.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity22.P0 = !z6;
                                                boolean z7 = disallowedGiftsSettings2.disallow_premium_gifts;
                                                disallowedGiftsSettings.disallow_premium_gifts = z7;
                                                privacyControlActivity22.R0 = !z7;
                                            }
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
        }
        if (i == 12 && (this.I0 != this.H0 || this.M0 != this.L0 || this.K0 != this.J0 || this.O0 != this.N0 || this.S0 != this.R0)) {
            atomicInteger.incrementAndGet();
            final TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings3 = new TLMethod_account_setGlobalPrivacySettings();
            tLMethod_account_setGlobalPrivacySettings3.settings = new TLRPC.TL_globalPrivacySettings();
            final TLRPC.GlobalPrivacySettings globalPrivacySettings6 = getContactsController().b0;
            TLRPC.GlobalPrivacySettings globalPrivacySettings7 = tLMethod_account_setGlobalPrivacySettings3.settings;
            globalPrivacySettings7.archive_and_mute_new_noncontact_peers = globalPrivacySettings6.archive_and_mute_new_noncontact_peers;
            globalPrivacySettings7.keep_archived_folders = globalPrivacySettings6.keep_archived_folders;
            globalPrivacySettings7.keep_archived_unmuted = globalPrivacySettings6.keep_archived_unmuted;
            globalPrivacySettings7.new_noncontact_peers_require_premium = globalPrivacySettings6.new_noncontact_peers_require_premium;
            globalPrivacySettings7.noncontact_peers_paid_stars = globalPrivacySettings6.noncontact_peers_paid_stars;
            globalPrivacySettings7.hide_read_marks = globalPrivacySettings6.hide_read_marks;
            globalPrivacySettings7.display_gifts_button = this.I0;
            if (getUserConfig().p()) {
                TLRPC.GlobalPrivacySettings globalPrivacySettings8 = tLMethod_account_setGlobalPrivacySettings3.settings;
                globalPrivacySettings8.flags |= 64;
                globalPrivacySettings8.disallowed_stargifts = new TLRPC.DisallowedGiftsSettings();
                TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = tLMethod_account_setGlobalPrivacySettings3.settings.disallowed_stargifts;
                disallowedGiftsSettings.disallow_unlimited_stargifts = !this.K0;
                disallowedGiftsSettings.disallow_limited_stargifts = !this.M0;
                disallowedGiftsSettings.disallow_unique_stargifts = !this.O0;
                disallowedGiftsSettings.disallow_premium_gifts = !this.S0;
            }
            final byte b9 = 1;
            getConnectionsManager().sendRequest(tLMethod_account_setGlobalPrivacySettings3, new RequestDelegate(this) { // from class: g39
                public final /* synthetic */ PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b9) {
                        case 0:
                            final byte b92 = 0;
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final TLRPC.GlobalPrivacySettings globalPrivacySettings62 = globalPrivacySettings6;
                            final TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings32 = tLMethod_account_setGlobalPrivacySettings3;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            cn.g3(new Runnable() { // from class: h39
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TLRPC.UserFull c2;
                                    byte b102 = b92;
                                    AtomicInteger atomicInteger42 = atomicInteger3;
                                    TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings42 = tLMethod_account_setGlobalPrivacySettings32;
                                    TLRPC.GlobalPrivacySettings globalPrivacySettings72 = globalPrivacySettings62;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                    switch (b102) {
                                        case 0:
                                            boolean z = tLMethod_account_setGlobalPrivacySettings42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z;
                                            globalPrivacySettings72.hide_read_marks = z;
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (globalPrivacySettings72.display_gifts_button != tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().p2(c2, false);
                                            }
                                            boolean z2 = tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z2;
                                            globalPrivacySettings72.display_gifts_button = z2;
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2 = globalPrivacySettings72.disallowed_stargifts;
                                            if (disallowedGiftsSettings2 == null) {
                                                disallowedGiftsSettings2 = new TLRPC.DisallowedGiftsSettings();
                                                globalPrivacySettings72.disallowed_stargifts = disallowedGiftsSettings2;
                                            }
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings22 = tLMethod_account_setGlobalPrivacySettings42.settings.disallowed_stargifts;
                                            if (disallowedGiftsSettings22 != null) {
                                                globalPrivacySettings72.flags |= 64;
                                                boolean z3 = disallowedGiftsSettings22.disallow_unlimited_stargifts;
                                                disallowedGiftsSettings2.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity22.J0 = !z3;
                                                boolean z4 = disallowedGiftsSettings22.disallow_limited_stargifts;
                                                disallowedGiftsSettings2.disallow_limited_stargifts = z4;
                                                privacyControlActivity22.L0 = !z4;
                                                boolean z5 = disallowedGiftsSettings22.disallow_unique_stargifts;
                                                disallowedGiftsSettings2.disallow_unique_stargifts = z5;
                                                privacyControlActivity22.N0 = !z5;
                                                boolean z6 = disallowedGiftsSettings22.disallow_stargifts_from_channels;
                                                disallowedGiftsSettings2.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity22.P0 = !z6;
                                                boolean z7 = disallowedGiftsSettings22.disallow_premium_gifts;
                                                disallowedGiftsSettings2.disallow_premium_gifts = z7;
                                                privacyControlActivity22.R0 = !z7;
                                            }
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b10 = 1;
                            final PrivacyControlActivity privacyControlActivity2 = this.b;
                            final TLRPC.GlobalPrivacySettings globalPrivacySettings72 = globalPrivacySettings6;
                            final TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings4 = tLMethod_account_setGlobalPrivacySettings3;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            cn.g3(new Runnable() { // from class: h39
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TLRPC.UserFull c2;
                                    byte b102 = b10;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings42 = tLMethod_account_setGlobalPrivacySettings4;
                                    TLRPC.GlobalPrivacySettings globalPrivacySettings722 = globalPrivacySettings72;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b102) {
                                        case 0:
                                            boolean z = tLMethod_account_setGlobalPrivacySettings42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z;
                                            globalPrivacySettings722.hide_read_marks = z;
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (globalPrivacySettings722.display_gifts_button != tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().p2(c2, false);
                                            }
                                            boolean z2 = tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z2;
                                            globalPrivacySettings722.display_gifts_button = z2;
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2 = globalPrivacySettings722.disallowed_stargifts;
                                            if (disallowedGiftsSettings2 == null) {
                                                disallowedGiftsSettings2 = new TLRPC.DisallowedGiftsSettings();
                                                globalPrivacySettings722.disallowed_stargifts = disallowedGiftsSettings2;
                                            }
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings22 = tLMethod_account_setGlobalPrivacySettings42.settings.disallowed_stargifts;
                                            if (disallowedGiftsSettings22 != null) {
                                                globalPrivacySettings722.flags |= 64;
                                                boolean z3 = disallowedGiftsSettings22.disallow_unlimited_stargifts;
                                                disallowedGiftsSettings2.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity22.J0 = !z3;
                                                boolean z4 = disallowedGiftsSettings22.disallow_limited_stargifts;
                                                disallowedGiftsSettings2.disallow_limited_stargifts = z4;
                                                privacyControlActivity22.L0 = !z4;
                                                boolean z5 = disallowedGiftsSettings22.disallow_unique_stargifts;
                                                disallowedGiftsSettings2.disallow_unique_stargifts = z5;
                                                privacyControlActivity22.N0 = !z5;
                                                boolean z6 = disallowedGiftsSettings22.disallow_stargifts_from_channels;
                                                disallowedGiftsSettings2.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity22.P0 = !z6;
                                                boolean z7 = disallowedGiftsSettings22.disallow_premium_gifts;
                                                disallowedGiftsSettings2.disallow_premium_gifts = z7;
                                                privacyControlActivity22.R0 = !z7;
                                            }
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
        }
        if (atomicInteger.get() > 0) {
            this.b.b(true);
        }
    }

    public final boolean G0() {
        return (this.O0 || this.K0 || this.M0) ? false : true;
    }

    public final boolean H0(boolean z) {
        if (!this.b.x.f) {
            return true;
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = uo6.M0(2131743175, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131746336, null);
            alertDialog$Builder.j(uo6.M0(2131754169, null), new j39(this, b));
            alertDialog$Builder.g(uo6.M0(2131747145, null), new j39(this, (byte) 2));
            showDialog(efVar);
        }
        return false;
    }

    public final void I0() {
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        byte b;
        byte b2;
        boolean[] zArr;
        ArrayList arrayList;
        boolean[] zArr2;
        boolean[] zArr3;
        Boolean bool;
        ArrayList arrayList2 = this.r;
        int i = this.H;
        if (i == 10) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings = h03.r(this.currentAccount).b0;
            byte b3 = (globalPrivacySettings == null || !globalPrivacySettings.new_noncontact_peers_require_premium) ? (byte) 0 : (byte) 2;
            this.N = b3;
            this.h = b3;
            this.M = new ArrayList();
            this.L = new ArrayList();
            if (globalPrivacySettings == null || (globalPrivacySettings.flags & 32) == 0) {
                this.Q = 10L;
                this.P = 10L;
            } else {
                long k = Utilities.k(globalPrivacySettings.noncontact_peers_paid_stars, getMessagesController().r4.W1.f(), 1L);
                this.Q = k;
                this.P = k;
                this.N = (byte) 3;
                this.h = (byte) 3;
            }
            ArrayList v = h03.r(this.currentAccount).v(13);
            this.L = new ArrayList();
            if (v != null) {
                for (int i2 = 0; i2 < v.size(); i2++) {
                    TLRPC.PrivacyRule privacyRule = (TLRPC.PrivacyRule) v.get(i2);
                    if (privacyRule instanceof TLRPC.TL_privacyValueAllowChatParticipants) {
                        TLRPC.TL_privacyValueAllowChatParticipants tL_privacyValueAllowChatParticipants = (TLRPC.TL_privacyValueAllowChatParticipants) privacyRule;
                        int size = tL_privacyValueAllowChatParticipants.chats.size();
                        int i3 = 0;
                        while (i3 < size) {
                            i3 = u9e.f(i3, 1, -tL_privacyValueAllowChatParticipants.chats.get(i3).longValue(), this.L);
                        }
                    } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowUsers) {
                        this.L.addAll(((TLRPC.TL_privacyValueAllowUsers) privacyRule).users);
                    }
                }
            }
            arrayList2.clear();
            arrayList2.addAll(this.L);
            return;
        }
        boolean z = i == 1;
        boolean[] zArr4 = this.w;
        zArr4[0] = z;
        boolean[] zArr5 = this.I;
        zArr5[0] = z;
        zArr4[1] = false;
        zArr5[1] = false;
        boolean[] zArr6 = this.x;
        zArr6[0] = false;
        boolean[] zArr7 = this.J;
        zArr7[0] = false;
        boolean z2 = i == 12;
        zArr6[1] = z2;
        zArr7[1] = z2;
        zArr6[2] = false;
        zArr7[2] = false;
        zArr6[3] = false;
        zArr7[3] = false;
        boolean[] zArr8 = this.y;
        zArr8[0] = false;
        boolean[] zArr9 = this.K;
        zArr9[0] = false;
        boolean z3 = i == 12;
        zArr8[1] = z3;
        zArr9[1] = z3;
        zArr8[2] = false;
        zArr9[2] = false;
        zArr8[3] = false;
        zArr9[3] = false;
        this.L = new ArrayList();
        this.M = new ArrayList();
        ArrayList v2 = h03.r(this.currentAccount).v(i);
        if (v2 == null || v2.size() == 0) {
            this.N = (byte) 1;
        } else {
            Boolean bool2 = null;
            int i4 = 0;
            boolean z4 = false;
            boolean z5 = false;
            char c = 65535;
            while (i4 < v2.size()) {
                TLRPC.PrivacyRule privacyRule2 = (TLRPC.PrivacyRule) v2.get(i4);
                if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowChatParticipants) {
                    TLRPC.TL_privacyValueAllowChatParticipants tL_privacyValueAllowChatParticipants2 = (TLRPC.TL_privacyValueAllowChatParticipants) privacyRule2;
                    int size2 = tL_privacyValueAllowChatParticipants2.chats.size();
                    int i5 = 0;
                    while (true) {
                        zArr = zArr6;
                        if (i5 >= size2) {
                            break;
                        }
                        i5 = u9e.f(i5, 1, -tL_privacyValueAllowChatParticipants2.chats.get(i5).longValue(), this.L);
                        zArr6 = zArr;
                        v2 = v2;
                        tL_privacyValueAllowChatParticipants2 = tL_privacyValueAllowChatParticipants2;
                        zArr4 = zArr4;
                    }
                    arrayList = v2;
                    zArr2 = zArr4;
                } else {
                    zArr = zArr6;
                    arrayList = v2;
                    zArr2 = zArr4;
                    if (privacyRule2 instanceof TLRPC.TL_privacyValueDisallowChatParticipants) {
                        TLRPC.TL_privacyValueDisallowChatParticipants tL_privacyValueDisallowChatParticipants = (TLRPC.TL_privacyValueDisallowChatParticipants) privacyRule2;
                        int i6 = 0;
                        for (int size3 = tL_privacyValueDisallowChatParticipants.chats.size(); i6 < size3; size3 = size3) {
                            i6 = u9e.f(i6, 1, -tL_privacyValueDisallowChatParticipants.chats.get(i6).longValue(), this.M);
                            zArr5 = zArr5;
                        }
                    } else {
                        zArr3 = zArr5;
                        if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowUsers) {
                            this.L.addAll(((TLRPC.TL_privacyValueAllowUsers) privacyRule2).users);
                        } else if (privacyRule2 instanceof TLRPC.TL_privacyValueDisallowUsers) {
                            this.M.addAll(((TLRPC.TL_privacyValueDisallowUsers) privacyRule2).users);
                        } else if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowPremium) {
                            z4 = true;
                        } else {
                            if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowBots) {
                                bool = Boolean.TRUE;
                            } else if (privacyRule2 instanceof TLRPC.TL_privacyValueDisallowBots) {
                                bool = Boolean.FALSE;
                            } else {
                                boolean z6 = privacyRule2 instanceof TLRPC.TL_privacyValueAllowAll;
                                if (!z6) {
                                    boolean z7 = privacyRule2 instanceof TLRPC.TL_privacyValueDisallowAll;
                                    if (!z7 || z5) {
                                        if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowContacts) {
                                            c = 2;
                                            z5 = true;
                                        } else if (c == 65535) {
                                            if (!z6) {
                                                if (!z7 || z5) {
                                                    c = 2;
                                                }
                                            }
                                        }
                                    }
                                    c = 1;
                                }
                                c = 0;
                            }
                            bool2 = bool;
                        }
                        i4++;
                        zArr5 = zArr3;
                        zArr6 = zArr;
                        v2 = arrayList;
                        zArr4 = zArr2;
                    }
                }
                zArr3 = zArr5;
                i4++;
                zArr5 = zArr3;
                zArr6 = zArr;
                v2 = arrayList;
                zArr4 = zArr2;
            }
            boolean[] zArr10 = zArr6;
            boolean[] zArr11 = zArr4;
            boolean[] zArr12 = zArr5;
            if (c == 0 || (c == 65535 && (this.M.size() > 0 || !(bool2 == null || bool2.booleanValue())))) {
                b = 2;
                this.N = (byte) 0;
            } else {
                b = 2;
                if (c != 2) {
                    if (c != 65535 || this.M.size() <= 0 || this.L.size() <= 0) {
                        if (c != 1) {
                            b2 = (c == 65535 && (this.L.size() > 0 || (bool2 != null && bool2.booleanValue()))) ? (byte) 1 : (byte) 1;
                            b = 2;
                        }
                        this.N = b2;
                        b = 2;
                    } else {
                        b = 2;
                    }
                }
                this.N = b;
            }
            byte b4 = this.N;
            char c2 = b4 == b ? (char) 0 : (char) 1;
            zArr11[c2] = z4;
            zArr12[c2] = z4;
            boolean z8 = bool2 != null;
            zArr10[b4] = z8;
            zArr7[b4] = z8;
            zArr8[b4] = false;
            zArr9[b4] = false;
            y3b y3bVar = this.b;
            if (y3bVar != null) {
                y3bVar.a(false, false);
            }
        }
        arrayList2.clear();
        ArrayList arrayList3 = this.s;
        arrayList3.clear();
        this.h = this.N;
        arrayList2.addAll(this.L);
        arrayList3.addAll(this.M);
        if (i == 6) {
            ArrayList v3 = h03.r(this.currentAccount).v(7);
            if (v3 == null || v3.size() == 0) {
                this.O = (byte) 0;
            } else {
                int i7 = 0;
                while (true) {
                    if (i7 >= v3.size()) {
                        break;
                    }
                    TLRPC.PrivacyRule privacyRule3 = (TLRPC.PrivacyRule) v3.get(i7);
                    if (privacyRule3 instanceof TLRPC.TL_privacyValueAllowAll) {
                        this.O = (byte) 0;
                        break;
                    } else if (privacyRule3 instanceof TLRPC.TL_privacyValueDisallowAll) {
                        this.O = (byte) 2;
                        break;
                    } else {
                        if (privacyRule3 instanceof TLRPC.TL_privacyValueAllowContacts) {
                            this.O = (byte) 1;
                            break;
                        }
                        i7++;
                    }
                }
            }
            this.n = this.O;
        }
        if (i == 0) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings2 = getContactsController().b0;
            boolean z9 = globalPrivacySettings2 != null && globalPrivacySettings2.hide_read_marks;
            this.F0 = z9;
            this.G0 = z9;
        }
        if (i == 12) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings3 = getContactsController().b0;
            boolean z10 = globalPrivacySettings3 != null && globalPrivacySettings3.display_gifts_button;
            this.H0 = z10;
            this.I0 = z10;
            if (globalPrivacySettings3 == null || (disallowedGiftsSettings = globalPrivacySettings3.disallowed_stargifts) == null) {
                this.K0 = true;
                this.J0 = true;
                this.M0 = true;
                this.L0 = true;
                this.O0 = true;
                this.N0 = true;
                this.Q0 = true;
                this.P0 = true;
                this.S0 = true;
                this.R0 = true;
            } else {
                boolean z11 = !disallowedGiftsSettings.disallow_unlimited_stargifts;
                this.K0 = z11;
                this.J0 = z11;
                boolean z12 = !disallowedGiftsSettings.disallow_limited_stargifts;
                this.M0 = z12;
                this.L0 = z12;
                boolean z13 = !disallowedGiftsSettings.disallow_unique_stargifts;
                this.O0 = z13;
                this.N0 = z13;
                boolean z14 = !disallowedGiftsSettings.disallow_stargifts_from_channels;
                this.Q0 = z14;
                this.P0 = z14;
                boolean z15 = !disallowedGiftsSettings.disallow_premium_gifts;
                this.S0 = z15;
                this.R0 = z15;
            }
        }
        Y0(false);
        cn.Z3(this.c);
    }

    public final void J0() {
        TLRPC.GlobalPrivacySettings globalPrivacySettings;
        TLRPC.PrivacyRule privacyRule;
        this.b.b(false);
        byte b = 1;
        int i = this.H;
        if ((i == 10 || i == 1 || i == 2) && this.N != 0 && (globalPrivacySettings = h03.r(this.currentAccount).b0) != null && (globalPrivacySettings.new_noncontact_peers_require_premium || globalPrivacySettings.noncontact_peers_paid_stars > 0)) {
            int[] iArr = {1, 2};
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = iArr[i2];
                ArrayList v = h03.r(this.currentAccount).v(i3);
                if (i3 != i) {
                    if (v != null) {
                        int size = v.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = v.get(i4);
                            i4++;
                            TLRPC.PrivacyRule privacyRule2 = (TLRPC.PrivacyRule) obj;
                            if (TLRPC.TL_privacyValueAllowAll.class.isInstance(privacyRule2)) {
                                privacyRule = (TLRPC.PrivacyRule) TLRPC.TL_privacyValueAllowAll.class.cast(privacyRule2);
                                break;
                            }
                        }
                    }
                    privacyRule = null;
                    if (privacyRule != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                        String M0 = uo6.M0(i3 == 1 ? 2131752070 : 2131752072, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = uo6.M0(i3 == 1 ? 2131752071 : 2131752073, null);
                        alertDialog$Builder.j(uo6.M0(2131752069, null), new ri((Object) this, i3, (byte) 19));
                        alertDialog$Builder.g(uo6.M0(2131752532, null), new j39(this, b));
                        alertDialog$Builder.o();
                        return;
                    }
                }
            }
        }
        finishFragment();
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0068, code lost:
    
        if (r10.w[r3 == 2 ? 0 : 1] == r10.I[r3 == 2 ? 0 : 1]) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K0() {
        ArrayList arrayList;
        int i = this.H;
        if ((i != 0 || ((this.N == 0 && ((arrayList = this.M) == null || arrayList.isEmpty())) || this.F0 == this.G0)) && (i != 12 || (this.H0 == this.I0 && this.L0 == this.M0 && this.J0 == this.K0 && this.N0 == this.O0 && this.P0 == this.Q0 && this.R0 == this.S0))) {
            byte b = this.h;
            byte b2 = this.N;
            if (b == b2 && (i != 6 || b2 != 1 || this.n == this.O)) {
                if (b2 != 0) {
                }
                if ((i != 10 || b2 != 3 || this.Q == this.P) && this.x[b2] == this.J[b2]) {
                    ArrayList arrayList2 = this.s;
                    if (arrayList2.size() == this.M.size()) {
                        ArrayList arrayList3 = this.r;
                        if (arrayList3.size() == this.L.size()) {
                            if (i != 10 || this.N == 3) {
                                Collections.sort(arrayList3);
                                Collections.sort(this.L);
                                if (arrayList3.equals(this.L)) {
                                    Collections.sort(arrayList2);
                                    Collections.sort(this.M);
                                    if (!arrayList2.equals(this.M)) {
                                    }
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public final /* synthetic */ void L0(TLRPC.TL_error tL_error, TLObject tLObject, boolean[] zArr) {
        if (tL_error != null) {
            T0();
            return;
        }
        TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject;
        cq7.w1(this.currentAccount).p4(privacyrules.users, false);
        cq7.w1(this.currentAccount).i4(privacyrules.chats, false);
        h03.r(this.currentAccount).M(13, privacyrules.rules);
        cn.g3(new vk8(this, zArr, (byte) 27));
    }

    public final void M0(TLRPC.TL_error tL_error, TLObject tLObject, AtomicInteger atomicInteger) {
        if (tL_error != null) {
            b61.b0(this).g0(tL_error, false);
            return;
        }
        h03.r(this.currentAccount).M(7, ((TL_account.privacyRules) tLObject).rules);
        if (atomicInteger.decrementAndGet() == 0) {
            J0();
        }
    }

    public final /* synthetic */ void N0(TLRPC.TL_error tL_error, TLObject tLObject, AtomicInteger atomicInteger) {
        if (tL_error != null) {
            T0();
            return;
        }
        TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject;
        cq7.w1(this.currentAccount).p4(privacyrules.users, false);
        cq7.w1(this.currentAccount).i4(privacyrules.chats, false);
        h03.r(this.currentAccount).M(this.H, privacyrules.rules);
        if (atomicInteger.decrementAndGet() == 0) {
            J0();
        }
    }

    public final /* synthetic */ void O0() {
        TLRPC.Photo photo;
        this.C0 = null;
        this.D0 = null;
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().n);
        if (c2 == null || (photo = c2.fallback_photo) == null) {
            return;
        }
        c2.flags &= -4194305;
        c2.fallback_photo = null;
        getMessagesStorage().p2(c2, true);
        V0();
        Y0(true);
        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
        tL_inputPhoto.id = photo.id;
        tL_inputPhoto.access_hash = photo.access_hash;
        byte[] bArr = photo.file_reference;
        tL_inputPhoto.file_reference = bArr;
        if (bArr == null) {
            tL_inputPhoto.file_reference = new byte[0];
        }
        cq7.w1(this.currentAccount).k0(tL_inputPhoto);
        v28.f(this.currentAccount).k(v28.e0, new Object[0]);
    }

    public final void P0(int i, View view) {
        boolean z;
        byte b;
        sz0 sz0Var = sz0.H;
        byte b2 = 1;
        if (i == this.currentPhotoForRestRow) {
            ef efVar = el.L(getParentActivity(), uo6.M0(2131745853, null), uo6.M0(2131745854, null), uo6.M0(2131745885, null), new i39(this, b2), null).a;
            efVar.show();
            efVar.i();
            return;
        }
        byte b3 = 10;
        byte b4 = 2;
        r9 = false;
        boolean z2 = false;
        if (i == this.photoForRestRow) {
            i06 i06Var = this.x0;
            if (i06Var != null) {
                i06Var.n(false, new wd(b3), new fq8(this, b4), 0);
                this.y0.I(0);
                this.y0.L(43);
                this.z0.e.d();
                return;
            }
            return;
        }
        if (this.H == 10 && i == this.T && !getMessagesController().r4.C2.f && !getUserConfig().p()) {
            b61.b0(this).L(R.raw.star_premium_2, uo6.M0(2131747336, null), cn.W2(uo6.M0(2131747337, null)), uo6.M0(2131747338, null), new i39(this, b4)).j();
            sz0Var.a();
            int i2 = -this.T0;
            this.T0 = i2;
            cn.E3(i2, view, null);
            return;
        }
        byte b5 = 3;
        if (this.H == 8 && ((i == this.T || i == this.nobodyRow) && !getUserConfig().p())) {
            b61.b0(this).L(R.raw.star_premium_2, uo6.M0(2131747336, null), cn.W2(uo6.M0(2131747337, null)), uo6.M0(2131747338, null), new i39(this, b5)).j();
            sz0Var.a();
            int i3 = -this.T0;
            this.T0 = i3;
            cn.E3(i3, view, null);
            return;
        }
        if (i == this.nobodyRow || i == this.everybodyRow || i == this.T || i == this.l0) {
            if (this.H == 12 && G0()) {
                int i4 = -this.T0;
                this.T0 = i4;
                cn.E3(i4, view, null);
                return;
            }
            if (i == this.nobodyRow) {
                b4 = 1;
            } else if (i == this.everybodyRow) {
                b4 = 0;
            } else if (i == this.l0) {
                b4 = 3;
            }
            if (b4 == this.N) {
                return;
            }
            this.N = b4;
            u51.e();
            W0();
            Y0(true);
            return;
        }
        if (i == this.c0 || i == this.b0) {
            byte b6 = i != this.b0 ? (byte) 1 : (byte) 0;
            if (b6 != this.O) {
                this.O = b6;
                W0();
                Y0(true);
                return;
            }
            return;
        }
        if (i == this.Y || i == this.X) {
            if (this.H == 12 && G0()) {
                int i5 = -this.T0;
                this.T0 = i5;
                cn.E3(i5, view, null);
                return;
            }
            ArrayList arrayList = i == this.Y ? this.M : this.L;
            Bundle bundle = new Bundle();
            bundle.putBoolean(i == this.Y ? "isNeverShare" : "isAlwaysShare", true);
            bundle.putInt("chatAddType", this.H != 0 ? 1 : 0);
            if (i == this.X && this.H == 1) {
                bundle.putBoolean("allowPremium", true);
            }
            boolean z3 = this.H == 12 && ((b = this.N) != 1 ? !(b != 2 ? !(b == 0 && i == this.Y) : i != this.X) : i == this.X);
            bundle.putBoolean("allowMiniapps", z3);
            ap5 ap5Var = new ap5(bundle);
            if (this.H == 10) {
                ap5Var.P = uo6.M0(2131745855, null);
            }
            if (i == this.X) {
                if (this.I[this.N == 2 ? (char) 0 : (char) 1]) {
                    z = true;
                    if (z3 && this.J[this.N]) {
                        z2 = true;
                    }
                    ap5Var.B0(arrayList, z, z2);
                    ap5Var.x = new nu3(i, this, z3);
                    ap5Var.i0 = true;
                    presentFragment(ap5Var);
                    return;
                }
            }
            z = false;
            if (z3) {
                z2 = true;
            }
            ap5Var.B0(arrayList, z, z2);
            ap5Var.x = new nu3(i, this, z3);
            ap5Var.i0 = true;
            presentFragment(ap5Var);
            return;
        }
        if (i == this.g0) {
            presentFragment(new PrivacyControlActivity(3, false));
            return;
        }
        if (i == this.readRow) {
            this.G0 = !this.G0;
            W0();
            ((a4c) view).setChecked(this.G0);
            return;
        }
        if (i == this.j0) {
            presentFragment(new PremiumPreviewFragment(0, "lastseen"));
            return;
        }
        if (i == this.showGiftIconRow) {
            this.I0 = !this.I0;
            W0();
            ((a4c) view).setChecked(this.I0);
            return;
        }
        if (i == this.r0) {
            if (this.M0 && !getUserConfig().p()) {
                int i6 = -this.T0;
                this.T0 = i6;
                cn.E3(i6, view, null);
                U0();
                return;
            }
            boolean G0 = G0();
            this.M0 = !this.M0;
            W0();
            a4c a4cVar = (a4c) view;
            a4cVar.setChecked(this.M0);
            if (this.M0 && !getUserConfig().p()) {
                a4cVar.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G0 != G0()) {
                Y0(true);
                cn.Z3(this.c);
                return;
            }
            return;
        }
        if (i == this.q0) {
            if (this.K0 && !getUserConfig().p()) {
                int i7 = -this.T0;
                this.T0 = i7;
                cn.E3(i7, view, null);
                U0();
                return;
            }
            boolean G02 = G0();
            this.K0 = !this.K0;
            W0();
            a4c a4cVar2 = (a4c) view;
            a4cVar2.setChecked(this.K0);
            if (this.K0 && !getUserConfig().p()) {
                a4cVar2.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G02 != G0()) {
                Y0(true);
                cn.Z3(this.c);
                return;
            }
            return;
        }
        if (i == this.s0) {
            if (this.O0 && !getUserConfig().p()) {
                int i8 = -this.T0;
                this.T0 = i8;
                cn.E3(i8, view, null);
                U0();
                return;
            }
            boolean G03 = G0();
            this.O0 = !this.O0;
            W0();
            a4c a4cVar3 = (a4c) view;
            a4cVar3.setChecked(this.O0);
            if (this.O0 && !getUserConfig().p()) {
                a4cVar3.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G03 != G0()) {
                Y0(true);
                cn.Z3(this.c);
                return;
            }
            return;
        }
        if (i == this.t0) {
            if (this.Q0 && !getUserConfig().p()) {
                int i9 = -this.T0;
                this.T0 = i9;
                cn.E3(i9, view, null);
                U0();
                return;
            }
            boolean G04 = G0();
            this.Q0 = !this.Q0;
            W0();
            a4c a4cVar4 = (a4c) view;
            a4cVar4.setChecked(this.Q0);
            if (this.Q0 && !getUserConfig().p()) {
                a4cVar4.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G04 != G0()) {
                Y0(true);
                cn.Z3(this.c);
                return;
            }
            return;
        }
        if (i == this.u0) {
            if (this.S0 && !getUserConfig().p()) {
                int i10 = -this.T0;
                this.T0 = i10;
                cn.E3(i10, view, null);
                U0();
                return;
            }
            boolean G05 = G0();
            this.S0 = !this.S0;
            W0();
            a4c a4cVar5 = (a4c) view;
            a4cVar5.setChecked(this.S0);
            if (this.S0 && !getUserConfig().p()) {
                a4cVar5.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G05 != G0()) {
                Y0(true);
                cn.Z3(this.c);
            }
        }
    }

    public final void Q0(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().n);
            c2.flags |= TLObject.FLAG_22;
            c2.fallback_photo = tL_photos_photo.photo;
            getMessagesStorage().p2(c2, true);
            v28.f(this.currentAccount).k(v28.e0, new Object[0]);
            TLRPC.PhotoSize y = mk4.y(tL_photos_photo.photo.sizes, 100, false, null, false);
            TLRPC.PhotoSize y2 = mk4.y(tL_photos_photo.photo.sizes, 1000, false, null, false);
            if (y != null && this.C0 != null) {
                mk4.I(this.currentAccount);
                File M = mk4.M(y, null, true, true);
                mk4.I(this.currentAccount);
                mk4.M(this.C0, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.C0.location.volume_id);
                sb.append("_");
                String j = bxb.j(sb, this.C0.location.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                sz5.z().P(j, bxb.j(sb2, y.location.local_id, "@50_50"), tz5.e(y.location));
            }
            if (y2 == null || this.C0 == null) {
                return;
            }
            mk4.I(this.currentAccount);
            File M2 = mk4.M(y2, null, true, true);
            mk4.I(this.currentAccount);
            mk4.M(this.C0.location, null, true, true).renameTo(M2);
        }
    }

    public final void R0() {
        if (getParentActivity() == null) {
            return;
        }
        int i = this.H;
        if (i == 10 && this.N == 3 && !getUserConfig().p()) {
            showDialog(new a19((org.telegram.ui.ActionBar.e) this, 27, true));
            return;
        }
        if (this.N != 0 && i == 0 && !getUserConfig().p()) {
            SharedPreferences g1 = cq7.g1();
            if (!g1.getBoolean("privacyAlertShowed", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                ef efVar = alertDialog$Builder.a;
                if (i == 1) {
                    efVar.X = uo6.M0(2131742227, null);
                } else {
                    efVar.X = uo6.M0(2131751608, null);
                }
                efVar.V = uo6.M0(R.string.AppName, null);
                alertDialog$Builder.j(uo6.M0(2131747396, null), new nk8((Object) this, (Object) g1, (byte) 14));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                showDialog(efVar);
                return;
            }
        }
        F0();
    }

    public final void S0() {
        s39 s39Var;
        s39 s39Var2 = this.d;
        if (s39Var2 != null) {
            s39Var2.e.k.fwd_from.from_id = new TLRPC.TL_peerUser();
            byte b = this.N;
            if (b == 0) {
                String M0 = uo6.M0(2131746401, null);
                ss5 ss5Var = this.e;
                if (ss5Var != null) {
                    ss5Var.v(M0);
                }
                s39Var = this.d;
                s39Var.e.k.fwd_from.from_id.user_id = 1L;
            } else if (b == 1) {
                String M02 = uo6.M0(2131746397, null);
                ss5 ss5Var2 = this.e;
                if (ss5Var2 != null) {
                    ss5Var2.v(M02);
                }
                s39Var = this.d;
                s39Var.e.k.fwd_from.from_id.user_id = 0L;
            } else {
                String M03 = uo6.M0(2131746402, null);
                ss5 ss5Var3 = this.e;
                if (ss5Var3 != null) {
                    ss5Var3.v(M03);
                }
                s39Var = this.d;
                s39Var.e.k.fwd_from.from_id.user_id = 1L;
            }
            s39Var.b.M1();
        }
    }

    public final void T0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = uo6.M0(R.string.AppName, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131746404, null);
        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        showDialog(efVar);
    }

    public final void U0() {
        b61.b0(this).L(R.raw.star_premium_2, uo6.M0(2131747336, null), cn.W2(uo6.M0(2131747337, null)), uo6.M0(2131747338, null), new i39(this, (byte) 0)).j();
    }

    public final void V0() {
        TLRPC.PhotoSize photoSize;
        w3c w3cVar = this.z0;
        if (w3cVar != null) {
            if (this.C0 == null) {
                w3cVar.getTextView().k(uo6.a0("SetPhotoForRest", null, 2131745073, new Object[0]));
                this.z0.setNeedDivider(false);
            } else {
                w3cVar.getTextView().k(uo6.a0("UpdatePhotoForRest", null, 2131743266, new Object[0]));
                this.z0.setNeedDivider(true);
            }
        }
        yg0 yg0Var = this.A0;
        if (yg0Var == null || (photoSize = this.C0) == null) {
            return;
        }
        TLRPC.Photo photo = this.D0;
        if (photo != null) {
            yg0Var.m(tz5.i(photoSize, photo), "50_50", null, yuc.h(this.currentAccount).f());
        } else {
            yg0Var.m(tz5.e(photoSize.location), "50_50", null, yuc.h(this.currentAccount).f());
        }
    }

    public final void W0() {
        this.b.a(K0(), true);
    }

    public final void X0() {
        s39 s39Var;
        if (this.e == null || (s39Var = this.d) == null || this.fragmentView == null) {
            return;
        }
        if (s39Var.getParent() != this.c || !this.d.isAttachedToWindow()) {
            this.e.f(false);
            return;
        }
        s39 s39Var2 = this.d;
        int[] iArr = this.f;
        s39Var2.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        this.fragmentView.getLocationInWindow(iArr);
        this.e.z(this.d.b.getForwardNameCenterX() + this.d.b.getLeft() + (i - iArr[0]), cn.M(44.0f) + this.d.getPaddingTop() + (i2 - iArr[1]), false);
    }

    public final void Y0(boolean z) {
        n39 n39Var;
        int i;
        ArrayList arrayList;
        byte b;
        TLRPC.UserFull c2;
        if (z) {
            n39Var = new n39(this);
            n39Var.e(n39Var.b);
            n39Var.a = this.w0;
        } else {
            n39Var = null;
        }
        this.photoForRestRow = -1;
        this.currentPhotoForRestRow = -1;
        this.e0 = -1;
        this.R = -1;
        this.setBirthdayRow = -1;
        this.d0 = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.X = -1;
        this.Y = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.U = -1;
        this.V = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.readRow = -1;
        this.nobodyRow = -1;
        this.W = -1;
        this.Z = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.priceRow = -1;
        this.o0 = -1;
        this.n0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.showGiftIconRow = -1;
        this.p0 = -1;
        this.giftTypesHeaderRow = -1;
        this.q0 = -1;
        this.r0 = -1;
        this.s0 = -1;
        this.t0 = -1;
        this.u0 = -1;
        this.v0 = -1;
        this.w0 = 0;
        int i2 = this.H;
        if (i2 == 12) {
            this.showGiftIconRow = 0;
            this.w0 = 2;
            this.p0 = 1;
        }
        if (i2 == 11 && (c2 = getMessagesController().c2(getUserConfig().e())) != null && c2.birthday == null) {
            int i3 = this.w0;
            this.w0 = i3 + 1;
            this.setBirthdayRow = i3;
        }
        int i4 = this.H;
        if (i4 == 5) {
            int i5 = this.w0;
            this.w0 = i5 + 1;
            this.R = i5;
        }
        int i6 = this.w0;
        this.S = i6;
        this.everybodyRow = i6 + 1;
        int i7 = i6 + 3;
        this.w0 = i7;
        this.T = i6 + 2;
        if (i4 == 4 || i4 == 9 || i4 == 14 || i4 == 0 || i4 == 2 || i4 == 3 || i4 == 5 || i4 == 6 || i4 == 8 || i4 == 1 || i4 == 11 || i4 == 12) {
            this.w0 = i6 + 4;
            this.nobodyRow = i7;
        }
        if (getMessagesController().r4.Z1.f && this.H == 10) {
            int i8 = this.w0;
            this.w0 = i8 + 1;
            this.l0 = i8;
        }
        int i9 = this.H;
        if (i9 == 6 && this.N == 1) {
            int i10 = this.w0;
            this.d0 = i10;
            this.a0 = i10 + 1;
            this.b0 = i10 + 2;
            this.w0 = i10 + 4;
            this.c0 = i10 + 3;
        }
        if (i9 == 10 && this.N == 3) {
            int i11 = this.w0;
            i = i11 + 1;
            this.w0 = i;
            this.V = i11;
        } else {
            int i12 = this.w0;
            i = i12 + 1;
            this.w0 = i;
            this.U = i12;
        }
        if (i9 == 10) {
            if (this.N == 3) {
                this.m0 = i;
                this.w0 = i + 2;
                this.priceRow = i + 1;
                if (!getUserConfig().p()) {
                    int i13 = this.w0;
                    this.w0 = i13 + 1;
                    this.n0 = i13;
                }
                int i14 = this.w0;
                this.w0 = i14 + 1;
                this.o0 = i14;
                if (getUserConfig().p()) {
                    int i15 = this.w0;
                    this.W = i15;
                    this.X = i15 + 1;
                    this.w0 = i15 + 3;
                    this.Z = i15 + 2;
                }
            }
        } else if (i9 != 8 || getUserConfig().p()) {
            int i16 = this.w0;
            int i17 = i16 + 1;
            this.w0 = i17;
            this.W = i16;
            byte b2 = this.N;
            if (b2 == 1 || b2 == 2) {
                int i18 = i16 + 2;
                this.w0 = i18;
                this.X = i17;
                i17 = i18;
            }
            if (b2 == 0 || b2 == 2) {
                int i19 = i17 + 1;
                this.w0 = i19;
                this.Y = i17;
                i17 = i19;
            }
            int i20 = i17 + 1;
            this.w0 = i20;
            this.Z = i17;
            int i21 = this.H;
            if (i21 == 2) {
                this.f0 = i20;
                this.g0 = i17 + 2;
                this.w0 = i17 + 4;
                this.h0 = i17 + 3;
            }
            if (i21 == 4 && (this.M.size() > 0 || (b = this.N) == 2 || b == 1)) {
                int i22 = this.w0;
                int i23 = i22 + 1;
                this.w0 = i23;
                this.photoForRestRow = i22;
                if (this.C0 != null) {
                    int i24 = i22 + 2;
                    this.w0 = i24;
                    this.currentPhotoForRestRow = i23;
                    i23 = i24;
                }
                this.w0 = i23 + 1;
                this.e0 = i23;
            }
            if (this.H == 0 && (this.N != 0 || ((arrayList = this.M) != null && !arrayList.isEmpty()))) {
                int i25 = this.w0;
                this.readRow = i25;
                this.w0 = i25 + 2;
                this.i0 = i25 + 1;
            }
            if (this.H == 0 && !getMessagesController().S3()) {
                int i26 = this.w0;
                this.j0 = i26;
                this.w0 = i26 + 2;
                this.k0 = i26 + 1;
            }
        }
        if (this.H == 12) {
            int i27 = this.w0;
            this.giftTypesHeaderRow = i27;
            this.r0 = i27 + 1;
            this.q0 = i27 + 2;
            this.s0 = i27 + 3;
            this.t0 = i27 + 4;
            this.u0 = i27 + 5;
            this.w0 = i27 + 7;
            this.v0 = i27 + 6;
        }
        S0();
        r39 r39Var = this.a;
        if (r39Var != null) {
            if (!z) {
                r39Var.f();
                return;
            }
            int childCount = this.c.getChildCount();
            for (int i28 = 0; i28 < childCount; i28++) {
                View childAt = this.c.getChildAt(i28);
                if (childAt instanceof cj9) {
                    un9 un9Var = this.c;
                    View I = un9Var.I(childAt);
                    vo9 W = I == null ? null : un9Var.W(I);
                    if (W != null) {
                        int b3 = W.b();
                        cj9 cj9Var = (cj9) childAt;
                        int i29 = this.everybodyRow;
                        if (b3 == i29 || b3 == this.T || b3 == this.nobodyRow || b3 == this.l0) {
                            cj9Var.a(this.N == (b3 == i29 ? (byte) 0 : b3 == this.T ? (byte) 2 : b3 == this.nobodyRow ? (byte) 1 : (byte) 3), true);
                        } else {
                            cj9Var.a(this.O == (b3 == this.c0 ? (byte) 1 : (byte) 0), true);
                        }
                    }
                }
            }
            n39Var.e(n39Var.c);
            wd8.a(n39Var, true).c(this.a);
            cn.Z3(this.c);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.dd));
        hashSet.add(Integer.valueOf(d7c.xb));
        hashSet.add(Integer.valueOf(d7c.wb));
        hashSet.add(Integer.valueOf(d7c.vb));
        hashSet.add(Integer.valueOf(d7c.ub));
        hashSet.add(Integer.valueOf(d7c.nb));
        hashSet.add(Integer.valueOf(d7c.mb));
        hashSet.add(Integer.valueOf(d7c.qb));
        hashSet.add(Integer.valueOf(d7c.pb));
        hashSet.add(Integer.valueOf(d7c.ob));
        hashSet.add(Integer.valueOf(d7c.lb));
        hashSet.add(Integer.valueOf(d7c.na));
        hashSet.add(Integer.valueOf(d7c.Oc));
        hashSet.add(Integer.valueOf(d7c.la));
        hashSet.add(Integer.valueOf(d7c.b7));
        hashSet.add(Integer.valueOf(d7c.a7));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override // h06
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        cn.g3(new Runnable() { // from class: l39
            @Override // java.lang.Runnable
            public final void run() {
                PrivacyControlActivity privacyControlActivity = PrivacyControlActivity.this;
                TLRPC.PhotoSize photoSize3 = photoSize2;
                privacyControlActivity.C0 = photoSize3;
                privacyControlActivity.D0 = null;
                privacyControlActivity.V0();
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                if (inputFile3 != null || inputFile4 != null) {
                    TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tLMethod_photos_uploadProfilePhoto.file = inputFile3;
                        tLMethod_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tLMethod_photos_uploadProfilePhoto.video = inputFile4;
                        int i = tLMethod_photos_uploadProfilePhoto.flags;
                        tLMethod_photos_uploadProfilePhoto.video_start_ts = d;
                        tLMethod_photos_uploadProfilePhoto.flags = i | 6;
                    }
                    TLRPC.VideoSize videoSize2 = videoSize;
                    if (videoSize2 != null) {
                        tLMethod_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tLMethod_photos_uploadProfilePhoto.flags |= 16;
                    }
                    tLMethod_photos_uploadProfilePhoto.fallback = true;
                    tLMethod_photos_uploadProfilePhoto.flags |= 8;
                    privacyControlActivity.getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new qk5(privacyControlActivity, (byte) 19));
                    TLRPC.TL_user tL_user = new TLRPC.TL_user();
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    tL_user.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_small = photoSize3.location;
                    tL_userProfilePhoto.photo_big = photoSize.location;
                    tL_user.first_name = privacyControlActivity.getUserConfig().f().first_name;
                    tL_user.last_name = privacyControlActivity.getUserConfig().f().last_name;
                    tL_user.access_hash = privacyControlActivity.getUserConfig().f().access_hash;
                    b61.b0(privacyControlActivity).V(Collections.singletonList(tL_user), uo6.M0(2131746830, null), null, null).j();
                }
                privacyControlActivity.Y0(false);
            }
        });
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return H0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        int i = this.H;
        if (i == 5) {
            this.d = new s39(this, context);
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        byte b = 9;
        if (i == 6) {
            this.simpleActionBar.setTitle(uo6.M0(2131746356, null));
        } else if (i == 5) {
            this.simpleActionBar.setTitle(uo6.M0(2131746403, null));
        } else if (i == 4) {
            this.simpleActionBar.setTitle(uo6.M0(2131746343, null));
        } else if (i == 9) {
            this.simpleActionBar.setTitle(uo6.M0(2131746433, null));
        } else if (i == 14) {
            this.simpleActionBar.setTitle(uo6.M0(2131746370, null));
        } else if (i == 3) {
            this.simpleActionBar.setTitle(uo6.M0(2131746366, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(uo6.M0(2131752539, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(uo6.M0(2131746383, null));
        } else if (i == 8) {
            this.simpleActionBar.setTitle(uo6.M0(2131746324, null));
        } else if (i == 0) {
            this.simpleActionBar.setTitle(uo6.M0(2131746381, null));
        } else if (i == 10) {
            this.simpleActionBar.setTitle(uo6.M0(2131746376, null));
        } else if (i == 11) {
            this.simpleActionBar.setTitle(uo6.M0(2131746426, null));
        } else if (i == 12) {
            this.simpleActionBar.setTitle(uo6.M0(2131746395, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 28));
        this.simpleActionBar.F();
        y3b E = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        this.b = E;
        E.a(K0(), false);
        this.a = new r39(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        un9 un9Var = new un9(context, null);
        this.c = un9Var;
        un9Var.z1();
        this.c.setLayoutManager(new bi6(1, false));
        this.c.setSectionsDrawBackground(true);
        this.c.setVerticalScrollBarEnabled(false);
        ((rh3) this.c.getItemAnimator()).C = false;
        frameLayout.addView(this.c, eff.c(-1.0f, -1));
        if (this.d != null) {
            ss5 ss5Var = new ss5(context, 1);
            ss5Var.r(true);
            ss5Var.h = cn.M(250.0f);
            ss5Var.d = -1L;
            ss5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
            ss5Var.a0 = false;
            this.e = ss5Var;
            ss5Var.setPadding(cn.M(19.0f), 0, cn.M(19.0f), 0);
            this.e.l(getBaseSimpleGlass().c, null);
            frameLayout.addView(this.e, eff.e(-1, v28.f2, 55));
            this.c.l(new wj7(this, b));
        }
        this.c.setAdapter(this.a);
        this.c.setOnItemClickListener(new cp4(this, (byte) 26));
        m39 m39Var = new m39(this);
        m39Var.n(350L);
        m39Var.o(k93.h);
        m39Var.C = false;
        this.c.setItemAnimator(m39Var);
        S0();
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s39 s39Var;
        if (i == v28.m0) {
            I0();
            return;
        }
        if (i == v28.r4) {
            this.c.n1();
        } else {
            if (i != v28.I4 || (s39Var = this.d) == null) {
                return;
            }
            s39Var.invalidate();
        }
    }

    @Override // h06
    public final boolean f() {
        return true;
    }

    @Override // h06
    public final dt8 getCloseIntoObject() {
        return null;
    }

    @Override // h06
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Pc));
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Qc));
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Fd));
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Lb));
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Hd));
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Nb));
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Jd));
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ob));
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ld));
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Qb));
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Yd));
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.dc));
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Zd));
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Yb));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return H0(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        I0();
        Y0(false);
        v28.f(this.currentAccount).b(this, v28.m0);
        v28.e().b(this, v28.I4);
        v28.e().b(this, v28.r4);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.m0);
        v28.e().n(this, v28.I4);
        v28.e().n(this, v28.r4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        i06 i06Var = this.x0;
        if (i06Var != null) {
            i06Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        Y0(false);
        i06 i06Var = this.x0;
        if (i06Var != null) {
            i06Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            s39 s39Var = this.d;
            if (s39Var != null) {
                s39Var.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // h06
    public final void a0() {
    }

    @Override // h06
    public final void M(float f) {
    }

    @Override // h06
    public final void U(boolean z, boolean z2) {
    }

    public PrivacyControlActivity(int i) {
        this(i, false);
    }
}

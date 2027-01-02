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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class PrivacyControlActivity extends org.telegram.ui.ActionBar.e implements fq7, ip5 {
    public vf0 A0;
    public nt2 B0;
    public qnc C0;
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
    public qp8 a;
    public int a0;
    public vja b;
    public int b0;
    public a89 c;
    public int c0;
    private int currentPhotoForRestRow;
    public l28 d;
    public int d0;
    public yh5 e;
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
    public final jp5 x0;
    public final boolean[] y;
    public n39 y0;
    public wre z0;

    public PrivacyControlActivity(int i, boolean z) {
        super(null);
        qnc y;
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
            wu2.r(this.currentAccount).D(false);
        }
        if (i == 4) {
            jp5 jp5Var = new jp5(0, true, true);
            this.x0 = jp5Var;
            jp5Var.a = this;
            jp5Var.b = this;
            x8d c2 = getMessagesController().c2(getUserConfig().n);
            if (!hif.s(c2) || (y = sc4.y(c2.fallback_photo.sizes, 1000, false, null, false)) == null) {
                return;
            }
            this.C0 = y;
            this.D0 = c2.fallback_photo;
        }
    }

    @Override // ip5
    public final boolean A() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F0() {
        final AtomicInteger atomicInteger;
        byte b = 3;
        byte b2 = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b3 = 1;
        int i = this.H;
        if (i == 10) {
            boolean[] zArr = {true, false};
            if (this.N == 3) {
                ArrayList arrayList = this.r;
                Collections.sort(arrayList);
                Collections.sort(this.L);
                if (!arrayList.equals(this.L)) {
                    zArr[0] = false;
                    syd sydVar = new syd();
                    sydVar.key = i3c.f;
                    sydVar.rules.add(new o3c());
                    if (this.N != 0 && this.L.size() > 0) {
                        p3c p3cVar = new p3c();
                        m3c m3cVar = new m3c();
                        for (int i2 = 0; i2 < this.L.size(); i2++) {
                            Long l = (Long) this.L.get(i2);
                            long longValue = l.longValue();
                            if (pth.D(longValue)) {
                                w8d b22 = rd7.w1(this.currentAccount).b2(l);
                                if (b22 != null) {
                                    p3cVar.users.add(rd7.w1(this.currentAccount).u1(b22));
                                }
                            } else {
                                m3cVar.chats.add(Long.valueOf(-longValue));
                            }
                        }
                        sydVar.rules.add(p3cVar);
                        sydVar.rules.add(m3cVar);
                    }
                    getConnectionsManager().sendRequest(sydVar, new c87(this, zArr, (byte) 13));
                }
            }
            qyd qydVar = new qyd();
            qydVar.settings = new jwb();
            iwb iwbVar = getContactsController().b0;
            if (iwbVar != null) {
                iwb iwbVar2 = qydVar.settings;
                iwbVar2.flags = iwbVar.flags;
                iwbVar2.disallowed_stargifts = iwbVar.disallowed_stargifts;
                iwbVar2.archive_and_mute_new_noncontact_peers = iwbVar.archive_and_mute_new_noncontact_peers;
                iwbVar2.noncontact_peers_paid_stars = iwbVar.noncontact_peers_paid_stars;
                iwbVar2.keep_archived_folders = iwbVar.keep_archived_folders;
                iwbVar2.keep_archived_unmuted = iwbVar.keep_archived_unmuted;
                iwbVar2.hide_read_marks = iwbVar.hide_read_marks;
            }
            byte b4 = this.N;
            iwb iwbVar3 = qydVar.settings;
            if (b4 == 3) {
                iwbVar3.flags |= 32;
                iwbVar3.noncontact_peers_paid_stars = this.Q;
                iwbVar3.new_noncontact_peers_require_premium = false;
            } else {
                iwbVar3.flags |= 32;
                iwbVar3.noncontact_peers_paid_stars = 0L;
                iwbVar3.new_noncontact_peers_require_premium = b4 == 2;
            }
            getConnectionsManager().sendRequest(qydVar, new cv0((Object) this, (Object) zArr, (Object) iwbVar, (Object) qydVar, (byte) 15));
            return;
        }
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        syd sydVar2 = new syd();
        if (i == 6) {
            sydVar2.key = i3c.n;
            if (this.N == 1) {
                syd sydVar3 = new syd();
                sydVar3.key = i3c.b;
                byte b5 = this.O;
                ArrayList<j3c> arrayList2 = sydVar3.rules;
                if (b5 == 0) {
                    arrayList2.add(new k3c());
                } else {
                    arrayList2.add(new o3c());
                }
                atomicInteger2.incrementAndGet();
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
                final Object[] objArr3 = objArr2 == true ? 1 : 0;
                connectionsManager.sendRequest(sydVar3, new RequestDelegate(this) { // from class: fp8
                    public final /* synthetic */ PrivacyControlActivity b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final bvb bvbVar) {
                        switch (objArr3) {
                            case 0:
                                final byte b6 = 0;
                                final PrivacyControlActivity privacyControlActivity = this.b;
                                final AtomicInteger atomicInteger3 = atomicInteger2;
                                pm.h3(new Runnable() { // from class: kp8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b6;
                                        AtomicInteger atomicInteger4 = atomicInteger3;
                                        TLObject tLObject2 = tLObject;
                                        bvb bvbVar2 = bvbVar;
                                        PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                        switch (b7) {
                                            case 0:
                                                privacyControlActivity2.M0(bvbVar2, tLObject2, atomicInteger4);
                                                break;
                                            default:
                                                privacyControlActivity2.N0(bvbVar2, tLObject2, atomicInteger4);
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b7 = 1;
                                final PrivacyControlActivity privacyControlActivity2 = this.b;
                                final AtomicInteger atomicInteger4 = atomicInteger2;
                                pm.h3(new Runnable() { // from class: kp8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b72 = b7;
                                        AtomicInteger atomicInteger42 = atomicInteger4;
                                        TLObject tLObject2 = tLObject;
                                        bvb bvbVar2 = bvbVar;
                                        PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                        switch (b72) {
                                            case 0:
                                                privacyControlActivity22.M0(bvbVar2, tLObject2, atomicInteger42);
                                                break;
                                            default:
                                                privacyControlActivity22.N0(bvbVar2, tLObject2, atomicInteger42);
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
            sydVar2.key = i3c.e;
        } else if (i == 4) {
            sydVar2.key = i3c.s;
        } else if (i == 9) {
            sydVar2.key = i3c.a;
        } else if (i == 14) {
            sydVar2.key = i3c.w;
        } else if (i == 3) {
            sydVar2.key = i3c.r;
        } else if (i == 2) {
            sydVar2.key = i3c.h;
        } else if (i == 1) {
            sydVar2.key = i3c.d;
        } else if (i == 8) {
            sydVar2.key = i3c.H;
        } else if (i == 11) {
            sydVar2.key = i3c.c;
        } else if (i == 12) {
            sydVar2.key = i3c.x;
        } else {
            sydVar2.key = i3c.y;
        }
        if (this.N != 0 && this.L.size() > 0) {
            p3c p3cVar2 = new p3c();
            m3c m3cVar2 = new m3c();
            for (int i3 = 0; i3 < this.L.size(); i3++) {
                Long l2 = (Long) this.L.get(i3);
                long longValue2 = l2.longValue();
                if (pth.D(longValue2)) {
                    w8d b23 = rd7.w1(this.currentAccount).b2(l2);
                    if (b23 != null) {
                        p3cVar2.users.add(rd7.w1(this.currentAccount).u1(b23));
                    }
                } else {
                    m3cVar2.chats.add(Long.valueOf(-longValue2));
                }
            }
            sydVar2.rules.add(p3cVar2);
            sydVar2.rules.add(m3cVar2);
        }
        if (this.N != 1 && this.M.size() > 0) {
            r3c r3cVar = new r3c();
            q3c q3cVar = new q3c();
            for (int i4 = 0; i4 < this.M.size(); i4++) {
                Long l3 = (Long) this.M.get(i4);
                long longValue3 = l3.longValue();
                if (pth.D(longValue3)) {
                    w8d b24 = getMessagesController().b2(l3);
                    if (b24 != null) {
                        r3cVar.users.add(getMessagesController().u1(b24));
                    }
                } else {
                    q3cVar.chats.add(Long.valueOf(-longValue3));
                }
            }
            sydVar2.rules.add(r3cVar);
            sydVar2.rules.add(q3cVar);
        }
        byte b6 = this.N;
        if (b6 == 0) {
            sydVar2.rules.add(new k3c());
        } else if (b6 == 1) {
            sydVar2.rules.add(new l3c(b2));
        } else if (b6 == 2) {
            sydVar2.rules.add(new o3c());
        }
        byte b7 = this.N;
        if (b7 != 0) {
            if (this.I[b7 == 2 ? (char) 0 : (char) 1]) {
                sydVar2.rules.add(new l3c(b3));
            }
        }
        byte b8 = this.N;
        if (this.J[b8]) {
            ArrayList<j3c> arrayList3 = sydVar2.rules;
            if (b8 == 0) {
                arrayList3.add(new l3c(b));
            } else {
                arrayList3.add(new l3c(objArr == true ? 1 : 0));
            }
        }
        atomicInteger2.incrementAndGet();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(sydVar2, new RequestDelegate(this) { // from class: fp8
            public final /* synthetic */ PrivacyControlActivity b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final bvb bvbVar) {
                switch (b3) {
                    case 0:
                        final byte b62 = 0;
                        final PrivacyControlActivity privacyControlActivity = this.b;
                        final AtomicInteger atomicInteger3 = atomicInteger2;
                        pm.h3(new Runnable() { // from class: kp8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b72 = b62;
                                AtomicInteger atomicInteger42 = atomicInteger3;
                                TLObject tLObject2 = tLObject;
                                bvb bvbVar2 = bvbVar;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                switch (b72) {
                                    case 0:
                                        privacyControlActivity22.M0(bvbVar2, tLObject2, atomicInteger42);
                                        break;
                                    default:
                                        privacyControlActivity22.N0(bvbVar2, tLObject2, atomicInteger42);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b72 = 1;
                        final PrivacyControlActivity privacyControlActivity2 = this.b;
                        final AtomicInteger atomicInteger4 = atomicInteger2;
                        pm.h3(new Runnable() { // from class: kp8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b722 = b72;
                                AtomicInteger atomicInteger42 = atomicInteger4;
                                TLObject tLObject2 = tLObject;
                                bvb bvbVar2 = bvbVar;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                switch (b722) {
                                    case 0:
                                        privacyControlActivity22.M0(bvbVar2, tLObject2, atomicInteger42);
                                        break;
                                    default:
                                        privacyControlActivity22.N0(bvbVar2, tLObject2, atomicInteger42);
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
            final qyd qydVar2 = new qyd();
            qydVar2.settings = new jwb();
            final iwb iwbVar4 = getContactsController().b0;
            iwb iwbVar5 = qydVar2.settings;
            iwbVar5.archive_and_mute_new_noncontact_peers = iwbVar4.archive_and_mute_new_noncontact_peers;
            iwbVar5.keep_archived_folders = iwbVar4.keep_archived_folders;
            iwbVar5.keep_archived_unmuted = iwbVar4.keep_archived_unmuted;
            iwbVar5.new_noncontact_peers_require_premium = iwbVar4.new_noncontact_peers_require_premium;
            iwbVar5.noncontact_peers_paid_stars = iwbVar4.noncontact_peers_paid_stars;
            iwbVar5.hide_read_marks = this.G0;
            iwbVar5.display_gifts_button = iwbVar4.display_gifts_button;
            atomicInteger = atomicInteger2;
            final byte b9 = 0;
            getConnectionsManager().sendRequest(qydVar2, new RequestDelegate(this) { // from class: gp8
                public final /* synthetic */ PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    switch (b9) {
                        case 0:
                            final byte b10 = 1;
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final iwb iwbVar6 = iwbVar4;
                            final qyd qydVar3 = qydVar2;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            pm.h3(new Runnable() { // from class: ip8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    x8d c2;
                                    byte b11 = b10;
                                    AtomicInteger atomicInteger4 = atomicInteger3;
                                    qyd qydVar4 = qydVar3;
                                    iwb iwbVar7 = iwbVar6;
                                    PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                    switch (b11) {
                                        case 0:
                                            if (iwbVar7.display_gifts_button != qydVar4.settings.display_gifts_button && (c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = qydVar4.settings.display_gifts_button;
                                                privacyControlActivity2.getMessagesStorage().r2(c2, false);
                                            }
                                            iwb iwbVar8 = qydVar4.settings;
                                            boolean z = iwbVar8.display_gifts_button;
                                            privacyControlActivity2.H0 = z;
                                            iwbVar7.display_gifts_button = z;
                                            if (iwbVar8.disallowed_stargifts != null) {
                                                csb csbVar = iwbVar7.disallowed_stargifts;
                                                if (csbVar == null) {
                                                    csbVar = new csb();
                                                    iwbVar7.disallowed_stargifts = csbVar;
                                                }
                                                iwbVar7.flags |= 64;
                                                csb csbVar2 = qydVar4.settings.disallowed_stargifts;
                                                boolean z2 = csbVar2.disallow_unlimited_stargifts;
                                                csbVar.disallow_unlimited_stargifts = z2;
                                                privacyControlActivity2.J0 = !z2;
                                                boolean z3 = csbVar2.disallow_limited_stargifts;
                                                csbVar.disallow_limited_stargifts = z3;
                                                privacyControlActivity2.L0 = !z3;
                                                boolean z4 = csbVar2.disallow_unique_stargifts;
                                                csbVar.disallow_unique_stargifts = z4;
                                                privacyControlActivity2.N0 = !z4;
                                                boolean z5 = csbVar2.disallow_stargifts_from_channels;
                                                csbVar.disallow_stargifts_from_channels = z5;
                                                privacyControlActivity2.P0 = !z5;
                                                boolean z6 = csbVar2.disallow_premium_gifts;
                                                csbVar.disallow_premium_gifts = z6;
                                                privacyControlActivity2.R0 = !z6;
                                            }
                                            if (atomicInteger4.decrementAndGet() == 0) {
                                                privacyControlActivity2.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean z7 = qydVar4.settings.hide_read_marks;
                                            privacyControlActivity2.F0 = z7;
                                            iwbVar7.hide_read_marks = z7;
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
                            final byte b11 = 0;
                            final PrivacyControlActivity privacyControlActivity2 = this.b;
                            final iwb iwbVar7 = iwbVar4;
                            final qyd qydVar4 = qydVar2;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            pm.h3(new Runnable() { // from class: ip8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    x8d c2;
                                    byte b112 = b11;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    qyd qydVar42 = qydVar4;
                                    iwb iwbVar72 = iwbVar7;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b112) {
                                        case 0:
                                            if (iwbVar72.display_gifts_button != qydVar42.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = qydVar42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().r2(c2, false);
                                            }
                                            iwb iwbVar8 = qydVar42.settings;
                                            boolean z = iwbVar8.display_gifts_button;
                                            privacyControlActivity22.H0 = z;
                                            iwbVar72.display_gifts_button = z;
                                            if (iwbVar8.disallowed_stargifts != null) {
                                                csb csbVar = iwbVar72.disallowed_stargifts;
                                                if (csbVar == null) {
                                                    csbVar = new csb();
                                                    iwbVar72.disallowed_stargifts = csbVar;
                                                }
                                                iwbVar72.flags |= 64;
                                                csb csbVar2 = qydVar42.settings.disallowed_stargifts;
                                                boolean z2 = csbVar2.disallow_unlimited_stargifts;
                                                csbVar.disallow_unlimited_stargifts = z2;
                                                privacyControlActivity22.J0 = !z2;
                                                boolean z3 = csbVar2.disallow_limited_stargifts;
                                                csbVar.disallow_limited_stargifts = z3;
                                                privacyControlActivity22.L0 = !z3;
                                                boolean z4 = csbVar2.disallow_unique_stargifts;
                                                csbVar.disallow_unique_stargifts = z4;
                                                privacyControlActivity22.N0 = !z4;
                                                boolean z5 = csbVar2.disallow_stargifts_from_channels;
                                                csbVar.disallow_stargifts_from_channels = z5;
                                                privacyControlActivity22.P0 = !z5;
                                                boolean z6 = csbVar2.disallow_premium_gifts;
                                                csbVar.disallow_premium_gifts = z6;
                                                privacyControlActivity22.R0 = !z6;
                                            }
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean z7 = qydVar42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z7;
                                            iwbVar72.hide_read_marks = z7;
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
            final qyd qydVar3 = new qyd();
            qydVar3.settings = new jwb();
            final iwb iwbVar6 = getContactsController().b0;
            iwb iwbVar7 = qydVar3.settings;
            iwbVar7.archive_and_mute_new_noncontact_peers = iwbVar6.archive_and_mute_new_noncontact_peers;
            iwbVar7.keep_archived_folders = iwbVar6.keep_archived_folders;
            iwbVar7.keep_archived_unmuted = iwbVar6.keep_archived_unmuted;
            iwbVar7.new_noncontact_peers_require_premium = iwbVar6.new_noncontact_peers_require_premium;
            iwbVar7.noncontact_peers_paid_stars = iwbVar6.noncontact_peers_paid_stars;
            iwbVar7.hide_read_marks = iwbVar6.hide_read_marks;
            iwbVar7.display_gifts_button = this.I0;
            if (getUserConfig().p()) {
                iwb iwbVar8 = qydVar3.settings;
                iwbVar8.flags |= 64;
                iwbVar8.disallowed_stargifts = new csb();
                csb csbVar = qydVar3.settings.disallowed_stargifts;
                csbVar.disallow_unlimited_stargifts = !this.K0;
                csbVar.disallow_limited_stargifts = !this.M0;
                csbVar.disallow_unique_stargifts = !this.O0;
                csbVar.disallow_premium_gifts = !this.S0;
            }
            final byte b10 = 1;
            getConnectionsManager().sendRequest(qydVar3, new RequestDelegate(this) { // from class: gp8
                public final /* synthetic */ PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    switch (b10) {
                        case 0:
                            final byte b102 = 1;
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final iwb iwbVar62 = iwbVar6;
                            final qyd qydVar32 = qydVar3;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            pm.h3(new Runnable() { // from class: ip8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    x8d c2;
                                    byte b112 = b102;
                                    AtomicInteger atomicInteger42 = atomicInteger3;
                                    qyd qydVar42 = qydVar32;
                                    iwb iwbVar72 = iwbVar62;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                    switch (b112) {
                                        case 0:
                                            if (iwbVar72.display_gifts_button != qydVar42.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = qydVar42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().r2(c2, false);
                                            }
                                            iwb iwbVar82 = qydVar42.settings;
                                            boolean z = iwbVar82.display_gifts_button;
                                            privacyControlActivity22.H0 = z;
                                            iwbVar72.display_gifts_button = z;
                                            if (iwbVar82.disallowed_stargifts != null) {
                                                csb csbVar2 = iwbVar72.disallowed_stargifts;
                                                if (csbVar2 == null) {
                                                    csbVar2 = new csb();
                                                    iwbVar72.disallowed_stargifts = csbVar2;
                                                }
                                                iwbVar72.flags |= 64;
                                                csb csbVar22 = qydVar42.settings.disallowed_stargifts;
                                                boolean z2 = csbVar22.disallow_unlimited_stargifts;
                                                csbVar2.disallow_unlimited_stargifts = z2;
                                                privacyControlActivity22.J0 = !z2;
                                                boolean z3 = csbVar22.disallow_limited_stargifts;
                                                csbVar2.disallow_limited_stargifts = z3;
                                                privacyControlActivity22.L0 = !z3;
                                                boolean z4 = csbVar22.disallow_unique_stargifts;
                                                csbVar2.disallow_unique_stargifts = z4;
                                                privacyControlActivity22.N0 = !z4;
                                                boolean z5 = csbVar22.disallow_stargifts_from_channels;
                                                csbVar2.disallow_stargifts_from_channels = z5;
                                                privacyControlActivity22.P0 = !z5;
                                                boolean z6 = csbVar22.disallow_premium_gifts;
                                                csbVar2.disallow_premium_gifts = z6;
                                                privacyControlActivity22.R0 = !z6;
                                            }
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean z7 = qydVar42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z7;
                                            iwbVar72.hide_read_marks = z7;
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
                            final byte b11 = 0;
                            final PrivacyControlActivity privacyControlActivity2 = this.b;
                            final iwb iwbVar72 = iwbVar6;
                            final qyd qydVar4 = qydVar3;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            pm.h3(new Runnable() { // from class: ip8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    x8d c2;
                                    byte b112 = b11;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    qyd qydVar42 = qydVar4;
                                    iwb iwbVar722 = iwbVar72;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b112) {
                                        case 0:
                                            if (iwbVar722.display_gifts_button != qydVar42.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = qydVar42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().r2(c2, false);
                                            }
                                            iwb iwbVar82 = qydVar42.settings;
                                            boolean z = iwbVar82.display_gifts_button;
                                            privacyControlActivity22.H0 = z;
                                            iwbVar722.display_gifts_button = z;
                                            if (iwbVar82.disallowed_stargifts != null) {
                                                csb csbVar2 = iwbVar722.disallowed_stargifts;
                                                if (csbVar2 == null) {
                                                    csbVar2 = new csb();
                                                    iwbVar722.disallowed_stargifts = csbVar2;
                                                }
                                                iwbVar722.flags |= 64;
                                                csb csbVar22 = qydVar42.settings.disallowed_stargifts;
                                                boolean z2 = csbVar22.disallow_unlimited_stargifts;
                                                csbVar2.disallow_unlimited_stargifts = z2;
                                                privacyControlActivity22.J0 = !z2;
                                                boolean z3 = csbVar22.disallow_limited_stargifts;
                                                csbVar2.disallow_limited_stargifts = z3;
                                                privacyControlActivity22.L0 = !z3;
                                                boolean z4 = csbVar22.disallow_unique_stargifts;
                                                csbVar2.disallow_unique_stargifts = z4;
                                                privacyControlActivity22.N0 = !z4;
                                                boolean z5 = csbVar22.disallow_stargifts_from_channels;
                                                csbVar2.disallow_stargifts_from_channels = z5;
                                                privacyControlActivity22.P0 = !z5;
                                                boolean z6 = csbVar22.disallow_premium_gifts;
                                                csbVar2.disallow_premium_gifts = z6;
                                                privacyControlActivity22.R0 = !z6;
                                            }
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean z7 = qydVar42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z7;
                                            iwbVar722.hide_read_marks = z7;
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
            String M0 = md6.M0(2131743077, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131746303, null);
            alertDialog$Builder.j(md6.M0(2131754169, null), new jp8(this, b));
            alertDialog$Builder.g(md6.M0(2131747112, null), new jp8(this, (byte) 2));
            showDialog(bfVar);
        }
        return false;
    }

    public final void I0() {
        csb csbVar;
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
            iwb iwbVar = wu2.r(this.currentAccount).b0;
            byte b3 = (iwbVar == null || !iwbVar.new_noncontact_peers_require_premium) ? (byte) 0 : (byte) 2;
            this.N = b3;
            this.h = b3;
            this.M = new ArrayList();
            this.L = new ArrayList();
            if (iwbVar == null || (iwbVar.flags & 32) == 0) {
                this.Q = 10L;
                this.P = 10L;
            } else {
                long k = Utilities.k(iwbVar.noncontact_peers_paid_stars, getMessagesController().r4.Z1.f(), 1L);
                this.Q = k;
                this.P = k;
                this.N = (byte) 3;
                this.h = (byte) 3;
            }
            ArrayList v = wu2.r(this.currentAccount).v(13);
            this.L = new ArrayList();
            if (v != null) {
                for (int i2 = 0; i2 < v.size(); i2++) {
                    hpc hpcVar = (hpc) v.get(i2);
                    if (hpcVar instanceof kpc) {
                        kpc kpcVar = (kpc) hpcVar;
                        int size = kpcVar.chats.size();
                        int i3 = 0;
                        while (i3 < size) {
                            i3 = zlg.f(i3, 1, -kpcVar.chats.get(i3).longValue(), this.L);
                        }
                    } else if (hpcVar instanceof opc) {
                        this.L.addAll(((opc) hpcVar).users);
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
        ArrayList v2 = wu2.r(this.currentAccount).v(i);
        if (v2 == null || v2.size() == 0) {
            this.N = (byte) 1;
        } else {
            Boolean bool2 = null;
            int i4 = 0;
            boolean z4 = false;
            boolean z5 = false;
            char c = 65535;
            while (i4 < v2.size()) {
                hpc hpcVar2 = (hpc) v2.get(i4);
                if (hpcVar2 instanceof kpc) {
                    kpc kpcVar2 = (kpc) hpcVar2;
                    int size2 = kpcVar2.chats.size();
                    int i5 = 0;
                    while (true) {
                        zArr = zArr6;
                        if (i5 >= size2) {
                            break;
                        }
                        i5 = zlg.f(i5, 1, -kpcVar2.chats.get(i5).longValue(), this.L);
                        zArr6 = zArr;
                        v2 = v2;
                        kpcVar2 = kpcVar2;
                        zArr4 = zArr4;
                    }
                    arrayList = v2;
                    zArr2 = zArr4;
                } else {
                    zArr = zArr6;
                    arrayList = v2;
                    zArr2 = zArr4;
                    if (hpcVar2 instanceof rpc) {
                        rpc rpcVar = (rpc) hpcVar2;
                        int i6 = 0;
                        for (int size3 = rpcVar.chats.size(); i6 < size3; size3 = size3) {
                            i6 = zlg.f(i6, 1, -rpcVar.chats.get(i6).longValue(), this.M);
                            zArr5 = zArr5;
                        }
                    } else {
                        zArr3 = zArr5;
                        if (hpcVar2 instanceof opc) {
                            this.L.addAll(((opc) hpcVar2).users);
                        } else if (hpcVar2 instanceof tpc) {
                            this.M.addAll(((tpc) hpcVar2).users);
                        } else if (hpcVar2 instanceof npc) {
                            z4 = true;
                        } else {
                            if (hpcVar2 instanceof jpc) {
                                bool = Boolean.TRUE;
                            } else if (hpcVar2 instanceof qpc) {
                                bool = Boolean.FALSE;
                            } else {
                                boolean z6 = hpcVar2 instanceof ipc;
                                if (!z6) {
                                    boolean z7 = hpcVar2 instanceof ppc;
                                    if (!z7 || z5) {
                                        if (hpcVar2 instanceof mpc) {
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
            vja vjaVar = this.b;
            if (vjaVar != null) {
                vjaVar.a(false, false);
            }
        }
        arrayList2.clear();
        ArrayList arrayList3 = this.s;
        arrayList3.clear();
        this.h = this.N;
        arrayList2.addAll(this.L);
        arrayList3.addAll(this.M);
        if (i == 6) {
            ArrayList v3 = wu2.r(this.currentAccount).v(7);
            if (v3 == null || v3.size() == 0) {
                this.O = (byte) 0;
            } else {
                int i7 = 0;
                while (true) {
                    if (i7 >= v3.size()) {
                        break;
                    }
                    hpc hpcVar3 = (hpc) v3.get(i7);
                    if (hpcVar3 instanceof ipc) {
                        this.O = (byte) 0;
                        break;
                    } else if (hpcVar3 instanceof ppc) {
                        this.O = (byte) 2;
                        break;
                    } else {
                        if (hpcVar3 instanceof mpc) {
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
            iwb iwbVar2 = getContactsController().b0;
            boolean z9 = iwbVar2 != null && iwbVar2.hide_read_marks;
            this.F0 = z9;
            this.G0 = z9;
        }
        if (i == 12) {
            iwb iwbVar3 = getContactsController().b0;
            boolean z10 = iwbVar3 != null && iwbVar3.display_gifts_button;
            this.H0 = z10;
            this.I0 = z10;
            if (iwbVar3 == null || (csbVar = iwbVar3.disallowed_stargifts) == null) {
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
                boolean z11 = !csbVar.disallow_unlimited_stargifts;
                this.K0 = z11;
                this.J0 = z11;
                boolean z12 = !csbVar.disallow_limited_stargifts;
                this.M0 = z12;
                this.L0 = z12;
                boolean z13 = !csbVar.disallow_unique_stargifts;
                this.O0 = z13;
                this.N0 = z13;
                boolean z14 = !csbVar.disallow_stargifts_from_channels;
                this.Q0 = z14;
                this.P0 = z14;
                boolean z15 = !csbVar.disallow_premium_gifts;
                this.S0 = z15;
                this.R0 = z15;
            }
        }
        Y0(false);
        pm.a4(this.c);
    }

    public final void J0() {
        iwb iwbVar;
        hpc hpcVar;
        this.b.b(false);
        byte b = 1;
        int i = this.H;
        if ((i == 10 || i == 1 || i == 2) && this.N != 0 && (iwbVar = wu2.r(this.currentAccount).b0) != null && (iwbVar.new_noncontact_peers_require_premium || iwbVar.noncontact_peers_paid_stars > 0)) {
            int[] iArr = {1, 2};
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = iArr[i2];
                ArrayList v = wu2.r(this.currentAccount).v(i3);
                if (i3 != i) {
                    if (v != null) {
                        int size = v.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = v.get(i4);
                            i4++;
                            hpc hpcVar2 = (hpc) obj;
                            if (ipc.class.isInstance(hpcVar2)) {
                                hpcVar = (hpc) ipc.class.cast(hpcVar2);
                                break;
                            }
                        }
                    }
                    hpcVar = null;
                    if (hpcVar != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                        String M0 = md6.M0(i3 == 1 ? 2131752070 : 2131752072, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = md6.M0(i3 == 1 ? 2131752071 : 2131752073, null);
                        alertDialog$Builder.j(md6.M0(2131752069, null), new ri((Object) this, i3, (byte) 19));
                        alertDialog$Builder.g(md6.M0(2131752532, null), new jp8(this, b));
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

    public final /* synthetic */ void L0(bvb bvbVar, TLObject tLObject, boolean[] zArr) {
        if (bvbVar != null) {
            T0();
            return;
        }
        ted tedVar = (ted) tLObject;
        rd7.w1(this.currentAccount).o4(tedVar.users, false);
        rd7.w1(this.currentAccount).h4(tedVar.chats, false);
        wu2.r(this.currentAccount).M(13, tedVar.rules);
        pm.h3(new xo8(this, zArr, (byte) 2));
    }

    public final void M0(bvb bvbVar, TLObject tLObject, AtomicInteger atomicInteger) {
        if (bvbVar != null) {
            d41.b0(this).f0(bvbVar, false);
            return;
        }
        wu2.r(this.currentAccount).M(7, ((ted) tLObject).rules);
        if (atomicInteger.decrementAndGet() == 0) {
            J0();
        }
    }

    @Override // ip5
    public final void N(final qzb qzbVar, final qzb qzbVar2, final double d, String str, final qnc qncVar, final qnc qncVar2, boolean z, final hbd hbdVar) {
        pm.h3(new Runnable() { // from class: lp8
            @Override // java.lang.Runnable
            public final void run() {
                PrivacyControlActivity privacyControlActivity = PrivacyControlActivity.this;
                qnc qncVar3 = qncVar2;
                privacyControlActivity.C0 = qncVar3;
                privacyControlActivity.D0 = null;
                privacyControlActivity.V0();
                qzb qzbVar3 = qzbVar;
                qzb qzbVar4 = qzbVar2;
                if (qzbVar3 != null || qzbVar4 != null) {
                    kle kleVar = new kle();
                    if (qzbVar3 != null) {
                        kleVar.file = qzbVar3;
                    }
                    if (qzbVar4 != null) {
                        kleVar.video = qzbVar4;
                        kleVar.video_start_ts = d;
                        kleVar.flags |= 4;
                    }
                    hbd hbdVar2 = hbdVar;
                    if (hbdVar2 != null) {
                        kleVar.video_emoji_markup = hbdVar2;
                    }
                    kleVar.fallback = true;
                    privacyControlActivity.getConnectionsManager().sendRequest(kleVar, new df5(privacyControlActivity, (byte) 18));
                    iad iadVar = new iad();
                    v9d v9dVar = new v9d();
                    iadVar.photo = v9dVar;
                    v9dVar.photo_small = qncVar3.location;
                    v9dVar.photo_big = qncVar.location;
                    iadVar.first_name = privacyControlActivity.getUserConfig().f().first_name;
                    iadVar.last_name = privacyControlActivity.getUserConfig().f().last_name;
                    iadVar.access_hash = privacyControlActivity.getUserConfig().f().access_hash;
                    d41.b0(privacyControlActivity).V(Collections.singletonList(iadVar), md6.M0(2131746797, null), null, null).j();
                }
                privacyControlActivity.Y0(false);
            }
        });
    }

    public final /* synthetic */ void N0(bvb bvbVar, TLObject tLObject, AtomicInteger atomicInteger) {
        if (bvbVar != null) {
            T0();
            return;
        }
        ted tedVar = (ted) tLObject;
        rd7.w1(this.currentAccount).o4(tedVar.users, false);
        rd7.w1(this.currentAccount).h4(tedVar.chats, false);
        wu2.r(this.currentAccount).M(this.H, tedVar.rules);
        if (atomicInteger.decrementAndGet() == 0) {
            J0();
        }
    }

    public final void O0() {
        TLRPC.Photo photo;
        this.C0 = null;
        this.D0 = null;
        x8d c2 = getMessagesController().c2(getUserConfig().n);
        if (c2 == null || (photo = c2.fallback_photo) == null) {
            return;
        }
        c2.flags &= -4194305;
        c2.fallback_photo = null;
        getMessagesStorage().r2(c2, true);
        V0();
        Y0(true);
        h3c h3cVar = new h3c((byte) 0);
        h3cVar.id = photo.id;
        h3cVar.access_hash = photo.access_hash;
        byte[] bArr = photo.file_reference;
        h3cVar.file_reference = bArr;
        if (bArr == null) {
            h3cVar.file_reference = new byte[0];
        }
        rd7.w1(this.currentAccount).k0(h3cVar);
        jq7.f(this.currentAccount).k(jq7.e0, new Object[0]);
    }

    public final void P0(int i, View view) {
        boolean z;
        byte b;
        yx0 yx0Var = yx0.H;
        byte b2 = 1;
        if (i == this.currentPhotoForRestRow) {
            bf bfVar = sk.L(getParentActivity(), md6.M0(2131745820, null), md6.M0(2131745821, null), md6.M0(2131745852, null), new hp8(this, b2), null).a;
            bfVar.show();
            bfVar.i();
            return;
        }
        byte b3 = 10;
        byte b4 = 2;
        r9 = false;
        boolean z2 = false;
        if (i == this.photoForRestRow) {
            jp5 jp5Var = this.x0;
            if (jp5Var != null) {
                jp5Var.n(false, new ud(b3), new vc8(this, b4), 0);
                this.y0.I(0);
                this.y0.L(43);
                this.z0.e.d();
                return;
            }
            return;
        }
        if (this.H == 10 && i == this.T && !getMessagesController().r4.F2.f && !getUserConfig().p()) {
            d41.b0(this).L(R.raw.star_premium_2, md6.M0(2131747303, null), pm.X2(md6.M0(2131747304, null)), md6.M0(2131747305, null), new hp8(this, b4)).j();
            yx0Var.a();
            int i2 = -this.T0;
            this.T0 = i2;
            pm.F3(i2, view, null);
            return;
        }
        byte b5 = 3;
        if (this.H == 8 && ((i == this.T || i == this.nobodyRow) && !getUserConfig().p())) {
            d41.b0(this).L(R.raw.star_premium_2, md6.M0(2131747303, null), pm.X2(md6.M0(2131747304, null)), md6.M0(2131747305, null), new hp8(this, b5)).j();
            yx0Var.a();
            int i3 = -this.T0;
            this.T0 = i3;
            pm.F3(i3, view, null);
            return;
        }
        if (i == this.nobodyRow || i == this.everybodyRow || i == this.T || i == this.l0) {
            if (this.H == 12 && G0()) {
                int i4 = -this.T0;
                this.T0 = i4;
                pm.F3(i4, view, null);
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
            w31.e();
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
                pm.F3(i5, view, null);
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
            qe5 qe5Var = new qe5(bundle);
            if (this.H == 10) {
                qe5Var.P = md6.M0(2131745822, null);
            }
            if (i == this.X) {
                if (this.I[this.N == 2 ? (char) 0 : (char) 1]) {
                    z = true;
                    if (z3 && this.J[this.N]) {
                        z2 = true;
                    }
                    qe5Var.B0(arrayList, z, z2);
                    qe5Var.x = new ko3(i, this, z3);
                    qe5Var.i0 = true;
                    presentFragment(qe5Var);
                    return;
                }
            }
            z = false;
            if (z3) {
                z2 = true;
            }
            qe5Var.B0(arrayList, z, z2);
            qe5Var.x = new ko3(i, this, z3);
            qe5Var.i0 = true;
            presentFragment(qe5Var);
            return;
        }
        if (i == this.g0) {
            presentFragment(new PrivacyControlActivity(3, false));
            return;
        }
        if (i == this.readRow) {
            this.G0 = !this.G0;
            W0();
            ((ase) view).setChecked(this.G0);
            return;
        }
        if (i == this.j0) {
            presentFragment(new PremiumPreviewFragment(0, "lastseen"));
            return;
        }
        if (i == this.showGiftIconRow) {
            this.I0 = !this.I0;
            W0();
            ((ase) view).setChecked(this.I0);
            return;
        }
        if (i == this.r0) {
            if (this.M0 && !getUserConfig().p()) {
                int i6 = -this.T0;
                this.T0 = i6;
                pm.F3(i6, view, null);
                U0();
                return;
            }
            boolean G0 = G0();
            this.M0 = !this.M0;
            W0();
            ase aseVar = (ase) view;
            aseVar.setChecked(this.M0);
            if (this.M0 && !getUserConfig().p()) {
                aseVar.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G0 != G0()) {
                Y0(true);
                pm.a4(this.c);
                return;
            }
            return;
        }
        if (i == this.q0) {
            if (this.K0 && !getUserConfig().p()) {
                int i7 = -this.T0;
                this.T0 = i7;
                pm.F3(i7, view, null);
                U0();
                return;
            }
            boolean G02 = G0();
            this.K0 = !this.K0;
            W0();
            ase aseVar2 = (ase) view;
            aseVar2.setChecked(this.K0);
            if (this.K0 && !getUserConfig().p()) {
                aseVar2.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G02 != G0()) {
                Y0(true);
                pm.a4(this.c);
                return;
            }
            return;
        }
        if (i == this.s0) {
            if (this.O0 && !getUserConfig().p()) {
                int i8 = -this.T0;
                this.T0 = i8;
                pm.F3(i8, view, null);
                U0();
                return;
            }
            boolean G03 = G0();
            this.O0 = !this.O0;
            W0();
            ase aseVar3 = (ase) view;
            aseVar3.setChecked(this.O0);
            if (this.O0 && !getUserConfig().p()) {
                aseVar3.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G03 != G0()) {
                Y0(true);
                pm.a4(this.c);
                return;
            }
            return;
        }
        if (i == this.t0) {
            if (this.Q0 && !getUserConfig().p()) {
                int i9 = -this.T0;
                this.T0 = i9;
                pm.F3(i9, view, null);
                U0();
                return;
            }
            boolean G04 = G0();
            this.Q0 = !this.Q0;
            W0();
            ase aseVar4 = (ase) view;
            aseVar4.setChecked(this.Q0);
            if (this.Q0 && !getUserConfig().p()) {
                aseVar4.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G04 != G0()) {
                Y0(true);
                pm.a4(this.c);
                return;
            }
            return;
        }
        if (i == this.u0) {
            if (this.S0 && !getUserConfig().p()) {
                int i10 = -this.T0;
                this.T0 = i10;
                pm.F3(i10, view, null);
                U0();
                return;
            }
            boolean G05 = G0();
            this.S0 = !this.S0;
            W0();
            ase aseVar5 = (ase) view;
            aseVar5.setChecked(this.S0);
            if (this.S0 && !getUserConfig().p()) {
                aseVar5.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G05 != G0()) {
                Y0(true);
                pm.a4(this.c);
            }
        }
    }

    public final void Q0(TLObject tLObject) {
        if (tLObject != null) {
            psd psdVar = (psd) tLObject;
            x8d c2 = getMessagesController().c2(getUserConfig().n);
            c2.flags |= TLObject.FLAG_22;
            c2.fallback_photo = psdVar.photo;
            getMessagesStorage().r2(c2, true);
            jq7.f(this.currentAccount).k(jq7.e0, new Object[0]);
            qnc y = sc4.y(psdVar.photo.sizes, 100, false, null, false);
            qnc y2 = sc4.y(psdVar.photo.sizes, 1000, false, null, false);
            if (y != null && this.C0 != null) {
                sc4.I(this.currentAccount);
                File M = sc4.M(y, null, true, true);
                sc4.I(this.currentAccount);
                sc4.M(this.C0, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.C0.location.volume_id);
                sb.append("_");
                String k = dja.k(sb, this.C0.location.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                uo5.z().P(k, dja.k(sb2, y.location.local_id, "@50_50"), vo5.e(y.location));
            }
            if (y2 == null || this.C0 == null) {
                return;
            }
            sc4.I(this.currentAccount);
            File M2 = sc4.M(y2, null, true, true);
            sc4.I(this.currentAccount);
            sc4.M(this.C0.location, null, true, true).renameTo(M2);
        }
    }

    public final void R0() {
        if (getParentActivity() == null) {
            return;
        }
        int i = this.H;
        if (i == 10 && this.N == 3 && !getUserConfig().p()) {
            showDialog(new gn8((org.telegram.ui.ActionBar.e) this, 27, true));
            return;
        }
        if (this.N != 0 && i == 0 && !getUserConfig().p()) {
            SharedPreferences g1 = rd7.g1();
            if (!g1.getBoolean("privacyAlertShowed", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                bf bfVar = alertDialog$Builder.a;
                if (i == 1) {
                    bfVar.X = md6.M0(2131742128, null);
                } else {
                    bfVar.X = md6.M0(2131751608, null);
                }
                bfVar.V = md6.M0(R.string.AppName, null);
                alertDialog$Builder.j(md6.M0(2131747363, null), new n78((Object) this, (Object) g1, (byte) 15));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                showDialog(bfVar);
                return;
            }
        }
        F0();
    }

    public final void S0() {
        l28 l28Var;
        l28 l28Var2 = this.d;
        if (l28Var2 != null) {
            ((n57) l28Var2.f).k.fwd_from.from_id = new umc();
            byte b = this.N;
            if (b == 0) {
                String M0 = md6.M0(2131746368, null);
                yh5 yh5Var = this.e;
                if (yh5Var != null) {
                    yh5Var.v(M0);
                }
                l28Var = this.d;
                ((n57) l28Var.f).k.fwd_from.from_id.user_id = 1L;
            } else if (b == 1) {
                String M02 = md6.M0(2131746364, null);
                yh5 yh5Var2 = this.e;
                if (yh5Var2 != null) {
                    yh5Var2.v(M02);
                }
                l28Var = this.d;
                ((n57) l28Var.f).k.fwd_from.from_id.user_id = 0L;
            } else {
                String M03 = md6.M0(2131746369, null);
                yh5 yh5Var3 = this.e;
                if (yh5Var3 != null) {
                    yh5Var3.v(M03);
                }
                l28Var = this.d;
                ((n57) l28Var.f).k.fwd_from.from_id.user_id = 1L;
            }
            ((nb2) l28Var.c).P1();
        }
    }

    public final void T0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(R.string.AppName, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131746371, null);
        alertDialog$Builder.j(md6.M0(2131747363, null), null);
        showDialog(bfVar);
    }

    public final void U0() {
        d41.b0(this).L(R.raw.star_premium_2, md6.M0(2131747303, null), pm.X2(md6.M0(2131747304, null)), md6.M0(2131747305, null), new hp8(this, (byte) 0)).j();
    }

    public final void V0() {
        qnc qncVar;
        wre wreVar = this.z0;
        if (wreVar != null) {
            if (this.C0 == null) {
                wreVar.getTextView().k(md6.a0("SetPhotoForRest", null, 2131745040, new Object[0]));
                this.z0.setNeedDivider(false);
            } else {
                wreVar.getTextView().k(md6.a0("UpdatePhotoForRest", null, 2131743168, new Object[0]));
                this.z0.setNeedDivider(true);
            }
        }
        vf0 vf0Var = this.A0;
        if (vf0Var == null || (qncVar = this.C0) == null) {
            return;
        }
        TLRPC.Photo photo = this.D0;
        if (photo != null) {
            vf0Var.m(vo5.h(qncVar, photo), "50_50", null, yhf.h(this.currentAccount).f());
        } else {
            vf0Var.m(vo5.e(qncVar.location), "50_50", null, yhf.h(this.currentAccount).f());
        }
    }

    public final void W0() {
        this.b.a(K0(), true);
    }

    public final void X0() {
        l28 l28Var;
        if (this.e == null || (l28Var = this.d) == null || this.fragmentView == null) {
            return;
        }
        if (l28Var.getParent() != this.c || !this.d.isAttachedToWindow()) {
            this.e.f(false);
            return;
        }
        l28 l28Var2 = this.d;
        int[] iArr = this.f;
        l28Var2.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        this.fragmentView.getLocationInWindow(iArr);
        this.e.z(((nb2) this.d.c).getForwardNameCenterX() + ((nb2) this.d.c).getLeft() + (i - iArr[0]), pm.M(44.0f) + this.d.getPaddingTop() + (i2 - iArr[1]), false);
    }

    public final void Y0(boolean z) {
        np8 np8Var;
        int i;
        ArrayList arrayList;
        byte b;
        x8d c2;
        if (z) {
            np8Var = new np8(this);
            np8Var.e(np8Var.b);
            np8Var.a = this.w0;
        } else {
            np8Var = null;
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
        if (getMessagesController().r4.c2.f && this.H == 10) {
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
            if (this.H == 0 && !getMessagesController().R3()) {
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
        qp8 qp8Var = this.a;
        if (qp8Var != null) {
            if (!z) {
                qp8Var.f();
                return;
            }
            int childCount = this.c.getChildCount();
            for (int i28 = 0; i28 < childCount; i28++) {
                View childAt = this.c.getChildAt(i28);
                if (childAt instanceof t39) {
                    a89 a89Var = this.c;
                    View I = a89Var.I(childAt);
                    z89 W = I == null ? null : a89Var.W(I);
                    if (W != null) {
                        int b3 = W.b();
                        t39 t39Var = (t39) childAt;
                        int i29 = this.everybodyRow;
                        if (b3 == i29 || b3 == this.T || b3 == this.nobodyRow || b3 == this.l0) {
                            t39Var.a(this.N == (b3 == i29 ? (byte) 0 : b3 == this.T ? (byte) 2 : b3 == this.nobodyRow ? (byte) 1 : (byte) 3), true);
                        } else {
                            t39Var.a(this.O == (b3 == this.c0 ? (byte) 1 : (byte) 0), true);
                        }
                    }
                }
            }
            np8Var.e(np8Var.c);
            vp7.a(np8Var, true).c(this.a);
            pm.a4(this.c);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.dd));
        hashSet.add(Integer.valueOf(eve.xb));
        hashSet.add(Integer.valueOf(eve.wb));
        hashSet.add(Integer.valueOf(eve.vb));
        hashSet.add(Integer.valueOf(eve.ub));
        hashSet.add(Integer.valueOf(eve.nb));
        hashSet.add(Integer.valueOf(eve.mb));
        hashSet.add(Integer.valueOf(eve.qb));
        hashSet.add(Integer.valueOf(eve.pb));
        hashSet.add(Integer.valueOf(eve.ob));
        hashSet.add(Integer.valueOf(eve.lb));
        hashSet.add(Integer.valueOf(eve.na));
        hashSet.add(Integer.valueOf(eve.Oc));
        hashSet.add(Integer.valueOf(eve.la));
        hashSet.add(Integer.valueOf(eve.b7));
        hashSet.add(Integer.valueOf(eve.a7));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return H0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        int i = this.H;
        byte b = 5;
        if (i == 5) {
            this.d = new l28(this, context);
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        byte b2 = 11;
        if (i == 6) {
            this.simpleActionBar.setTitle(md6.M0(2131746323, null));
        } else if (i == 5) {
            this.simpleActionBar.setTitle(md6.M0(2131746370, null));
        } else if (i == 4) {
            this.simpleActionBar.setTitle(md6.M0(2131746310, null));
        } else if (i == 9) {
            this.simpleActionBar.setTitle(md6.M0(2131746400, null));
        } else if (i == 14) {
            this.simpleActionBar.setTitle(md6.M0(2131746337, null));
        } else if (i == 3) {
            this.simpleActionBar.setTitle(md6.M0(2131746333, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(md6.M0(2131752539, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(md6.M0(2131746350, null));
        } else if (i == 8) {
            this.simpleActionBar.setTitle(md6.M0(2131746291, null));
        } else if (i == 0) {
            this.simpleActionBar.setTitle(md6.M0(2131746348, null));
        } else if (i == 10) {
            this.simpleActionBar.setTitle(md6.M0(2131746343, null));
        } else if (i == 11) {
            this.simpleActionBar.setTitle(md6.M0(2131746393, null));
        } else if (i == 12) {
            this.simpleActionBar.setTitle(md6.M0(2131746362, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, b));
        this.simpleActionBar.E();
        vja D = this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
        this.b = D;
        D.a(K0(), false);
        this.a = new qp8(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a89 a89Var = new a89(context, null);
        this.c = a89Var;
        a89Var.z1();
        this.c.setLayoutManager(new h66(1, false));
        this.c.setSectionsDrawBackground(true);
        this.c.setVerticalScrollBarEnabled(false);
        ((wb3) this.c.getItemAnimator()).C = false;
        frameLayout.addView(this.c, f2i.c(-1.0f, -1));
        if (this.d != null) {
            yh5 yh5Var = new yh5(context, 1);
            yh5Var.r(true);
            yh5Var.h = pm.M(250.0f);
            yh5Var.d = -1L;
            yh5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
            yh5Var.a0 = false;
            this.e = yh5Var;
            yh5Var.setPadding(pm.M(19.0f), 0, pm.M(19.0f), 0);
            this.e.l(getBaseSimpleGlass().c, null);
            frameLayout.addView(this.e, f2i.e(-1, jq7.f2, 55));
            this.c.l(new d67(this, b2));
        }
        this.c.setAdapter(this.a);
        this.c.setOnItemClickListener(new ah4(this, (byte) 26));
        mp8 mp8Var = new mp8(this);
        mp8Var.n(350L);
        mp8Var.o(q33.h);
        mp8Var.C = false;
        this.c.setItemAnimator(mp8Var);
        S0();
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        l28 l28Var;
        if (i == jq7.m0) {
            I0();
            return;
        }
        if (i == jq7.r4) {
            this.c.n1();
        } else {
            if (i != jq7.I4 || (l28Var = this.d) == null) {
                return;
            }
            l28Var.invalidate();
        }
    }

    @Override // ip5
    public final boolean g() {
        return true;
    }

    @Override // ip5
    public final rf8 getCloseIntoObject() {
        return null;
    }

    @Override // ip5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Pc));
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Qc));
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Fd));
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Lb));
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Hd));
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Nb));
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Jd));
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Ob));
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Ld));
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Qb));
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Yd));
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.dc));
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Zd));
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Yb));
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
        jq7.f(this.currentAccount).b(this, jq7.m0);
        jq7.e().b(this, jq7.I4);
        jq7.e().b(this, jq7.r4);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.f(this.currentAccount).n(this, jq7.m0);
        jq7.e().n(this, jq7.I4);
        jq7.e().n(this, jq7.r4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        jp5 jp5Var = this.x0;
        if (jp5Var != null) {
            jp5Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        Y0(false);
        jp5 jp5Var = this.x0;
        if (jp5Var != null) {
            jp5Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            l28 l28Var = this.d;
            if (l28Var != null) {
                l28Var.invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // ip5
    public final void b0() {
    }

    @Override // ip5
    public final void M(float f) {
    }

    @Override // ip5
    public final void V(boolean z, boolean z2) {
    }

    public PrivacyControlActivity(int i) {
        this(i, false);
    }
}

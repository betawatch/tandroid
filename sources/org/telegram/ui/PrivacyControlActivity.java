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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class PrivacyControlActivity extends org.telegram.ui.ActionBar.e implements ss7, gr5 {
    public wf0 A0;
    public lu2 B0;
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
    public ts8 a;
    public int a0;
    public soa b;
    public int b0;
    public rb9 c;
    public int c0;
    private int currentPhotoForRestRow;
    public b58 d;
    public int d0;
    public wj5 e;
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
    public final hr5 x0;
    public final boolean[] y;
    public a79 y0;
    public rre z0;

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
            uv2.r(this.currentAccount).D(false);
        }
        if (i == 4) {
            hr5 hr5Var = new hr5(0, true, true);
            this.x0 = hr5Var;
            hr5Var.a = this;
            hr5Var.b = this;
            t8d c2 = getMessagesController().c2(getUserConfig().n);
            if (!iif.s(c2) || (y = le4.y(c2.fallback_photo.sizes, 1000, false, null, false)) == null) {
                return;
            }
            this.C0 = y;
            this.D0 = c2.fallback_photo;
        }
    }

    @Override // gr5
    public final boolean A() {
        return false;
    }

    @Override // gr5
    public final void D(final k1c k1cVar, final k1c k1cVar2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final dbd dbdVar) {
        pm.h3(new Runnable() { // from class: os8
            @Override // java.lang.Runnable
            public final void run() {
                PrivacyControlActivity privacyControlActivity = PrivacyControlActivity.this;
                TLRPC.PhotoSize photoSize3 = photoSize2;
                privacyControlActivity.C0 = photoSize3;
                privacyControlActivity.D0 = null;
                privacyControlActivity.V0();
                k1c k1cVar3 = k1cVar;
                k1c k1cVar4 = k1cVar2;
                if (k1cVar3 != null || k1cVar4 != null) {
                    cle cleVar = new cle();
                    if (k1cVar3 != null) {
                        cleVar.file = k1cVar3;
                        cleVar.flags |= 1;
                    }
                    if (k1cVar4 != null) {
                        cleVar.video = k1cVar4;
                        int i = cleVar.flags;
                        cleVar.video_start_ts = d;
                        cleVar.flags = i | 6;
                    }
                    dbd dbdVar2 = dbdVar;
                    if (dbdVar2 != null) {
                        cleVar.video_emoji_markup = dbdVar2;
                        cleVar.flags |= 16;
                    }
                    cleVar.fallback = true;
                    cleVar.flags |= 8;
                    privacyControlActivity.getConnectionsManager().sendRequest(cleVar, new zg5(privacyControlActivity, (byte) 18));
                    ead eadVar = new ead();
                    r9d r9dVar = new r9d();
                    eadVar.photo = r9dVar;
                    r9dVar.photo_small = photoSize3.location;
                    r9dVar.photo_big = photoSize.location;
                    eadVar.first_name = privacyControlActivity.getUserConfig().f().first_name;
                    eadVar.last_name = privacyControlActivity.getUserConfig().f().last_name;
                    eadVar.access_hash = privacyControlActivity.getUserConfig().f().access_hash;
                    j41.b0(privacyControlActivity).V(Collections.singletonList(eadVar), rf6.M0(2131746797, null), null, null).j();
                }
                privacyControlActivity.Y0(false);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E0() {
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
                    nyd nydVar = new nyd();
                    nydVar.key = y4c.f;
                    nydVar.rules.add(new e5c());
                    if (this.N != 0 && this.L.size() > 0) {
                        f5c f5cVar = new f5c();
                        c5c c5cVar = new c5c();
                        for (int i2 = 0; i2 < this.L.size(); i2++) {
                            Long l = (Long) this.L.get(i2);
                            long longValue = l.longValue();
                            if (nth.D(longValue)) {
                                s8d b22 = gg7.w1(this.currentAccount).b2(l);
                                if (b22 != null) {
                                    f5cVar.users.add(gg7.w1(this.currentAccount).u1(b22));
                                }
                            } else {
                                c5cVar.chats.add(Long.valueOf(-longValue));
                            }
                        }
                        nydVar.rules.add(f5cVar);
                        nydVar.rules.add(c5cVar);
                    }
                    getConnectionsManager().sendRequest(nydVar, new pa7(this, zArr, (byte) 13));
                }
            }
            lyd lydVar = new lyd();
            lydVar.settings = new ryb();
            qyb qybVar = getContactsController().b0;
            if (qybVar != null) {
                qyb qybVar2 = lydVar.settings;
                qybVar2.flags = qybVar.flags;
                qybVar2.disallowed_stargifts = qybVar.disallowed_stargifts;
                qybVar2.archive_and_mute_new_noncontact_peers = qybVar.archive_and_mute_new_noncontact_peers;
                qybVar2.noncontact_peers_paid_stars = qybVar.noncontact_peers_paid_stars;
                qybVar2.keep_archived_folders = qybVar.keep_archived_folders;
                qybVar2.keep_archived_unmuted = qybVar.keep_archived_unmuted;
                qybVar2.hide_read_marks = qybVar.hide_read_marks;
            }
            byte b4 = this.N;
            qyb qybVar3 = lydVar.settings;
            if (b4 == 3) {
                qybVar3.flags |= 32;
                qybVar3.noncontact_peers_paid_stars = this.Q;
                qybVar3.new_noncontact_peers_require_premium = false;
            } else {
                qybVar3.flags |= 32;
                qybVar3.noncontact_peers_paid_stars = 0L;
                qybVar3.new_noncontact_peers_require_premium = b4 == 2;
            }
            getConnectionsManager().sendRequest(lydVar, new gv0((Object) this, (Object) zArr, (Object) qybVar, (Object) lydVar, (byte) 16));
            return;
        }
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        nyd nydVar2 = new nyd();
        if (i == 6) {
            nydVar2.key = y4c.n;
            if (this.N == 1) {
                nyd nydVar3 = new nyd();
                nydVar3.key = y4c.b;
                byte b5 = this.O;
                ArrayList<z4c> arrayList2 = nydVar3.rules;
                if (b5 == 0) {
                    arrayList2.add(new a5c());
                } else {
                    arrayList2.add(new e5c());
                }
                atomicInteger2.incrementAndGet();
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
                final Object[] objArr3 = objArr2 == true ? 1 : 0;
                connectionsManager.sendRequest(nydVar3, new RequestDelegate(this) { // from class: is8
                    public final /* synthetic */ PrivacyControlActivity b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final jxb jxbVar) {
                        switch (objArr3) {
                            case 0:
                                final byte b6 = 0;
                                final PrivacyControlActivity privacyControlActivity = this.b;
                                final AtomicInteger atomicInteger3 = atomicInteger2;
                                pm.h3(new Runnable() { // from class: ns8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b6;
                                        AtomicInteger atomicInteger4 = atomicInteger3;
                                        TLObject tLObject2 = tLObject;
                                        jxb jxbVar2 = jxbVar;
                                        PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                        switch (b7) {
                                            case 0:
                                                privacyControlActivity2.M0(jxbVar2, tLObject2, atomicInteger4);
                                                break;
                                            default:
                                                privacyControlActivity2.N0(jxbVar2, tLObject2, atomicInteger4);
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b7 = 1;
                                final PrivacyControlActivity privacyControlActivity2 = this.b;
                                final AtomicInteger atomicInteger4 = atomicInteger2;
                                pm.h3(new Runnable() { // from class: ns8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b72 = b7;
                                        AtomicInteger atomicInteger42 = atomicInteger4;
                                        TLObject tLObject2 = tLObject;
                                        jxb jxbVar2 = jxbVar;
                                        PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                        switch (b72) {
                                            case 0:
                                                privacyControlActivity22.M0(jxbVar2, tLObject2, atomicInteger42);
                                                break;
                                            default:
                                                privacyControlActivity22.N0(jxbVar2, tLObject2, atomicInteger42);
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
            nydVar2.key = y4c.e;
        } else if (i == 4) {
            nydVar2.key = y4c.s;
        } else if (i == 9) {
            nydVar2.key = y4c.a;
        } else if (i == 14) {
            nydVar2.key = y4c.w;
        } else if (i == 3) {
            nydVar2.key = y4c.r;
        } else if (i == 2) {
            nydVar2.key = y4c.h;
        } else if (i == 1) {
            nydVar2.key = y4c.d;
        } else if (i == 8) {
            nydVar2.key = y4c.H;
        } else if (i == 11) {
            nydVar2.key = y4c.c;
        } else if (i == 12) {
            nydVar2.key = y4c.x;
        } else {
            nydVar2.key = y4c.y;
        }
        if (this.N != 0 && this.L.size() > 0) {
            f5c f5cVar2 = new f5c();
            c5c c5cVar2 = new c5c();
            for (int i3 = 0; i3 < this.L.size(); i3++) {
                Long l2 = (Long) this.L.get(i3);
                long longValue2 = l2.longValue();
                if (nth.D(longValue2)) {
                    s8d b23 = gg7.w1(this.currentAccount).b2(l2);
                    if (b23 != null) {
                        f5cVar2.users.add(gg7.w1(this.currentAccount).u1(b23));
                    }
                } else {
                    c5cVar2.chats.add(Long.valueOf(-longValue2));
                }
            }
            nydVar2.rules.add(f5cVar2);
            nydVar2.rules.add(c5cVar2);
        }
        if (this.N != 1 && this.M.size() > 0) {
            h5c h5cVar = new h5c();
            g5c g5cVar = new g5c();
            for (int i4 = 0; i4 < this.M.size(); i4++) {
                Long l3 = (Long) this.M.get(i4);
                long longValue3 = l3.longValue();
                if (nth.D(longValue3)) {
                    s8d b24 = getMessagesController().b2(l3);
                    if (b24 != null) {
                        h5cVar.users.add(getMessagesController().u1(b24));
                    }
                } else {
                    g5cVar.chats.add(Long.valueOf(-longValue3));
                }
            }
            nydVar2.rules.add(h5cVar);
            nydVar2.rules.add(g5cVar);
        }
        byte b6 = this.N;
        if (b6 == 0) {
            nydVar2.rules.add(new a5c());
        } else if (b6 == 1) {
            nydVar2.rules.add(new b5c(b2));
        } else if (b6 == 2) {
            nydVar2.rules.add(new e5c());
        }
        byte b7 = this.N;
        if (b7 != 0) {
            if (this.I[b7 == 2 ? (char) 0 : (char) 1]) {
                nydVar2.rules.add(new b5c(b3));
            }
        }
        byte b8 = this.N;
        if (this.J[b8]) {
            ArrayList<z4c> arrayList3 = nydVar2.rules;
            if (b8 == 0) {
                arrayList3.add(new b5c(b));
            } else {
                arrayList3.add(new b5c(objArr == true ? 1 : 0));
            }
        }
        atomicInteger2.incrementAndGet();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(nydVar2, new RequestDelegate(this) { // from class: is8
            public final /* synthetic */ PrivacyControlActivity b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final jxb jxbVar) {
                switch (b3) {
                    case 0:
                        final byte b62 = 0;
                        final PrivacyControlActivity privacyControlActivity = this.b;
                        final AtomicInteger atomicInteger3 = atomicInteger2;
                        pm.h3(new Runnable() { // from class: ns8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b72 = b62;
                                AtomicInteger atomicInteger42 = atomicInteger3;
                                TLObject tLObject2 = tLObject;
                                jxb jxbVar2 = jxbVar;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                switch (b72) {
                                    case 0:
                                        privacyControlActivity22.M0(jxbVar2, tLObject2, atomicInteger42);
                                        break;
                                    default:
                                        privacyControlActivity22.N0(jxbVar2, tLObject2, atomicInteger42);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b72 = 1;
                        final PrivacyControlActivity privacyControlActivity2 = this.b;
                        final AtomicInteger atomicInteger4 = atomicInteger2;
                        pm.h3(new Runnable() { // from class: ns8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b722 = b72;
                                AtomicInteger atomicInteger42 = atomicInteger4;
                                TLObject tLObject2 = tLObject;
                                jxb jxbVar2 = jxbVar;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                switch (b722) {
                                    case 0:
                                        privacyControlActivity22.M0(jxbVar2, tLObject2, atomicInteger42);
                                        break;
                                    default:
                                        privacyControlActivity22.N0(jxbVar2, tLObject2, atomicInteger42);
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
            final lyd lydVar2 = new lyd();
            lydVar2.settings = new ryb();
            final qyb qybVar4 = getContactsController().b0;
            qyb qybVar5 = lydVar2.settings;
            qybVar5.archive_and_mute_new_noncontact_peers = qybVar4.archive_and_mute_new_noncontact_peers;
            qybVar5.keep_archived_folders = qybVar4.keep_archived_folders;
            qybVar5.keep_archived_unmuted = qybVar4.keep_archived_unmuted;
            qybVar5.new_noncontact_peers_require_premium = qybVar4.new_noncontact_peers_require_premium;
            qybVar5.noncontact_peers_paid_stars = qybVar4.noncontact_peers_paid_stars;
            qybVar5.hide_read_marks = this.G0;
            qybVar5.display_gifts_button = qybVar4.display_gifts_button;
            atomicInteger = atomicInteger2;
            final byte b9 = 0;
            getConnectionsManager().sendRequest(lydVar2, new RequestDelegate(this) { // from class: js8
                public final /* synthetic */ PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, jxb jxbVar) {
                    switch (b9) {
                        case 0:
                            final byte b10 = 1;
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final qyb qybVar6 = qybVar4;
                            final lyd lydVar3 = lydVar2;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            pm.h3(new Runnable() { // from class: ls8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    t8d c2;
                                    byte b11 = b10;
                                    AtomicInteger atomicInteger4 = atomicInteger3;
                                    lyd lydVar4 = lydVar3;
                                    qyb qybVar7 = qybVar6;
                                    PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                    switch (b11) {
                                        case 0:
                                            if (qybVar7.display_gifts_button != lydVar4.settings.display_gifts_button && (c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = lydVar4.settings.display_gifts_button;
                                                privacyControlActivity2.getMessagesStorage().r2(c2, false);
                                            }
                                            boolean z = lydVar4.settings.display_gifts_button;
                                            privacyControlActivity2.H0 = z;
                                            qybVar7.display_gifts_button = z;
                                            ivb ivbVar = qybVar7.disallowed_stargifts;
                                            if (ivbVar == null) {
                                                ivbVar = new ivb();
                                                qybVar7.disallowed_stargifts = ivbVar;
                                            }
                                            ivb ivbVar2 = lydVar4.settings.disallowed_stargifts;
                                            if (ivbVar2 != null) {
                                                qybVar7.flags |= 64;
                                                boolean z2 = ivbVar2.disallow_unlimited_stargifts;
                                                ivbVar.disallow_unlimited_stargifts = z2;
                                                privacyControlActivity2.J0 = !z2;
                                                boolean z3 = ivbVar2.disallow_limited_stargifts;
                                                ivbVar.disallow_limited_stargifts = z3;
                                                privacyControlActivity2.L0 = !z3;
                                                boolean z4 = ivbVar2.disallow_unique_stargifts;
                                                ivbVar.disallow_unique_stargifts = z4;
                                                privacyControlActivity2.N0 = !z4;
                                                boolean z5 = ivbVar2.disallow_stargifts_from_channels;
                                                ivbVar.disallow_stargifts_from_channels = z5;
                                                privacyControlActivity2.P0 = !z5;
                                                boolean z6 = ivbVar2.disallow_premium_gifts;
                                                ivbVar.disallow_premium_gifts = z6;
                                                privacyControlActivity2.R0 = !z6;
                                            }
                                            if (atomicInteger4.decrementAndGet() == 0) {
                                                privacyControlActivity2.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean z7 = lydVar4.settings.hide_read_marks;
                                            privacyControlActivity2.F0 = z7;
                                            qybVar7.hide_read_marks = z7;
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
                            final qyb qybVar7 = qybVar4;
                            final lyd lydVar4 = lydVar2;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            pm.h3(new Runnable() { // from class: ls8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    t8d c2;
                                    byte b112 = b11;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    lyd lydVar42 = lydVar4;
                                    qyb qybVar72 = qybVar7;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b112) {
                                        case 0:
                                            if (qybVar72.display_gifts_button != lydVar42.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = lydVar42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().r2(c2, false);
                                            }
                                            boolean z = lydVar42.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z;
                                            qybVar72.display_gifts_button = z;
                                            ivb ivbVar = qybVar72.disallowed_stargifts;
                                            if (ivbVar == null) {
                                                ivbVar = new ivb();
                                                qybVar72.disallowed_stargifts = ivbVar;
                                            }
                                            ivb ivbVar2 = lydVar42.settings.disallowed_stargifts;
                                            if (ivbVar2 != null) {
                                                qybVar72.flags |= 64;
                                                boolean z2 = ivbVar2.disallow_unlimited_stargifts;
                                                ivbVar.disallow_unlimited_stargifts = z2;
                                                privacyControlActivity22.J0 = !z2;
                                                boolean z3 = ivbVar2.disallow_limited_stargifts;
                                                ivbVar.disallow_limited_stargifts = z3;
                                                privacyControlActivity22.L0 = !z3;
                                                boolean z4 = ivbVar2.disallow_unique_stargifts;
                                                ivbVar.disallow_unique_stargifts = z4;
                                                privacyControlActivity22.N0 = !z4;
                                                boolean z5 = ivbVar2.disallow_stargifts_from_channels;
                                                ivbVar.disallow_stargifts_from_channels = z5;
                                                privacyControlActivity22.P0 = !z5;
                                                boolean z6 = ivbVar2.disallow_premium_gifts;
                                                ivbVar.disallow_premium_gifts = z6;
                                                privacyControlActivity22.R0 = !z6;
                                            }
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean z7 = lydVar42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z7;
                                            qybVar72.hide_read_marks = z7;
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
            final lyd lydVar3 = new lyd();
            lydVar3.settings = new ryb();
            final qyb qybVar6 = getContactsController().b0;
            qyb qybVar7 = lydVar3.settings;
            qybVar7.archive_and_mute_new_noncontact_peers = qybVar6.archive_and_mute_new_noncontact_peers;
            qybVar7.keep_archived_folders = qybVar6.keep_archived_folders;
            qybVar7.keep_archived_unmuted = qybVar6.keep_archived_unmuted;
            qybVar7.new_noncontact_peers_require_premium = qybVar6.new_noncontact_peers_require_premium;
            qybVar7.noncontact_peers_paid_stars = qybVar6.noncontact_peers_paid_stars;
            qybVar7.hide_read_marks = qybVar6.hide_read_marks;
            qybVar7.display_gifts_button = this.I0;
            if (getUserConfig().p()) {
                qyb qybVar8 = lydVar3.settings;
                qybVar8.flags |= 64;
                qybVar8.disallowed_stargifts = new ivb();
                ivb ivbVar = lydVar3.settings.disallowed_stargifts;
                ivbVar.disallow_unlimited_stargifts = !this.K0;
                ivbVar.disallow_limited_stargifts = !this.M0;
                ivbVar.disallow_unique_stargifts = !this.O0;
                ivbVar.disallow_premium_gifts = !this.S0;
            }
            final byte b10 = 1;
            getConnectionsManager().sendRequest(lydVar3, new RequestDelegate(this) { // from class: js8
                public final /* synthetic */ PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, jxb jxbVar) {
                    switch (b10) {
                        case 0:
                            final byte b102 = 1;
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final qyb qybVar62 = qybVar6;
                            final lyd lydVar32 = lydVar3;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            pm.h3(new Runnable() { // from class: ls8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    t8d c2;
                                    byte b112 = b102;
                                    AtomicInteger atomicInteger42 = atomicInteger3;
                                    lyd lydVar42 = lydVar32;
                                    qyb qybVar72 = qybVar62;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                    switch (b112) {
                                        case 0:
                                            if (qybVar72.display_gifts_button != lydVar42.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = lydVar42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().r2(c2, false);
                                            }
                                            boolean z = lydVar42.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z;
                                            qybVar72.display_gifts_button = z;
                                            ivb ivbVar2 = qybVar72.disallowed_stargifts;
                                            if (ivbVar2 == null) {
                                                ivbVar2 = new ivb();
                                                qybVar72.disallowed_stargifts = ivbVar2;
                                            }
                                            ivb ivbVar22 = lydVar42.settings.disallowed_stargifts;
                                            if (ivbVar22 != null) {
                                                qybVar72.flags |= 64;
                                                boolean z2 = ivbVar22.disallow_unlimited_stargifts;
                                                ivbVar2.disallow_unlimited_stargifts = z2;
                                                privacyControlActivity22.J0 = !z2;
                                                boolean z3 = ivbVar22.disallow_limited_stargifts;
                                                ivbVar2.disallow_limited_stargifts = z3;
                                                privacyControlActivity22.L0 = !z3;
                                                boolean z4 = ivbVar22.disallow_unique_stargifts;
                                                ivbVar2.disallow_unique_stargifts = z4;
                                                privacyControlActivity22.N0 = !z4;
                                                boolean z5 = ivbVar22.disallow_stargifts_from_channels;
                                                ivbVar2.disallow_stargifts_from_channels = z5;
                                                privacyControlActivity22.P0 = !z5;
                                                boolean z6 = ivbVar22.disallow_premium_gifts;
                                                ivbVar2.disallow_premium_gifts = z6;
                                                privacyControlActivity22.R0 = !z6;
                                            }
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean z7 = lydVar42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z7;
                                            qybVar72.hide_read_marks = z7;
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
                            final qyb qybVar72 = qybVar6;
                            final lyd lydVar4 = lydVar3;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            pm.h3(new Runnable() { // from class: ls8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    t8d c2;
                                    byte b112 = b11;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    lyd lydVar42 = lydVar4;
                                    qyb qybVar722 = qybVar72;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b112) {
                                        case 0:
                                            if (qybVar722.display_gifts_button != lydVar42.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = lydVar42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().r2(c2, false);
                                            }
                                            boolean z = lydVar42.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z;
                                            qybVar722.display_gifts_button = z;
                                            ivb ivbVar2 = qybVar722.disallowed_stargifts;
                                            if (ivbVar2 == null) {
                                                ivbVar2 = new ivb();
                                                qybVar722.disallowed_stargifts = ivbVar2;
                                            }
                                            ivb ivbVar22 = lydVar42.settings.disallowed_stargifts;
                                            if (ivbVar22 != null) {
                                                qybVar722.flags |= 64;
                                                boolean z2 = ivbVar22.disallow_unlimited_stargifts;
                                                ivbVar2.disallow_unlimited_stargifts = z2;
                                                privacyControlActivity22.J0 = !z2;
                                                boolean z3 = ivbVar22.disallow_limited_stargifts;
                                                ivbVar2.disallow_limited_stargifts = z3;
                                                privacyControlActivity22.L0 = !z3;
                                                boolean z4 = ivbVar22.disallow_unique_stargifts;
                                                ivbVar2.disallow_unique_stargifts = z4;
                                                privacyControlActivity22.N0 = !z4;
                                                boolean z5 = ivbVar22.disallow_stargifts_from_channels;
                                                ivbVar2.disallow_stargifts_from_channels = z5;
                                                privacyControlActivity22.P0 = !z5;
                                                boolean z6 = ivbVar22.disallow_premium_gifts;
                                                ivbVar2.disallow_premium_gifts = z6;
                                                privacyControlActivity22.R0 = !z6;
                                            }
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean z7 = lydVar42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z7;
                                            qybVar722.hide_read_marks = z7;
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

    public final boolean F0() {
        return (this.O0 || this.K0 || this.M0) ? false : true;
    }

    public final boolean H0(boolean z) {
        if (!this.b.x.f) {
            return true;
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131743139, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131746303, null);
            alertDialog$Builder.j(rf6.M0(2131754169, null), new ms8(this, b));
            alertDialog$Builder.g(rf6.M0(2131747112, null), new ms8(this, (byte) 2));
            showDialog(bfVar);
        }
        return false;
    }

    public final void I0() {
        ivb ivbVar;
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
            qyb qybVar = uv2.r(this.currentAccount).b0;
            byte b3 = (qybVar == null || !qybVar.new_noncontact_peers_require_premium) ? (byte) 0 : (byte) 2;
            this.N = b3;
            this.h = b3;
            this.M = new ArrayList();
            this.L = new ArrayList();
            if (qybVar == null || (qybVar.flags & 32) == 0) {
                this.Q = 10L;
                this.P = 10L;
            } else {
                long k = Utilities.k(qybVar.noncontact_peers_paid_stars, getMessagesController().r4.Z1.f(), 1L);
                this.Q = k;
                this.P = k;
                this.N = (byte) 3;
                this.h = (byte) 3;
            }
            ArrayList v = uv2.r(this.currentAccount).v(13);
            this.L = new ArrayList();
            if (v != null) {
                for (int i2 = 0; i2 < v.size(); i2++) {
                    ypc ypcVar = (ypc) v.get(i2);
                    if (ypcVar instanceof bqc) {
                        bqc bqcVar = (bqc) ypcVar;
                        int size = bqcVar.chats.size();
                        int i3 = 0;
                        while (i3 < size) {
                            i3 = emg.f(i3, 1, -bqcVar.chats.get(i3).longValue(), this.L);
                        }
                    } else if (ypcVar instanceof fqc) {
                        this.L.addAll(((fqc) ypcVar).users);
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
        ArrayList v2 = uv2.r(this.currentAccount).v(i);
        if (v2 == null || v2.size() == 0) {
            this.N = (byte) 1;
        } else {
            Boolean bool2 = null;
            int i4 = 0;
            boolean z4 = false;
            boolean z5 = false;
            char c = 65535;
            while (i4 < v2.size()) {
                ypc ypcVar2 = (ypc) v2.get(i4);
                if (ypcVar2 instanceof bqc) {
                    bqc bqcVar2 = (bqc) ypcVar2;
                    int size2 = bqcVar2.chats.size();
                    int i5 = 0;
                    while (true) {
                        zArr = zArr6;
                        if (i5 >= size2) {
                            break;
                        }
                        i5 = emg.f(i5, 1, -bqcVar2.chats.get(i5).longValue(), this.L);
                        zArr6 = zArr;
                        v2 = v2;
                        bqcVar2 = bqcVar2;
                        zArr4 = zArr4;
                    }
                    arrayList = v2;
                    zArr2 = zArr4;
                } else {
                    zArr = zArr6;
                    arrayList = v2;
                    zArr2 = zArr4;
                    if (ypcVar2 instanceof iqc) {
                        iqc iqcVar = (iqc) ypcVar2;
                        int i6 = 0;
                        for (int size3 = iqcVar.chats.size(); i6 < size3; size3 = size3) {
                            i6 = emg.f(i6, 1, -iqcVar.chats.get(i6).longValue(), this.M);
                            zArr5 = zArr5;
                        }
                    } else {
                        zArr3 = zArr5;
                        if (ypcVar2 instanceof fqc) {
                            this.L.addAll(((fqc) ypcVar2).users);
                        } else if (ypcVar2 instanceof kqc) {
                            this.M.addAll(((kqc) ypcVar2).users);
                        } else if (ypcVar2 instanceof eqc) {
                            z4 = true;
                        } else {
                            if (ypcVar2 instanceof aqc) {
                                bool = Boolean.TRUE;
                            } else if (ypcVar2 instanceof hqc) {
                                bool = Boolean.FALSE;
                            } else {
                                boolean z6 = ypcVar2 instanceof zpc;
                                if (!z6) {
                                    boolean z7 = ypcVar2 instanceof gqc;
                                    if (!z7 || z5) {
                                        if (ypcVar2 instanceof dqc) {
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
            soa soaVar = this.b;
            if (soaVar != null) {
                soaVar.a(false, false);
            }
        }
        arrayList2.clear();
        ArrayList arrayList3 = this.s;
        arrayList3.clear();
        this.h = this.N;
        arrayList2.addAll(this.L);
        arrayList3.addAll(this.M);
        if (i == 6) {
            ArrayList v3 = uv2.r(this.currentAccount).v(7);
            if (v3 == null || v3.size() == 0) {
                this.O = (byte) 0;
            } else {
                int i7 = 0;
                while (true) {
                    if (i7 >= v3.size()) {
                        break;
                    }
                    ypc ypcVar3 = (ypc) v3.get(i7);
                    if (ypcVar3 instanceof zpc) {
                        this.O = (byte) 0;
                        break;
                    } else if (ypcVar3 instanceof gqc) {
                        this.O = (byte) 2;
                        break;
                    } else {
                        if (ypcVar3 instanceof dqc) {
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
            qyb qybVar2 = getContactsController().b0;
            boolean z9 = qybVar2 != null && qybVar2.hide_read_marks;
            this.F0 = z9;
            this.G0 = z9;
        }
        if (i == 12) {
            qyb qybVar3 = getContactsController().b0;
            boolean z10 = qybVar3 != null && qybVar3.display_gifts_button;
            this.H0 = z10;
            this.I0 = z10;
            if (qybVar3 == null || (ivbVar = qybVar3.disallowed_stargifts) == null) {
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
                boolean z11 = !ivbVar.disallow_unlimited_stargifts;
                this.K0 = z11;
                this.J0 = z11;
                boolean z12 = !ivbVar.disallow_limited_stargifts;
                this.M0 = z12;
                this.L0 = z12;
                boolean z13 = !ivbVar.disallow_unique_stargifts;
                this.O0 = z13;
                this.N0 = z13;
                boolean z14 = !ivbVar.disallow_stargifts_from_channels;
                this.Q0 = z14;
                this.P0 = z14;
                boolean z15 = !ivbVar.disallow_premium_gifts;
                this.S0 = z15;
                this.R0 = z15;
            }
        }
        Y0(false);
        pm.a4(this.c);
    }

    public final void J0() {
        qyb qybVar;
        ypc ypcVar;
        this.b.b(false);
        byte b = 1;
        int i = this.H;
        if ((i == 10 || i == 1 || i == 2) && this.N != 0 && (qybVar = uv2.r(this.currentAccount).b0) != null && (qybVar.new_noncontact_peers_require_premium || qybVar.noncontact_peers_paid_stars > 0)) {
            int[] iArr = {1, 2};
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = iArr[i2];
                ArrayList v = uv2.r(this.currentAccount).v(i3);
                if (i3 != i) {
                    if (v != null) {
                        int size = v.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = v.get(i4);
                            i4++;
                            ypc ypcVar2 = (ypc) obj;
                            if (zpc.class.isInstance(ypcVar2)) {
                                ypcVar = (ypc) zpc.class.cast(ypcVar2);
                                break;
                            }
                        }
                    }
                    ypcVar = null;
                    if (ypcVar != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                        String M0 = rf6.M0(i3 == 1 ? 2131752070 : 2131752072, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = rf6.M0(i3 == 1 ? 2131752071 : 2131752073, null);
                        alertDialog$Builder.j(rf6.M0(2131752069, null), new qi((Object) this, i3, (byte) 19));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), new ms8(this, b));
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

    public final /* synthetic */ void L0(jxb jxbVar, TLObject tLObject, boolean[] zArr) {
        if (jxbVar != null) {
            T0();
            return;
        }
        qed qedVar = (qed) tLObject;
        gg7.w1(this.currentAccount).o4(qedVar.users, false);
        gg7.w1(this.currentAccount).h4(qedVar.chats, false);
        uv2.r(this.currentAccount).M(13, qedVar.rules);
        pm.h3(new as8(this, zArr, (byte) 2));
    }

    public final void M0(jxb jxbVar, TLObject tLObject, AtomicInteger atomicInteger) {
        if (jxbVar != null) {
            j41.b0(this).f0(jxbVar, false);
            return;
        }
        uv2.r(this.currentAccount).M(7, ((qed) tLObject).rules);
        if (atomicInteger.decrementAndGet() == 0) {
            J0();
        }
    }

    public final /* synthetic */ void N0(jxb jxbVar, TLObject tLObject, AtomicInteger atomicInteger) {
        if (jxbVar != null) {
            T0();
            return;
        }
        qed qedVar = (qed) tLObject;
        gg7.w1(this.currentAccount).o4(qedVar.users, false);
        gg7.w1(this.currentAccount).h4(qedVar.chats, false);
        uv2.r(this.currentAccount).M(this.H, qedVar.rules);
        if (atomicInteger.decrementAndGet() == 0) {
            J0();
        }
    }

    public final void O0() {
        TLRPC.Photo photo;
        this.C0 = null;
        this.D0 = null;
        t8d c2 = getMessagesController().c2(getUserConfig().n);
        if (c2 == null || (photo = c2.fallback_photo) == null) {
            return;
        }
        c2.flags &= -4194305;
        c2.fallback_photo = null;
        getMessagesStorage().r2(c2, true);
        V0();
        Y0(true);
        x4c x4cVar = new x4c((byte) 0);
        x4cVar.id = photo.id;
        x4cVar.access_hash = photo.access_hash;
        byte[] bArr = photo.file_reference;
        x4cVar.file_reference = bArr;
        if (bArr == null) {
            x4cVar.file_reference = new byte[0];
        }
        gg7.w1(this.currentAccount).k0(x4cVar);
        ws7.f(this.currentAccount).k(ws7.e0, new Object[0]);
    }

    public final void P0(int i, View view) {
        boolean z;
        byte b;
        dy0 dy0Var = dy0.H;
        byte b2 = 1;
        if (i == this.currentPhotoForRestRow) {
            bf bfVar = sk.L(getParentActivity(), rf6.M0(2131745820, null), rf6.M0(2131745821, null), rf6.M0(2131745852, null), new ks8(this, b2), null).a;
            bfVar.show();
            bfVar.i();
            return;
        }
        byte b3 = 10;
        byte b4 = 2;
        r9 = false;
        boolean z2 = false;
        if (i == this.photoForRestRow) {
            hr5 hr5Var = this.x0;
            if (hr5Var != null) {
                hr5Var.n(false, new ud(b3), new of8(this, b4), 0);
                this.y0.I(0);
                this.y0.L(43);
                this.z0.e.d();
                return;
            }
            return;
        }
        if (this.H == 10 && i == this.T && !getMessagesController().r4.F2.f && !getUserConfig().p()) {
            j41.b0(this).L(R.raw.star_premium_2, rf6.M0(2131747303, null), pm.X2(rf6.M0(2131747304, null)), rf6.M0(2131747305, null), new ks8(this, b4)).j();
            dy0Var.a();
            int i2 = -this.T0;
            this.T0 = i2;
            pm.F3(i2, view, null);
            return;
        }
        byte b5 = 3;
        if (this.H == 8 && ((i == this.T || i == this.nobodyRow) && !getUserConfig().p())) {
            j41.b0(this).L(R.raw.star_premium_2, rf6.M0(2131747303, null), pm.X2(rf6.M0(2131747304, null)), rf6.M0(2131747305, null), new ks8(this, b5)).j();
            dy0Var.a();
            int i3 = -this.T0;
            this.T0 = i3;
            pm.F3(i3, view, null);
            return;
        }
        if (i == this.nobodyRow || i == this.everybodyRow || i == this.T || i == this.l0) {
            if (this.H == 12 && F0()) {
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
            c41.e();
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
            if (this.H == 12 && F0()) {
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
            mg5 mg5Var = new mg5(bundle);
            if (this.H == 10) {
                mg5Var.P = rf6.M0(2131745822, null);
            }
            if (i == this.X) {
                if (this.I[this.N == 2 ? (char) 0 : (char) 1]) {
                    z = true;
                    if (z3 && this.J[this.N]) {
                        z2 = true;
                    }
                    mg5Var.A0(arrayList, z, z2);
                    mg5Var.x = new tp3(i, this, z3);
                    mg5Var.i0 = true;
                    presentFragment(mg5Var);
                    return;
                }
            }
            z = false;
            if (z3) {
                z2 = true;
            }
            mg5Var.A0(arrayList, z, z2);
            mg5Var.x = new tp3(i, this, z3);
            mg5Var.i0 = true;
            presentFragment(mg5Var);
            return;
        }
        if (i == this.g0) {
            presentFragment(new PrivacyControlActivity(3, false));
            return;
        }
        if (i == this.readRow) {
            this.G0 = !this.G0;
            W0();
            ((vre) view).setChecked(this.G0);
            return;
        }
        if (i == this.j0) {
            presentFragment(new PremiumPreviewFragment(0, "lastseen"));
            return;
        }
        if (i == this.showGiftIconRow) {
            this.I0 = !this.I0;
            W0();
            ((vre) view).setChecked(this.I0);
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
            boolean F0 = F0();
            this.M0 = !this.M0;
            W0();
            vre vreVar = (vre) view;
            vreVar.setChecked(this.M0);
            if (this.M0 && !getUserConfig().p()) {
                vreVar.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (F0 != F0()) {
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
            boolean F02 = F0();
            this.K0 = !this.K0;
            W0();
            vre vreVar2 = (vre) view;
            vreVar2.setChecked(this.K0);
            if (this.K0 && !getUserConfig().p()) {
                vreVar2.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (F02 != F0()) {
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
            boolean F03 = F0();
            this.O0 = !this.O0;
            W0();
            vre vreVar3 = (vre) view;
            vreVar3.setChecked(this.O0);
            if (this.O0 && !getUserConfig().p()) {
                vreVar3.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (F03 != F0()) {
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
            boolean F04 = F0();
            this.Q0 = !this.Q0;
            W0();
            vre vreVar4 = (vre) view;
            vreVar4.setChecked(this.Q0);
            if (this.Q0 && !getUserConfig().p()) {
                vreVar4.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (F04 != F0()) {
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
            boolean F05 = F0();
            this.S0 = !this.S0;
            W0();
            vre vreVar5 = (vre) view;
            vreVar5.setChecked(this.S0);
            if (this.S0 && !getUserConfig().p()) {
                vreVar5.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (F05 != F0()) {
                Y0(true);
                pm.a4(this.c);
            }
        }
    }

    public final void Q0(TLObject tLObject) {
        if (tLObject != null) {
            jsd jsdVar = (jsd) tLObject;
            t8d c2 = getMessagesController().c2(getUserConfig().n);
            c2.flags |= TLObject.FLAG_22;
            c2.fallback_photo = jsdVar.photo;
            getMessagesStorage().r2(c2, true);
            ws7.f(this.currentAccount).k(ws7.e0, new Object[0]);
            TLRPC.PhotoSize y = le4.y(jsdVar.photo.sizes, 100, false, null, false);
            TLRPC.PhotoSize y2 = le4.y(jsdVar.photo.sizes, 1000, false, null, false);
            if (y != null && this.C0 != null) {
                le4.I(this.currentAccount);
                File M = le4.M(y, null, true, true);
                le4.I(this.currentAccount);
                le4.M(this.C0, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.C0.location.volume_id);
                sb.append("_");
                String l = loa.l(sb, this.C0.location.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                sq5.z().P(l, loa.l(sb2, y.location.local_id, "@50_50"), tq5.e(y.location));
            }
            if (y2 == null || this.C0 == null) {
                return;
            }
            le4.I(this.currentAccount);
            File M2 = le4.M(y2, null, true, true);
            le4.I(this.currentAccount);
            le4.M(this.C0.location, null, true, true).renameTo(M2);
        }
    }

    public final void R0() {
        if (getParentActivity() == null) {
            return;
        }
        int i = this.H;
        if (i == 10 && this.N == 3 && !getUserConfig().p()) {
            showDialog(new gq8((org.telegram.ui.ActionBar.e) this, 27, true));
            return;
        }
        if (this.N != 0 && i == 0 && !getUserConfig().p()) {
            SharedPreferences g1 = gg7.g1();
            if (!g1.getBoolean("privacyAlertShowed", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                bf bfVar = alertDialog$Builder.a;
                if (i == 1) {
                    bfVar.X = rf6.M0(2131742190, null);
                } else {
                    bfVar.X = rf6.M0(2131751608, null);
                }
                bfVar.V = rf6.M0(R.string.AppName, null);
                alertDialog$Builder.j(rf6.M0(2131747363, null), new ga8((Object) this, (Object) g1, (byte) 15));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                showDialog(bfVar);
                return;
            }
        }
        E0();
    }

    public final void S0() {
        b58 b58Var;
        b58 b58Var2 = this.d;
        if (b58Var2 != null) {
            ((z77) b58Var2.f).k.fwd_from.from_id = new wnc();
            byte b = this.N;
            if (b == 0) {
                String M0 = rf6.M0(2131746368, null);
                wj5 wj5Var = this.e;
                if (wj5Var != null) {
                    wj5Var.v(M0);
                }
                b58Var = this.d;
                ((z77) b58Var.f).k.fwd_from.from_id.user_id = 1L;
            } else if (b == 1) {
                String M02 = rf6.M0(2131746364, null);
                wj5 wj5Var2 = this.e;
                if (wj5Var2 != null) {
                    wj5Var2.v(M02);
                }
                b58Var = this.d;
                ((z77) b58Var.f).k.fwd_from.from_id.user_id = 0L;
            } else {
                String M03 = rf6.M0(2131746369, null);
                wj5 wj5Var3 = this.e;
                if (wj5Var3 != null) {
                    wj5Var3.v(M03);
                }
                b58Var = this.d;
                ((z77) b58Var.f).k.fwd_from.from_id.user_id = 1L;
            }
            ((hc2) b58Var.c).P1();
        }
    }

    public final void T0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(R.string.AppName, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131746371, null);
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        showDialog(bfVar);
    }

    public final void U0() {
        j41.b0(this).L(R.raw.star_premium_2, rf6.M0(2131747303, null), pm.X2(rf6.M0(2131747304, null)), rf6.M0(2131747305, null), new ks8(this, (byte) 0)).j();
    }

    public final void V0() {
        TLRPC.PhotoSize photoSize;
        rre rreVar = this.z0;
        if (rreVar != null) {
            if (this.C0 == null) {
                rreVar.getTextView().k(rf6.a0("SetPhotoForRest", null, 2131745040, new Object[0]));
                this.z0.setNeedDivider(false);
            } else {
                rreVar.getTextView().k(rf6.a0("UpdatePhotoForRest", null, 2131743230, new Object[0]));
                this.z0.setNeedDivider(true);
            }
        }
        wf0 wf0Var = this.A0;
        if (wf0Var == null || (photoSize = this.C0) == null) {
            return;
        }
        TLRPC.Photo photo = this.D0;
        if (photo != null) {
            wf0Var.n(tq5.j(photoSize, photo), "50_50", null, zhf.h(this.currentAccount).f());
        } else {
            wf0Var.n(tq5.e(photoSize.location), "50_50", null, zhf.h(this.currentAccount).f());
        }
    }

    public final void W0() {
        this.b.a(K0(), true);
    }

    public final void X0() {
        b58 b58Var;
        if (this.e == null || (b58Var = this.d) == null || this.fragmentView == null) {
            return;
        }
        if (b58Var.getParent() != this.c || !this.d.isAttachedToWindow()) {
            this.e.f(false);
            return;
        }
        b58 b58Var2 = this.d;
        int[] iArr = this.f;
        b58Var2.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        this.fragmentView.getLocationInWindow(iArr);
        this.e.z(((hc2) this.d.c).getForwardNameCenterX() + ((hc2) this.d.c).getLeft() + (i - iArr[0]), pm.M(44.0f) + this.d.getPaddingTop() + (i2 - iArr[1]), false);
    }

    public final void Y0(boolean z) {
        qs8 qs8Var;
        int i;
        ArrayList arrayList;
        byte b;
        t8d c2;
        if (z) {
            qs8Var = new qs8(this);
            qs8Var.e(qs8Var.b);
            qs8Var.a = this.w0;
        } else {
            qs8Var = null;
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
        ts8 ts8Var = this.a;
        if (ts8Var != null) {
            if (!z) {
                ts8Var.f();
                return;
            }
            int childCount = this.c.getChildCount();
            for (int i28 = 0; i28 < childCount; i28++) {
                View childAt = this.c.getChildAt(i28);
                if (childAt instanceof h79) {
                    rb9 rb9Var = this.c;
                    View I = rb9Var.I(childAt);
                    rc9 W = I == null ? null : rb9Var.W(I);
                    if (W != null) {
                        int b3 = W.b();
                        h79 h79Var = (h79) childAt;
                        int i29 = this.everybodyRow;
                        if (b3 == i29 || b3 == this.T || b3 == this.nobodyRow || b3 == this.l0) {
                            h79Var.a(this.N == (b3 == i29 ? (byte) 0 : b3 == this.T ? (byte) 2 : b3 == this.nobodyRow ? (byte) 1 : (byte) 3), true);
                        } else {
                            h79Var.a(this.O == (b3 == this.c0 ? (byte) 1 : (byte) 0), true);
                        }
                    }
                }
            }
            qs8Var.e(qs8Var.c);
            f48.a(qs8Var, true).c(this.a);
            pm.a4(this.c);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.dd));
        hashSet.add(Integer.valueOf(ave.xb));
        hashSet.add(Integer.valueOf(ave.wb));
        hashSet.add(Integer.valueOf(ave.vb));
        hashSet.add(Integer.valueOf(ave.ub));
        hashSet.add(Integer.valueOf(ave.nb));
        hashSet.add(Integer.valueOf(ave.mb));
        hashSet.add(Integer.valueOf(ave.qb));
        hashSet.add(Integer.valueOf(ave.pb));
        hashSet.add(Integer.valueOf(ave.ob));
        hashSet.add(Integer.valueOf(ave.lb));
        hashSet.add(Integer.valueOf(ave.na));
        hashSet.add(Integer.valueOf(ave.Oc));
        hashSet.add(Integer.valueOf(ave.la));
        hashSet.add(Integer.valueOf(ave.b7));
        hashSet.add(Integer.valueOf(ave.a7));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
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
            this.d = new b58(this, context);
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        byte b = 11;
        byte b2 = 3;
        if (i == 6) {
            this.simpleActionBar.setTitle(rf6.M0(2131746323, null));
        } else if (i == 5) {
            this.simpleActionBar.setTitle(rf6.M0(2131746370, null));
        } else if (i == 4) {
            this.simpleActionBar.setTitle(rf6.M0(2131746310, null));
        } else if (i == 9) {
            this.simpleActionBar.setTitle(rf6.M0(2131746400, null));
        } else if (i == 14) {
            this.simpleActionBar.setTitle(rf6.M0(2131746337, null));
        } else if (i == 3) {
            this.simpleActionBar.setTitle(rf6.M0(2131746333, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(rf6.M0(2131752539, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(rf6.M0(2131746350, null));
        } else if (i == 8) {
            this.simpleActionBar.setTitle(rf6.M0(2131746291, null));
        } else if (i == 0) {
            this.simpleActionBar.setTitle(rf6.M0(2131746348, null));
        } else if (i == 10) {
            this.simpleActionBar.setTitle(rf6.M0(2131746343, null));
        } else if (i == 11) {
            this.simpleActionBar.setTitle(rf6.M0(2131746393, null));
        } else if (i == 12) {
            this.simpleActionBar.setTitle(rf6.M0(2131746362, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, b2));
        this.simpleActionBar.E();
        soa D = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        this.b = D;
        D.a(K0(), false);
        this.a = new ts8(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.c = rb9Var;
        rb9Var.z1();
        this.c.setLayoutManager(new l86(1, false));
        this.c.setSectionsDrawBackground(true);
        this.c.setVerticalScrollBarEnabled(false);
        ((ad3) this.c.getItemAnimator()).C = false;
        frameLayout.addView(this.c, g2i.c(-1.0f, -1));
        if (this.d != null) {
            wj5 wj5Var = new wj5(context, 1);
            wj5Var.r(true);
            wj5Var.h = pm.M(250.0f);
            wj5Var.d = -1L;
            wj5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
            wj5Var.a0 = false;
            this.e = wj5Var;
            wj5Var.setPadding(pm.M(19.0f), 0, pm.M(19.0f), 0);
            this.e.l(getBaseSimpleGlass().c, null);
            frameLayout.addView(this.e, g2i.e(-1, ws7.f2, 55));
            this.c.l(new q87(this, b));
        }
        this.c.setAdapter(this.a);
        this.c.setOnItemClickListener(new si4(this, (byte) 26));
        ps8 ps8Var = new ps8(this);
        ps8Var.n(350L);
        ps8Var.o(t43.h);
        ps8Var.C = false;
        this.c.setItemAnimator(ps8Var);
        S0();
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        b58 b58Var;
        if (i == ws7.m0) {
            I0();
            return;
        }
        if (i == ws7.r4) {
            this.c.n1();
        } else {
            if (i != ws7.I4 || (b58Var = this.d) == null) {
                return;
            }
            b58Var.invalidate();
        }
    }

    @Override // gr5
    public final boolean e() {
        return true;
    }

    @Override // gr5
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override // gr5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Pc));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Qc));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Fd));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Lb));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Hd));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Nb));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Jd));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ob));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ld));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Qb));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Yd));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.dc));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Zd));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Yb));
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
        ws7.f(this.currentAccount).b(this, ws7.m0);
        ws7.e().b(this, ws7.I4);
        ws7.e().b(this, ws7.r4);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.m0);
        ws7.e().n(this, ws7.I4);
        ws7.e().n(this, ws7.r4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        hr5 hr5Var = this.x0;
        if (hr5Var != null) {
            hr5Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        Y0(false);
        hr5 hr5Var = this.x0;
        if (hr5Var != null) {
            hr5Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            b58 b58Var = this.d;
            if (b58Var != null) {
                b58Var.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // gr5
    public final void b0() {
    }

    @Override // gr5
    public final void M(float f) {
    }

    @Override // gr5
    public final void V(boolean z, boolean z2) {
    }

    public PrivacyControlActivity(int i) {
        this(i, false);
    }
}

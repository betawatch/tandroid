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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class PrivacyControlActivity extends org.telegram.ui.ActionBar.e implements ax7, pu5 {
    public cg0 A0;
    public aw2 B0;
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
    public sx8 a;
    public int a0;
    public jva b;
    public int b0;
    public ch9 c;
    public int c0;
    private int currentPhotoForRestRow;
    public tx8 d;
    public int d0;
    public an5 e;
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
    public final qu5 x0;
    public final boolean[] y;
    public ic9 y0;
    public pie z0;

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
            jx2.r(this.currentAccount).D(false);
        }
        if (i == 4) {
            qu5 qu5Var = new qu5(0, true, true);
            this.x0 = qu5Var;
            qu5Var.a = this;
            qu5Var.b = this;
            l2d c2 = getMessagesController().c2(getUserConfig().n);
            if (!faf.s(c2) || (y = pg4.y(c2.fallback_photo.sizes, 1000, false, null, false)) == null) {
                return;
            }
            this.C0 = y;
            this.D0 = c2.fallback_photo;
        }
    }

    @Override // pu5
    public final boolean B() {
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
                    lpd lpdVar = new lpd();
                    lpdVar.key = x8c.f;
                    lpdVar.rules.add(new d9c());
                    if (this.N != 0 && this.L.size() > 0) {
                        e9c e9cVar = new e9c();
                        b9c b9cVar = new b9c();
                        for (int i2 = 0; i2 < this.L.size(); i2++) {
                            Long l = (Long) this.L.get(i2);
                            long longValue = l.longValue();
                            if (gj3.D(longValue)) {
                                k2d b22 = mk7.w1(this.currentAccount).b2(l);
                                if (b22 != null) {
                                    e9cVar.users.add(mk7.w1(this.currentAccount).u1(b22));
                                }
                            } else {
                                b9cVar.chats.add(Long.valueOf(-longValue));
                            }
                        }
                        lpdVar.rules.add(e9cVar);
                        lpdVar.rules.add(b9cVar);
                    }
                    getConnectionsManager().sendRequest(lpdVar, new se7(this, zArr, (byte) 13));
                }
            }
            jpd jpdVar = new jpd();
            jpdVar.settings = new p3c();
            o3c o3cVar = getContactsController().b0;
            if (o3cVar != null) {
                o3c o3cVar2 = jpdVar.settings;
                o3cVar2.flags = o3cVar.flags;
                o3cVar2.disallowed_stargifts = o3cVar.disallowed_stargifts;
                o3cVar2.archive_and_mute_new_noncontact_peers = o3cVar.archive_and_mute_new_noncontact_peers;
                o3cVar2.noncontact_peers_paid_stars = o3cVar.noncontact_peers_paid_stars;
                o3cVar2.keep_archived_folders = o3cVar.keep_archived_folders;
                o3cVar2.keep_archived_unmuted = o3cVar.keep_archived_unmuted;
                o3cVar2.hide_read_marks = o3cVar.hide_read_marks;
            }
            byte b4 = this.N;
            o3c o3cVar3 = jpdVar.settings;
            if (b4 == 3) {
                o3cVar3.flags |= 32;
                o3cVar3.noncontact_peers_paid_stars = this.Q;
                o3cVar3.new_noncontact_peers_require_premium = false;
            } else {
                o3cVar3.flags |= 32;
                o3cVar3.noncontact_peers_paid_stars = 0L;
                o3cVar3.new_noncontact_peers_require_premium = b4 == 2;
            }
            getConnectionsManager().sendRequest(jpdVar, new rv0((Object) this, (Object) zArr, (Object) o3cVar, (Object) jpdVar, (byte) 16));
            return;
        }
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        lpd lpdVar2 = new lpd();
        if (i == 6) {
            lpdVar2.key = x8c.n;
            if (this.N == 1) {
                lpd lpdVar3 = new lpd();
                lpdVar3.key = x8c.b;
                byte b5 = this.O;
                ArrayList<y8c> arrayList2 = lpdVar3.rules;
                if (b5 == 0) {
                    arrayList2.add(new z8c());
                } else {
                    arrayList2.add(new d9c());
                }
                atomicInteger2.incrementAndGet();
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
                final Object[] objArr3 = objArr2 == true ? 1 : 0;
                connectionsManager.sendRequest(lpdVar3, new RequestDelegate(this) { // from class: hx8
                    public final /* synthetic */ PrivacyControlActivity b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (objArr3) {
                            case 0:
                                final byte b6 = 0;
                                final PrivacyControlActivity privacyControlActivity = this.b;
                                final AtomicInteger atomicInteger3 = atomicInteger2;
                                nm.h3(new Runnable() { // from class: kx8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b6;
                                        AtomicInteger atomicInteger4 = atomicInteger3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                        switch (b7) {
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
                                final byte b7 = 1;
                                final PrivacyControlActivity privacyControlActivity2 = this.b;
                                final AtomicInteger atomicInteger4 = atomicInteger2;
                                nm.h3(new Runnable() { // from class: kx8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b72 = b7;
                                        AtomicInteger atomicInteger42 = atomicInteger4;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                        switch (b72) {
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
            lpdVar2.key = x8c.e;
        } else if (i == 4) {
            lpdVar2.key = x8c.s;
        } else if (i == 9) {
            lpdVar2.key = x8c.a;
        } else if (i == 14) {
            lpdVar2.key = x8c.w;
        } else if (i == 3) {
            lpdVar2.key = x8c.r;
        } else if (i == 2) {
            lpdVar2.key = x8c.h;
        } else if (i == 1) {
            lpdVar2.key = x8c.d;
        } else if (i == 8) {
            lpdVar2.key = x8c.H;
        } else if (i == 11) {
            lpdVar2.key = x8c.c;
        } else if (i == 12) {
            lpdVar2.key = x8c.x;
        } else {
            lpdVar2.key = x8c.y;
        }
        if (this.N != 0 && this.L.size() > 0) {
            e9c e9cVar2 = new e9c();
            b9c b9cVar2 = new b9c();
            for (int i3 = 0; i3 < this.L.size(); i3++) {
                Long l2 = (Long) this.L.get(i3);
                long longValue2 = l2.longValue();
                if (gj3.D(longValue2)) {
                    k2d b23 = mk7.w1(this.currentAccount).b2(l2);
                    if (b23 != null) {
                        e9cVar2.users.add(mk7.w1(this.currentAccount).u1(b23));
                    }
                } else {
                    b9cVar2.chats.add(Long.valueOf(-longValue2));
                }
            }
            lpdVar2.rules.add(e9cVar2);
            lpdVar2.rules.add(b9cVar2);
        }
        if (this.N != 1 && this.M.size() > 0) {
            g9c g9cVar = new g9c();
            f9c f9cVar = new f9c();
            for (int i4 = 0; i4 < this.M.size(); i4++) {
                Long l3 = (Long) this.M.get(i4);
                long longValue3 = l3.longValue();
                if (gj3.D(longValue3)) {
                    k2d b24 = getMessagesController().b2(l3);
                    if (b24 != null) {
                        g9cVar.users.add(getMessagesController().u1(b24));
                    }
                } else {
                    f9cVar.chats.add(Long.valueOf(-longValue3));
                }
            }
            lpdVar2.rules.add(g9cVar);
            lpdVar2.rules.add(f9cVar);
        }
        byte b6 = this.N;
        if (b6 == 0) {
            lpdVar2.rules.add(new z8c());
        } else if (b6 == 1) {
            lpdVar2.rules.add(new a9c(b2));
        } else if (b6 == 2) {
            lpdVar2.rules.add(new d9c());
        }
        byte b7 = this.N;
        if (b7 != 0) {
            if (this.I[b7 == 2 ? (char) 0 : (char) 1]) {
                lpdVar2.rules.add(new a9c(b3));
            }
        }
        byte b8 = this.N;
        if (this.J[b8]) {
            ArrayList<y8c> arrayList3 = lpdVar2.rules;
            if (b8 == 0) {
                arrayList3.add(new a9c(b));
            } else {
                arrayList3.add(new a9c(objArr == true ? 1 : 0));
            }
        }
        atomicInteger2.incrementAndGet();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(lpdVar2, new RequestDelegate(this) { // from class: hx8
            public final /* synthetic */ PrivacyControlActivity b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                switch (b3) {
                    case 0:
                        final byte b62 = 0;
                        final PrivacyControlActivity privacyControlActivity = this.b;
                        final AtomicInteger atomicInteger3 = atomicInteger2;
                        nm.h3(new Runnable() { // from class: kx8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b72 = b62;
                                AtomicInteger atomicInteger42 = atomicInteger3;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                switch (b72) {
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
                        final byte b72 = 1;
                        final PrivacyControlActivity privacyControlActivity2 = this.b;
                        final AtomicInteger atomicInteger4 = atomicInteger2;
                        nm.h3(new Runnable() { // from class: kx8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b722 = b72;
                                AtomicInteger atomicInteger42 = atomicInteger4;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                switch (b722) {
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
            final jpd jpdVar2 = new jpd();
            jpdVar2.settings = new p3c();
            final o3c o3cVar4 = getContactsController().b0;
            o3c o3cVar5 = jpdVar2.settings;
            o3cVar5.archive_and_mute_new_noncontact_peers = o3cVar4.archive_and_mute_new_noncontact_peers;
            o3cVar5.keep_archived_folders = o3cVar4.keep_archived_folders;
            o3cVar5.keep_archived_unmuted = o3cVar4.keep_archived_unmuted;
            o3cVar5.new_noncontact_peers_require_premium = o3cVar4.new_noncontact_peers_require_premium;
            o3cVar5.noncontact_peers_paid_stars = o3cVar4.noncontact_peers_paid_stars;
            o3cVar5.hide_read_marks = this.G0;
            o3cVar5.display_gifts_button = o3cVar4.display_gifts_button;
            atomicInteger = atomicInteger2;
            final byte b9 = 0;
            getConnectionsManager().sendRequest(jpdVar2, new RequestDelegate(this) { // from class: ix8
                public final /* synthetic */ PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b9) {
                        case 0:
                            final byte b10 = 0;
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final o3c o3cVar6 = o3cVar4;
                            final jpd jpdVar3 = jpdVar2;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            nm.h3(new Runnable() { // from class: lx8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    l2d c2;
                                    byte b11 = b10;
                                    AtomicInteger atomicInteger4 = atomicInteger3;
                                    jpd jpdVar4 = jpdVar3;
                                    o3c o3cVar7 = o3cVar6;
                                    PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                    switch (b11) {
                                        case 0:
                                            boolean z = jpdVar4.settings.hide_read_marks;
                                            privacyControlActivity2.F0 = z;
                                            o3cVar7.hide_read_marks = z;
                                            if (atomicInteger4.decrementAndGet() == 0) {
                                                privacyControlActivity2.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (o3cVar7.display_gifts_button != jpdVar4.settings.display_gifts_button && (c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = jpdVar4.settings.display_gifts_button;
                                                privacyControlActivity2.getMessagesStorage().r2(c2, false);
                                            }
                                            boolean z2 = jpdVar4.settings.display_gifts_button;
                                            privacyControlActivity2.H0 = z2;
                                            o3cVar7.display_gifts_button = z2;
                                            t0c t0cVar = o3cVar7.disallowed_stargifts;
                                            if (t0cVar == null) {
                                                t0cVar = new t0c();
                                                o3cVar7.disallowed_stargifts = t0cVar;
                                            }
                                            t0c t0cVar2 = jpdVar4.settings.disallowed_stargifts;
                                            if (t0cVar2 != null) {
                                                o3cVar7.flags |= 64;
                                                boolean z3 = t0cVar2.disallow_unlimited_stargifts;
                                                t0cVar.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity2.J0 = !z3;
                                                boolean z4 = t0cVar2.disallow_limited_stargifts;
                                                t0cVar.disallow_limited_stargifts = z4;
                                                privacyControlActivity2.L0 = !z4;
                                                boolean z5 = t0cVar2.disallow_unique_stargifts;
                                                t0cVar.disallow_unique_stargifts = z5;
                                                privacyControlActivity2.N0 = !z5;
                                                boolean z6 = t0cVar2.disallow_stargifts_from_channels;
                                                t0cVar.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity2.P0 = !z6;
                                                boolean z7 = t0cVar2.disallow_premium_gifts;
                                                t0cVar.disallow_premium_gifts = z7;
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
                            final byte b11 = 1;
                            final PrivacyControlActivity privacyControlActivity2 = this.b;
                            final o3c o3cVar7 = o3cVar4;
                            final jpd jpdVar4 = jpdVar2;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            nm.h3(new Runnable() { // from class: lx8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    l2d c2;
                                    byte b112 = b11;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    jpd jpdVar42 = jpdVar4;
                                    o3c o3cVar72 = o3cVar7;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b112) {
                                        case 0:
                                            boolean z = jpdVar42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z;
                                            o3cVar72.hide_read_marks = z;
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (o3cVar72.display_gifts_button != jpdVar42.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = jpdVar42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().r2(c2, false);
                                            }
                                            boolean z2 = jpdVar42.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z2;
                                            o3cVar72.display_gifts_button = z2;
                                            t0c t0cVar = o3cVar72.disallowed_stargifts;
                                            if (t0cVar == null) {
                                                t0cVar = new t0c();
                                                o3cVar72.disallowed_stargifts = t0cVar;
                                            }
                                            t0c t0cVar2 = jpdVar42.settings.disallowed_stargifts;
                                            if (t0cVar2 != null) {
                                                o3cVar72.flags |= 64;
                                                boolean z3 = t0cVar2.disallow_unlimited_stargifts;
                                                t0cVar.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity22.J0 = !z3;
                                                boolean z4 = t0cVar2.disallow_limited_stargifts;
                                                t0cVar.disallow_limited_stargifts = z4;
                                                privacyControlActivity22.L0 = !z4;
                                                boolean z5 = t0cVar2.disallow_unique_stargifts;
                                                t0cVar.disallow_unique_stargifts = z5;
                                                privacyControlActivity22.N0 = !z5;
                                                boolean z6 = t0cVar2.disallow_stargifts_from_channels;
                                                t0cVar.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity22.P0 = !z6;
                                                boolean z7 = t0cVar2.disallow_premium_gifts;
                                                t0cVar.disallow_premium_gifts = z7;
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
            final jpd jpdVar3 = new jpd();
            jpdVar3.settings = new p3c();
            final o3c o3cVar6 = getContactsController().b0;
            o3c o3cVar7 = jpdVar3.settings;
            o3cVar7.archive_and_mute_new_noncontact_peers = o3cVar6.archive_and_mute_new_noncontact_peers;
            o3cVar7.keep_archived_folders = o3cVar6.keep_archived_folders;
            o3cVar7.keep_archived_unmuted = o3cVar6.keep_archived_unmuted;
            o3cVar7.new_noncontact_peers_require_premium = o3cVar6.new_noncontact_peers_require_premium;
            o3cVar7.noncontact_peers_paid_stars = o3cVar6.noncontact_peers_paid_stars;
            o3cVar7.hide_read_marks = o3cVar6.hide_read_marks;
            o3cVar7.display_gifts_button = this.I0;
            if (getUserConfig().p()) {
                o3c o3cVar8 = jpdVar3.settings;
                o3cVar8.flags |= 64;
                o3cVar8.disallowed_stargifts = new t0c();
                t0c t0cVar = jpdVar3.settings.disallowed_stargifts;
                t0cVar.disallow_unlimited_stargifts = !this.K0;
                t0cVar.disallow_limited_stargifts = !this.M0;
                t0cVar.disallow_unique_stargifts = !this.O0;
                t0cVar.disallow_premium_gifts = !this.S0;
            }
            final byte b10 = 1;
            getConnectionsManager().sendRequest(jpdVar3, new RequestDelegate(this) { // from class: ix8
                public final /* synthetic */ PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b10) {
                        case 0:
                            final byte b102 = 0;
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final o3c o3cVar62 = o3cVar6;
                            final jpd jpdVar32 = jpdVar3;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            nm.h3(new Runnable() { // from class: lx8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    l2d c2;
                                    byte b112 = b102;
                                    AtomicInteger atomicInteger42 = atomicInteger3;
                                    jpd jpdVar42 = jpdVar32;
                                    o3c o3cVar72 = o3cVar62;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                    switch (b112) {
                                        case 0:
                                            boolean z = jpdVar42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z;
                                            o3cVar72.hide_read_marks = z;
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (o3cVar72.display_gifts_button != jpdVar42.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = jpdVar42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().r2(c2, false);
                                            }
                                            boolean z2 = jpdVar42.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z2;
                                            o3cVar72.display_gifts_button = z2;
                                            t0c t0cVar2 = o3cVar72.disallowed_stargifts;
                                            if (t0cVar2 == null) {
                                                t0cVar2 = new t0c();
                                                o3cVar72.disallowed_stargifts = t0cVar2;
                                            }
                                            t0c t0cVar22 = jpdVar42.settings.disallowed_stargifts;
                                            if (t0cVar22 != null) {
                                                o3cVar72.flags |= 64;
                                                boolean z3 = t0cVar22.disallow_unlimited_stargifts;
                                                t0cVar2.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity22.J0 = !z3;
                                                boolean z4 = t0cVar22.disallow_limited_stargifts;
                                                t0cVar2.disallow_limited_stargifts = z4;
                                                privacyControlActivity22.L0 = !z4;
                                                boolean z5 = t0cVar22.disallow_unique_stargifts;
                                                t0cVar2.disallow_unique_stargifts = z5;
                                                privacyControlActivity22.N0 = !z5;
                                                boolean z6 = t0cVar22.disallow_stargifts_from_channels;
                                                t0cVar2.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity22.P0 = !z6;
                                                boolean z7 = t0cVar22.disallow_premium_gifts;
                                                t0cVar2.disallow_premium_gifts = z7;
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
                            final byte b11 = 1;
                            final PrivacyControlActivity privacyControlActivity2 = this.b;
                            final o3c o3cVar72 = o3cVar6;
                            final jpd jpdVar4 = jpdVar3;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            nm.h3(new Runnable() { // from class: lx8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    l2d c2;
                                    byte b112 = b11;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    jpd jpdVar42 = jpdVar4;
                                    o3c o3cVar722 = o3cVar72;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b112) {
                                        case 0:
                                            boolean z = jpdVar42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z;
                                            o3cVar722.hide_read_marks = z;
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (o3cVar722.display_gifts_button != jpdVar42.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = jpdVar42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().r2(c2, false);
                                            }
                                            boolean z2 = jpdVar42.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z2;
                                            o3cVar722.display_gifts_button = z2;
                                            t0c t0cVar2 = o3cVar722.disallowed_stargifts;
                                            if (t0cVar2 == null) {
                                                t0cVar2 = new t0c();
                                                o3cVar722.disallowed_stargifts = t0cVar2;
                                            }
                                            t0c t0cVar22 = jpdVar42.settings.disallowed_stargifts;
                                            if (t0cVar22 != null) {
                                                o3cVar722.flags |= 64;
                                                boolean z3 = t0cVar22.disallow_unlimited_stargifts;
                                                t0cVar2.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity22.J0 = !z3;
                                                boolean z4 = t0cVar22.disallow_limited_stargifts;
                                                t0cVar2.disallow_limited_stargifts = z4;
                                                privacyControlActivity22.L0 = !z4;
                                                boolean z5 = t0cVar22.disallow_unique_stargifts;
                                                t0cVar2.disallow_unique_stargifts = z5;
                                                privacyControlActivity22.N0 = !z5;
                                                boolean z6 = t0cVar22.disallow_stargifts_from_channels;
                                                t0cVar2.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity22.P0 = !z6;
                                                boolean z7 = t0cVar22.disallow_premium_gifts;
                                                t0cVar2.disallow_premium_gifts = z7;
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
            String M0 = fj6.M0(2131743141, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131746303, null);
            alertDialog$Builder.j(fj6.M0(2131754169, null), new mx8(this, b));
            alertDialog$Builder.g(fj6.M0(2131747112, null), new mx8(this, (byte) 2));
            showDialog(zeVar);
        }
        return false;
    }

    public final void I0() {
        t0c t0cVar;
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
            o3c o3cVar = jx2.r(this.currentAccount).b0;
            byte b3 = (o3cVar == null || !o3cVar.new_noncontact_peers_require_premium) ? (byte) 0 : (byte) 2;
            this.N = b3;
            this.h = b3;
            this.M = new ArrayList();
            this.L = new ArrayList();
            if (o3cVar == null || (o3cVar.flags & 32) == 0) {
                this.Q = 10L;
                this.P = 10L;
            } else {
                long k = Utilities.k(o3cVar.noncontact_peers_paid_stars, getMessagesController().r4.Z1.f(), 1L);
                this.Q = k;
                this.P = k;
                this.N = (byte) 3;
                this.h = (byte) 3;
            }
            ArrayList v = jx2.r(this.currentAccount).v(13);
            this.L = new ArrayList();
            if (v != null) {
                for (int i2 = 0; i2 < v.size(); i2++) {
                    cnc cncVar = (cnc) v.get(i2);
                    if (cncVar instanceof fnc) {
                        fnc fncVar = (fnc) cncVar;
                        int size = fncVar.chats.size();
                        int i3 = 0;
                        while (i3 < size) {
                            i3 = zkg.f(i3, 1, -fncVar.chats.get(i3).longValue(), this.L);
                        }
                    } else if (cncVar instanceof jnc) {
                        this.L.addAll(((jnc) cncVar).users);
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
        ArrayList v2 = jx2.r(this.currentAccount).v(i);
        if (v2 == null || v2.size() == 0) {
            this.N = (byte) 1;
        } else {
            Boolean bool2 = null;
            int i4 = 0;
            boolean z4 = false;
            boolean z5 = false;
            char c = 65535;
            while (i4 < v2.size()) {
                cnc cncVar2 = (cnc) v2.get(i4);
                if (cncVar2 instanceof fnc) {
                    fnc fncVar2 = (fnc) cncVar2;
                    int size2 = fncVar2.chats.size();
                    int i5 = 0;
                    while (true) {
                        zArr = zArr6;
                        if (i5 >= size2) {
                            break;
                        }
                        i5 = zkg.f(i5, 1, -fncVar2.chats.get(i5).longValue(), this.L);
                        zArr6 = zArr;
                        v2 = v2;
                        fncVar2 = fncVar2;
                        zArr4 = zArr4;
                    }
                    arrayList = v2;
                    zArr2 = zArr4;
                } else {
                    zArr = zArr6;
                    arrayList = v2;
                    zArr2 = zArr4;
                    if (cncVar2 instanceof mnc) {
                        mnc mncVar = (mnc) cncVar2;
                        int i6 = 0;
                        for (int size3 = mncVar.chats.size(); i6 < size3; size3 = size3) {
                            i6 = zkg.f(i6, 1, -mncVar.chats.get(i6).longValue(), this.M);
                            zArr5 = zArr5;
                        }
                    } else {
                        zArr3 = zArr5;
                        if (cncVar2 instanceof jnc) {
                            this.L.addAll(((jnc) cncVar2).users);
                        } else if (cncVar2 instanceof onc) {
                            this.M.addAll(((onc) cncVar2).users);
                        } else if (cncVar2 instanceof inc) {
                            z4 = true;
                        } else {
                            if (cncVar2 instanceof enc) {
                                bool = Boolean.TRUE;
                            } else if (cncVar2 instanceof lnc) {
                                bool = Boolean.FALSE;
                            } else {
                                boolean z6 = cncVar2 instanceof dnc;
                                if (!z6) {
                                    boolean z7 = cncVar2 instanceof knc;
                                    if (!z7 || z5) {
                                        if (cncVar2 instanceof hnc) {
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
            jva jvaVar = this.b;
            if (jvaVar != null) {
                jvaVar.a(false, false);
            }
        }
        arrayList2.clear();
        ArrayList arrayList3 = this.s;
        arrayList3.clear();
        this.h = this.N;
        arrayList2.addAll(this.L);
        arrayList3.addAll(this.M);
        if (i == 6) {
            ArrayList v3 = jx2.r(this.currentAccount).v(7);
            if (v3 == null || v3.size() == 0) {
                this.O = (byte) 0;
            } else {
                int i7 = 0;
                while (true) {
                    if (i7 >= v3.size()) {
                        break;
                    }
                    cnc cncVar3 = (cnc) v3.get(i7);
                    if (cncVar3 instanceof dnc) {
                        this.O = (byte) 0;
                        break;
                    } else if (cncVar3 instanceof knc) {
                        this.O = (byte) 2;
                        break;
                    } else {
                        if (cncVar3 instanceof hnc) {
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
            o3c o3cVar2 = getContactsController().b0;
            boolean z9 = o3cVar2 != null && o3cVar2.hide_read_marks;
            this.F0 = z9;
            this.G0 = z9;
        }
        if (i == 12) {
            o3c o3cVar3 = getContactsController().b0;
            boolean z10 = o3cVar3 != null && o3cVar3.display_gifts_button;
            this.H0 = z10;
            this.I0 = z10;
            if (o3cVar3 == null || (t0cVar = o3cVar3.disallowed_stargifts) == null) {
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
                boolean z11 = !t0cVar.disallow_unlimited_stargifts;
                this.K0 = z11;
                this.J0 = z11;
                boolean z12 = !t0cVar.disallow_limited_stargifts;
                this.M0 = z12;
                this.L0 = z12;
                boolean z13 = !t0cVar.disallow_unique_stargifts;
                this.O0 = z13;
                this.N0 = z13;
                boolean z14 = !t0cVar.disallow_stargifts_from_channels;
                this.Q0 = z14;
                this.P0 = z14;
                boolean z15 = !t0cVar.disallow_premium_gifts;
                this.S0 = z15;
                this.R0 = z15;
            }
        }
        Y0(false);
        nm.a4(this.c);
    }

    public final void J0() {
        o3c o3cVar;
        cnc cncVar;
        this.b.b(false);
        byte b = 1;
        int i = this.H;
        if ((i == 10 || i == 1 || i == 2) && this.N != 0 && (o3cVar = jx2.r(this.currentAccount).b0) != null && (o3cVar.new_noncontact_peers_require_premium || o3cVar.noncontact_peers_paid_stars > 0)) {
            int[] iArr = {1, 2};
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = iArr[i2];
                ArrayList v = jx2.r(this.currentAccount).v(i3);
                if (i3 != i) {
                    if (v != null) {
                        int size = v.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = v.get(i4);
                            i4++;
                            cnc cncVar2 = (cnc) obj;
                            if (dnc.class.isInstance(cncVar2)) {
                                cncVar = (cnc) dnc.class.cast(cncVar2);
                                break;
                            }
                        }
                    }
                    cncVar = null;
                    if (cncVar != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                        String M0 = fj6.M0(i3 == 1 ? 2131752070 : 2131752072, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = fj6.M0(i3 == 1 ? 2131752071 : 2131752073, null);
                        alertDialog$Builder.j(fj6.M0(2131752069, null), new oi((Object) this, i3, (byte) 19));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), new mx8(this, b));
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
        o6d o6dVar = (o6d) tLObject;
        mk7.w1(this.currentAccount).o4(o6dVar.users, false);
        mk7.w1(this.currentAccount).h4(o6dVar.chats, false);
        jx2.r(this.currentAccount).M(13, o6dVar.rules);
        nm.h3(new zw8(this, zArr, (byte) 2));
    }

    public final void M0(TLRPC.TL_error tL_error, TLObject tLObject, AtomicInteger atomicInteger) {
        if (tL_error != null) {
            v41.b0(this).g0(tL_error, false);
            return;
        }
        jx2.r(this.currentAccount).M(7, ((o6d) tLObject).rules);
        if (atomicInteger.decrementAndGet() == 0) {
            J0();
        }
    }

    public final /* synthetic */ void N0(TLRPC.TL_error tL_error, TLObject tLObject, AtomicInteger atomicInteger) {
        if (tL_error != null) {
            T0();
            return;
        }
        o6d o6dVar = (o6d) tLObject;
        mk7.w1(this.currentAccount).o4(o6dVar.users, false);
        mk7.w1(this.currentAccount).h4(o6dVar.chats, false);
        jx2.r(this.currentAccount).M(this.H, o6dVar.rules);
        if (atomicInteger.decrementAndGet() == 0) {
            J0();
        }
    }

    public final void O0() {
        TLRPC.Photo photo;
        this.C0 = null;
        this.D0 = null;
        l2d c2 = getMessagesController().c2(getUserConfig().n);
        if (c2 == null || (photo = c2.fallback_photo) == null) {
            return;
        }
        c2.flags &= -4194305;
        c2.fallback_photo = null;
        getMessagesStorage().r2(c2, true);
        V0();
        Y0(true);
        w8c w8cVar = new w8c((byte) 0);
        w8cVar.id = photo.id;
        w8cVar.access_hash = photo.access_hash;
        byte[] bArr = photo.file_reference;
        w8cVar.file_reference = bArr;
        if (bArr == null) {
            w8cVar.file_reference = new byte[0];
        }
        mk7.w1(this.currentAccount).k0(w8cVar);
        ex7.f(this.currentAccount).k(ex7.e0, new Object[0]);
    }

    public final void P0(int i, View view) {
        boolean z;
        byte b;
        oy0 oy0Var = oy0.H;
        byte b2 = 1;
        if (i == this.currentPhotoForRestRow) {
            ze zeVar = qk.L(getParentActivity(), fj6.M0(2131745820, null), fj6.M0(2131745821, null), fj6.M0(2131745852, null), new jx8(this, b2), null).a;
            zeVar.show();
            zeVar.i();
            return;
        }
        byte b3 = 10;
        byte b4 = 2;
        r9 = false;
        boolean z2 = false;
        if (i == this.photoForRestRow) {
            qu5 qu5Var = this.x0;
            if (qu5Var != null) {
                qu5Var.n(false, new sd(b3), new jk8(this, b4), 0);
                this.y0.I(0);
                this.y0.L(43);
                this.z0.e.d();
                return;
            }
            return;
        }
        if (this.H == 10 && i == this.T && !getMessagesController().r4.F2.f && !getUserConfig().p()) {
            v41.b0(this).L(R.raw.star_premium_2, fj6.M0(2131747303, null), nm.X2(fj6.M0(2131747304, null)), fj6.M0(2131747305, null), new jx8(this, b4)).j();
            oy0Var.a();
            int i2 = -this.T0;
            this.T0 = i2;
            nm.F3(i2, view, null);
            return;
        }
        byte b5 = 3;
        if (this.H == 8 && ((i == this.T || i == this.nobodyRow) && !getUserConfig().p())) {
            v41.b0(this).L(R.raw.star_premium_2, fj6.M0(2131747303, null), nm.X2(fj6.M0(2131747304, null)), fj6.M0(2131747305, null), new jx8(this, b5)).j();
            oy0Var.a();
            int i3 = -this.T0;
            this.T0 = i3;
            nm.F3(i3, view, null);
            return;
        }
        if (i == this.nobodyRow || i == this.everybodyRow || i == this.T || i == this.l0) {
            if (this.H == 12 && G0()) {
                int i4 = -this.T0;
                this.T0 = i4;
                nm.F3(i4, view, null);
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
            o41.e();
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
                nm.F3(i5, view, null);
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
            lj5 lj5Var = new lj5(bundle);
            if (this.H == 10) {
                lj5Var.P = fj6.M0(2131745822, null);
            }
            if (i == this.X) {
                if (this.I[this.N == 2 ? (char) 0 : (char) 1]) {
                    z = true;
                    if (z3 && this.J[this.N]) {
                        z2 = true;
                    }
                    lj5Var.B0(arrayList, z, z2);
                    lj5Var.x = new jr3(i, this, z3);
                    lj5Var.i0 = true;
                    presentFragment(lj5Var);
                    return;
                }
            }
            z = false;
            if (z3) {
                z2 = true;
            }
            lj5Var.B0(arrayList, z, z2);
            lj5Var.x = new jr3(i, this, z3);
            lj5Var.i0 = true;
            presentFragment(lj5Var);
            return;
        }
        if (i == this.g0) {
            presentFragment(new PrivacyControlActivity(3, false));
            return;
        }
        if (i == this.readRow) {
            this.G0 = !this.G0;
            W0();
            ((tie) view).setChecked(this.G0);
            return;
        }
        if (i == this.j0) {
            presentFragment(new PremiumPreviewFragment(0, "lastseen"));
            return;
        }
        if (i == this.showGiftIconRow) {
            this.I0 = !this.I0;
            W0();
            ((tie) view).setChecked(this.I0);
            return;
        }
        if (i == this.r0) {
            if (this.M0 && !getUserConfig().p()) {
                int i6 = -this.T0;
                this.T0 = i6;
                nm.F3(i6, view, null);
                U0();
                return;
            }
            boolean G0 = G0();
            this.M0 = !this.M0;
            W0();
            tie tieVar = (tie) view;
            tieVar.setChecked(this.M0);
            if (this.M0 && !getUserConfig().p()) {
                tieVar.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G0 != G0()) {
                Y0(true);
                nm.a4(this.c);
                return;
            }
            return;
        }
        if (i == this.q0) {
            if (this.K0 && !getUserConfig().p()) {
                int i7 = -this.T0;
                this.T0 = i7;
                nm.F3(i7, view, null);
                U0();
                return;
            }
            boolean G02 = G0();
            this.K0 = !this.K0;
            W0();
            tie tieVar2 = (tie) view;
            tieVar2.setChecked(this.K0);
            if (this.K0 && !getUserConfig().p()) {
                tieVar2.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G02 != G0()) {
                Y0(true);
                nm.a4(this.c);
                return;
            }
            return;
        }
        if (i == this.s0) {
            if (this.O0 && !getUserConfig().p()) {
                int i8 = -this.T0;
                this.T0 = i8;
                nm.F3(i8, view, null);
                U0();
                return;
            }
            boolean G03 = G0();
            this.O0 = !this.O0;
            W0();
            tie tieVar3 = (tie) view;
            tieVar3.setChecked(this.O0);
            if (this.O0 && !getUserConfig().p()) {
                tieVar3.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G03 != G0()) {
                Y0(true);
                nm.a4(this.c);
                return;
            }
            return;
        }
        if (i == this.t0) {
            if (this.Q0 && !getUserConfig().p()) {
                int i9 = -this.T0;
                this.T0 = i9;
                nm.F3(i9, view, null);
                U0();
                return;
            }
            boolean G04 = G0();
            this.Q0 = !this.Q0;
            W0();
            tie tieVar4 = (tie) view;
            tieVar4.setChecked(this.Q0);
            if (this.Q0 && !getUserConfig().p()) {
                tieVar4.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G04 != G0()) {
                Y0(true);
                nm.a4(this.c);
                return;
            }
            return;
        }
        if (i == this.u0) {
            if (this.S0 && !getUserConfig().p()) {
                int i10 = -this.T0;
                this.T0 = i10;
                nm.F3(i10, view, null);
                U0();
                return;
            }
            boolean G05 = G0();
            this.S0 = !this.S0;
            W0();
            tie tieVar5 = (tie) view;
            tieVar5.setChecked(this.S0);
            if (this.S0 && !getUserConfig().p()) {
                tieVar5.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G05 != G0()) {
                Y0(true);
                nm.a4(this.c);
            }
        }
    }

    public final void Q0(TLObject tLObject) {
        if (tLObject != null) {
            pjd pjdVar = (pjd) tLObject;
            l2d c2 = getMessagesController().c2(getUserConfig().n);
            c2.flags |= TLObject.FLAG_22;
            c2.fallback_photo = pjdVar.photo;
            getMessagesStorage().r2(c2, true);
            ex7.f(this.currentAccount).k(ex7.e0, new Object[0]);
            TLRPC.PhotoSize y = pg4.y(pjdVar.photo.sizes, 100, false, null, false);
            TLRPC.PhotoSize y2 = pg4.y(pjdVar.photo.sizes, 1000, false, null, false);
            if (y != null && this.C0 != null) {
                pg4.I(this.currentAccount);
                File M = pg4.M(y, null, true, true);
                pg4.I(this.currentAccount);
                pg4.M(this.C0, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.C0.location.volume_id);
                sb.append("_");
                String k = mob.k(sb, this.C0.location.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                zt5.z().P(k, mob.k(sb2, y.location.local_id, "@50_50"), au5.e(y.location));
            }
            if (y2 == null || this.C0 == null) {
                return;
            }
            pg4.I(this.currentAccount);
            File M2 = pg4.M(y2, null, true, true);
            pg4.I(this.currentAccount);
            pg4.M(this.C0.location, null, true, true).renameTo(M2);
        }
    }

    public final void R0() {
        if (getParentActivity() == null) {
            return;
        }
        int i = this.H;
        if (i == 10 && this.N == 3 && !getUserConfig().p()) {
            showDialog(new dv8((org.telegram.ui.ActionBar.e) this, 27, true));
            return;
        }
        if (this.N != 0 && i == 0 && !getUserConfig().p()) {
            SharedPreferences g1 = mk7.g1();
            if (!g1.getBoolean("privacyAlertShowed", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                ze zeVar = alertDialog$Builder.a;
                if (i == 1) {
                    zeVar.X = fj6.M0(2131742192, null);
                } else {
                    zeVar.X = fj6.M0(2131751608, null);
                }
                zeVar.V = fj6.M0(R.string.AppName, null);
                alertDialog$Builder.j(fj6.M0(2131747363, null), new ve8((Object) this, (Object) g1, (byte) 16));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                showDialog(zeVar);
                return;
            }
        }
        F0();
    }

    public final void S0() {
        tx8 tx8Var;
        tx8 tx8Var2 = this.d;
        if (tx8Var2 != null) {
            tx8Var2.e.k.fwd_from.from_id = new llc();
            byte b = this.N;
            if (b == 0) {
                String M0 = fj6.M0(2131746368, null);
                an5 an5Var = this.e;
                if (an5Var != null) {
                    an5Var.v(M0);
                }
                tx8Var = this.d;
                tx8Var.e.k.fwd_from.from_id.user_id = 1L;
            } else if (b == 1) {
                String M02 = fj6.M0(2131746364, null);
                an5 an5Var2 = this.e;
                if (an5Var2 != null) {
                    an5Var2.v(M02);
                }
                tx8Var = this.d;
                tx8Var.e.k.fwd_from.from_id.user_id = 0L;
            } else {
                String M03 = fj6.M0(2131746369, null);
                an5 an5Var3 = this.e;
                if (an5Var3 != null) {
                    an5Var3.v(M03);
                }
                tx8Var = this.d;
                tx8Var.e.k.fwd_from.from_id.user_id = 1L;
            }
            tx8Var.b.P1();
        }
    }

    public final void T0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(R.string.AppName, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131746371, null);
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        showDialog(zeVar);
    }

    public final void U0() {
        v41.b0(this).L(R.raw.star_premium_2, fj6.M0(2131747303, null), nm.X2(fj6.M0(2131747304, null)), fj6.M0(2131747305, null), new jx8(this, (byte) 0)).j();
    }

    public final void V0() {
        TLRPC.PhotoSize photoSize;
        pie pieVar = this.z0;
        if (pieVar != null) {
            if (this.C0 == null) {
                pieVar.getTextView().k(fj6.a0("SetPhotoForRest", null, 2131745040, new Object[0]));
                this.z0.setNeedDivider(false);
            } else {
                pieVar.getTextView().k(fj6.a0("UpdatePhotoForRest", null, 2131743232, new Object[0]));
                this.z0.setNeedDivider(true);
            }
        }
        cg0 cg0Var = this.A0;
        if (cg0Var == null || (photoSize = this.C0) == null) {
            return;
        }
        TLRPC.Photo photo = this.D0;
        if (photo != null) {
            cg0Var.m(au5.i(photoSize, photo), "50_50", null, t9f.h(this.currentAccount).f());
        } else {
            cg0Var.m(au5.e(photoSize.location), "50_50", null, t9f.h(this.currentAccount).f());
        }
    }

    public final void W0() {
        this.b.a(K0(), true);
    }

    public final void X0() {
        tx8 tx8Var;
        if (this.e == null || (tx8Var = this.d) == null || this.fragmentView == null) {
            return;
        }
        if (tx8Var.getParent() != this.c || !this.d.isAttachedToWindow()) {
            this.e.f(false);
            return;
        }
        tx8 tx8Var2 = this.d;
        int[] iArr = this.f;
        tx8Var2.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        this.fragmentView.getLocationInWindow(iArr);
        this.e.z(this.d.b.getForwardNameCenterX() + this.d.b.getLeft() + (i - iArr[0]), nm.M(44.0f) + this.d.getPaddingTop() + (i2 - iArr[1]), false);
    }

    public final void Y0(boolean z) {
        px8 px8Var;
        int i;
        ArrayList arrayList;
        byte b;
        l2d c2;
        if (z) {
            px8Var = new px8(this);
            px8Var.e(px8Var.b);
            px8Var.a = this.w0;
        } else {
            px8Var = null;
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
        sx8 sx8Var = this.a;
        if (sx8Var != null) {
            if (!z) {
                sx8Var.f();
                return;
            }
            int childCount = this.c.getChildCount();
            for (int i28 = 0; i28 < childCount; i28++) {
                View childAt = this.c.getChildAt(i28);
                if (childAt instanceof pc9) {
                    ch9 ch9Var = this.c;
                    View I = ch9Var.I(childAt);
                    ci9 W = I == null ? null : ch9Var.W(I);
                    if (W != null) {
                        int b3 = W.b();
                        pc9 pc9Var = (pc9) childAt;
                        int i29 = this.everybodyRow;
                        if (b3 == i29 || b3 == this.T || b3 == this.nobodyRow || b3 == this.l0) {
                            pc9Var.a(this.N == (b3 == i29 ? (byte) 0 : b3 == this.T ? (byte) 2 : b3 == this.nobodyRow ? (byte) 1 : (byte) 3), true);
                        } else {
                            pc9Var.a(this.O == (b3 == this.c0 ? (byte) 1 : (byte) 0), true);
                        }
                    }
                }
            }
            px8Var.e(px8Var.c);
            p88.a(px8Var, true).c(this.a);
            nm.a4(this.c);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.dd));
        hashSet.add(Integer.valueOf(yle.xb));
        hashSet.add(Integer.valueOf(yle.wb));
        hashSet.add(Integer.valueOf(yle.vb));
        hashSet.add(Integer.valueOf(yle.ub));
        hashSet.add(Integer.valueOf(yle.nb));
        hashSet.add(Integer.valueOf(yle.mb));
        hashSet.add(Integer.valueOf(yle.qb));
        hashSet.add(Integer.valueOf(yle.pb));
        hashSet.add(Integer.valueOf(yle.ob));
        hashSet.add(Integer.valueOf(yle.lb));
        hashSet.add(Integer.valueOf(yle.na));
        hashSet.add(Integer.valueOf(yle.Oc));
        hashSet.add(Integer.valueOf(yle.la));
        hashSet.add(Integer.valueOf(yle.b7));
        hashSet.add(Integer.valueOf(yle.a7));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return H0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        int i = this.H;
        if (i == 5) {
            this.d = new tx8(this, context);
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        byte b2 = 10;
        if (i == 6) {
            this.simpleActionBar.setTitle(fj6.M0(2131746323, null));
        } else if (i == 5) {
            this.simpleActionBar.setTitle(fj6.M0(2131746370, null));
        } else if (i == 4) {
            this.simpleActionBar.setTitle(fj6.M0(2131746310, null));
        } else if (i == 9) {
            this.simpleActionBar.setTitle(fj6.M0(2131746400, null));
        } else if (i == 14) {
            this.simpleActionBar.setTitle(fj6.M0(2131746337, null));
        } else if (i == 3) {
            this.simpleActionBar.setTitle(fj6.M0(2131746333, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(fj6.M0(2131752539, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(fj6.M0(2131746350, null));
        } else if (i == 8) {
            this.simpleActionBar.setTitle(fj6.M0(2131746291, null));
        } else if (i == 0) {
            this.simpleActionBar.setTitle(fj6.M0(2131746348, null));
        } else if (i == 10) {
            this.simpleActionBar.setTitle(fj6.M0(2131746343, null));
        } else if (i == 11) {
            this.simpleActionBar.setTitle(fj6.M0(2131746393, null));
        } else if (i == 12) {
            this.simpleActionBar.setTitle(fj6.M0(2131746362, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, b));
        this.simpleActionBar.E();
        jva D = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        this.b = D;
        D.a(K0(), false);
        this.a = new sx8(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.c = ch9Var;
        ch9Var.z1();
        this.c.setLayoutManager(new xb6(1, false));
        this.c.setSectionsDrawBackground(true);
        this.c.setVerticalScrollBarEnabled(false);
        ((re3) this.c.getItemAnimator()).C = false;
        frameLayout.addView(this.c, euh.c(-1.0f, -1));
        if (this.d != null) {
            an5 an5Var = new an5(context, 1);
            an5Var.r(true);
            an5Var.h = nm.M(250.0f);
            an5Var.d = -1L;
            an5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
            an5Var.a0 = false;
            this.e = an5Var;
            an5Var.setPadding(nm.M(19.0f), 0, nm.M(19.0f), 0);
            this.e.l(getBaseSimpleGlass().c, null);
            frameLayout.addView(this.e, euh.e(-1, ex7.f2, 55));
            this.c.l(new xd7(this, b2));
        }
        this.c.setAdapter(this.a);
        this.c.setOnItemClickListener(new el4(this, (byte) 26));
        ox8 ox8Var = new ox8(this);
        ox8Var.n(350L);
        ox8Var.o(i63.h);
        ox8Var.C = false;
        this.c.setItemAnimator(ox8Var);
        S0();
        return this.fragmentView;
    }

    @Override // pu5
    public final boolean d() {
        return true;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tx8 tx8Var;
        if (i == ex7.m0) {
            I0();
            return;
        }
        if (i == ex7.r4) {
            this.c.n1();
        } else {
            if (i != ex7.I4 || (tx8Var = this.d) == null) {
                return;
            }
            tx8Var.invalidate();
        }
    }

    @Override // pu5
    public final gn8 getCloseIntoObject() {
        return null;
    }

    @Override // pu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Pc));
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Qc));
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Fd));
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Lb));
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Hd));
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Nb));
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Jd));
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Ob));
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Ld));
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Qb));
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Yd));
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.dc));
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Zd));
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Yb));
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
        ex7.f(this.currentAccount).b(this, ex7.m0);
        ex7.e().b(this, ex7.I4);
        ex7.e().b(this, ex7.r4);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.m0);
        ex7.e().n(this, ex7.I4);
        ex7.e().n(this, ex7.r4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        qu5 qu5Var = this.x0;
        if (qu5Var != null) {
            qu5Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        Y0(false);
        qu5 qu5Var = this.x0;
        if (qu5Var != null) {
            qu5Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            tx8 tx8Var = this.d;
            if (tx8Var != null) {
                tx8Var.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // pu5
    public final void p(final g6c g6cVar, final g6c g6cVar2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        nm.h3(new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                PrivacyControlActivity privacyControlActivity = PrivacyControlActivity.this;
                TLRPC.PhotoSize photoSize3 = photoSize2;
                privacyControlActivity.C0 = photoSize3;
                privacyControlActivity.D0 = null;
                privacyControlActivity.V0();
                g6c g6cVar3 = g6cVar;
                g6c g6cVar4 = g6cVar2;
                if (g6cVar3 != null || g6cVar4 != null) {
                    bce bceVar = new bce();
                    if (g6cVar3 != null) {
                        bceVar.file = g6cVar3;
                        bceVar.flags |= 1;
                    }
                    if (g6cVar4 != null) {
                        bceVar.video = g6cVar4;
                        int i = bceVar.flags;
                        bceVar.video_start_ts = d;
                        bceVar.flags = i | 6;
                    }
                    TLRPC.VideoSize videoSize2 = videoSize;
                    if (videoSize2 != null) {
                        bceVar.video_emoji_markup = videoSize2;
                        bceVar.flags |= 16;
                    }
                    bceVar.fallback = true;
                    bceVar.flags |= 8;
                    privacyControlActivity.getConnectionsManager().sendRequest(bceVar, new yj5(privacyControlActivity, (byte) 18));
                    s3d s3dVar = new s3d();
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    s3dVar.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_small = photoSize3.location;
                    tL_userProfilePhoto.photo_big = photoSize.location;
                    s3dVar.first_name = privacyControlActivity.getUserConfig().f().first_name;
                    s3dVar.last_name = privacyControlActivity.getUserConfig().f().last_name;
                    s3dVar.access_hash = privacyControlActivity.getUserConfig().f().access_hash;
                    v41.b0(privacyControlActivity).V(Collections.singletonList(s3dVar), fj6.M0(2131746797, null), null, null).j();
                }
                privacyControlActivity.Y0(false);
            }
        });
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // pu5
    public final void c0() {
    }

    @Override // pu5
    public final void N(float f) {
    }

    @Override // pu5
    public final void W(boolean z, boolean z2) {
    }

    public PrivacyControlActivity(int i) {
        this(i, false);
    }
}

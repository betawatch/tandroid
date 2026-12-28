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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class PrivacyControlActivity extends org.telegram.ui.ActionBar.e implements uv7, nu5 {
    public cg0 A0;
    public zv2 B0;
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
    public aw8 a;
    public int a0;
    public pta b;
    public int b0;
    public kf9 c;
    public int c0;
    private int currentPhotoForRestRow;
    public bw8 d;
    public int d0;
    public ym5 e;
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
    public final ou5 x0;
    public final boolean[] y;
    public pa9 y0;
    public tfe z0;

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
            hx2.r(this.currentAccount).D(false);
        }
        if (i == 4) {
            ou5 ou5Var = new ou5(0, true, true);
            this.x0 = ou5Var;
            ou5Var.a = this;
            ou5Var.b = this;
            rzc c2 = getMessagesController().c2(getUserConfig().n);
            if (!n6f.s(c2) || (y = og4.y(c2.fallback_photo.sizes, 1000, false, null, false)) == null) {
                return;
            }
            this.C0 = y;
            this.D0 = c2.fallback_photo;
        }
    }

    @Override // nu5
    public final boolean B() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F0() {
        final AtomicInteger atomicInteger;
        byte b = 12;
        byte b2 = 3;
        byte b3 = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b4 = 1;
        int i = this.H;
        if (i == 10) {
            boolean[] zArr = {true, false};
            if (this.N == 3) {
                ArrayList arrayList = this.r;
                Collections.sort(arrayList);
                Collections.sort(this.L);
                if (!arrayList.equals(this.L)) {
                    zArr[0] = false;
                    qmd qmdVar = new qmd();
                    qmdVar.key = g6c.f;
                    qmdVar.rules.add(new m6c());
                    if (this.N != 0 && this.L.size() > 0) {
                        n6c n6cVar = new n6c();
                        k6c k6cVar = new k6c();
                        for (int i2 = 0; i2 < this.L.size(); i2++) {
                            Long l = (Long) this.L.get(i2);
                            long longValue = l.longValue();
                            if (fj3.D(longValue)) {
                                qzc b22 = gj7.w1(this.currentAccount).b2(l);
                                if (b22 != null) {
                                    n6cVar.users.add(gj7.w1(this.currentAccount).u1(b22));
                                }
                            } else {
                                k6cVar.chats.add(Long.valueOf(-longValue));
                            }
                        }
                        qmdVar.rules.add(n6cVar);
                        qmdVar.rules.add(k6cVar);
                    }
                    getConnectionsManager().sendRequest(qmdVar, new eh7(this, zArr, b));
                }
            }
            omd omdVar = new omd();
            omdVar.settings = new y0c();
            x0c x0cVar = getContactsController().b0;
            if (x0cVar != null) {
                x0c x0cVar2 = omdVar.settings;
                x0cVar2.flags = x0cVar.flags;
                x0cVar2.disallowed_stargifts = x0cVar.disallowed_stargifts;
                x0cVar2.archive_and_mute_new_noncontact_peers = x0cVar.archive_and_mute_new_noncontact_peers;
                x0cVar2.noncontact_peers_paid_stars = x0cVar.noncontact_peers_paid_stars;
                x0cVar2.keep_archived_folders = x0cVar.keep_archived_folders;
                x0cVar2.keep_archived_unmuted = x0cVar.keep_archived_unmuted;
                x0cVar2.hide_read_marks = x0cVar.hide_read_marks;
            }
            byte b5 = this.N;
            x0c x0cVar3 = omdVar.settings;
            if (b5 == 3) {
                x0cVar3.flags |= 32;
                x0cVar3.noncontact_peers_paid_stars = this.Q;
                x0cVar3.new_noncontact_peers_require_premium = false;
            } else {
                x0cVar3.flags |= 32;
                x0cVar3.noncontact_peers_paid_stars = 0L;
                x0cVar3.new_noncontact_peers_require_premium = b5 == 2;
            }
            getConnectionsManager().sendRequest(omdVar, new rv0((Object) this, (Object) zArr, (Object) x0cVar, (Object) omdVar, (byte) 16));
            return;
        }
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        qmd qmdVar2 = new qmd();
        if (i == 6) {
            qmdVar2.key = g6c.n;
            if (this.N == 1) {
                qmd qmdVar3 = new qmd();
                qmdVar3.key = g6c.b;
                byte b6 = this.O;
                ArrayList<h6c> arrayList2 = qmdVar3.rules;
                if (b6 == 0) {
                    arrayList2.add(new i6c());
                } else {
                    arrayList2.add(new m6c());
                }
                atomicInteger2.incrementAndGet();
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
                final Object[] objArr3 = objArr2 == true ? 1 : 0;
                connectionsManager.sendRequest(qmdVar3, new RequestDelegate(this) { // from class: nv8
                    public final /* synthetic */ PrivacyControlActivity b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (objArr3) {
                            case 0:
                                final byte b7 = 0;
                                final PrivacyControlActivity privacyControlActivity = this.b;
                                final AtomicInteger atomicInteger3 = atomicInteger2;
                                nm.h3(new Runnable() { // from class: qv8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b7;
                                        AtomicInteger atomicInteger4 = atomicInteger3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                        switch (b8) {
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
                                final byte b8 = 1;
                                final PrivacyControlActivity privacyControlActivity2 = this.b;
                                final AtomicInteger atomicInteger4 = atomicInteger2;
                                nm.h3(new Runnable() { // from class: qv8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b82 = b8;
                                        AtomicInteger atomicInteger42 = atomicInteger4;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                        switch (b82) {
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
            qmdVar2.key = g6c.e;
        } else if (i == 4) {
            qmdVar2.key = g6c.s;
        } else if (i == 9) {
            qmdVar2.key = g6c.a;
        } else if (i == 14) {
            qmdVar2.key = g6c.w;
        } else if (i == 3) {
            qmdVar2.key = g6c.r;
        } else if (i == 2) {
            qmdVar2.key = g6c.h;
        } else if (i == 1) {
            qmdVar2.key = g6c.d;
        } else if (i == 8) {
            qmdVar2.key = g6c.H;
        } else if (i == 11) {
            qmdVar2.key = g6c.c;
        } else if (i == 12) {
            qmdVar2.key = g6c.x;
        } else {
            qmdVar2.key = g6c.y;
        }
        if (this.N != 0 && this.L.size() > 0) {
            n6c n6cVar2 = new n6c();
            k6c k6cVar2 = new k6c();
            for (int i3 = 0; i3 < this.L.size(); i3++) {
                Long l2 = (Long) this.L.get(i3);
                long longValue2 = l2.longValue();
                if (fj3.D(longValue2)) {
                    qzc b23 = gj7.w1(this.currentAccount).b2(l2);
                    if (b23 != null) {
                        n6cVar2.users.add(gj7.w1(this.currentAccount).u1(b23));
                    }
                } else {
                    k6cVar2.chats.add(Long.valueOf(-longValue2));
                }
            }
            qmdVar2.rules.add(n6cVar2);
            qmdVar2.rules.add(k6cVar2);
        }
        if (this.N != 1 && this.M.size() > 0) {
            p6c p6cVar = new p6c();
            o6c o6cVar = new o6c();
            for (int i4 = 0; i4 < this.M.size(); i4++) {
                Long l3 = (Long) this.M.get(i4);
                long longValue3 = l3.longValue();
                if (fj3.D(longValue3)) {
                    qzc b24 = getMessagesController().b2(l3);
                    if (b24 != null) {
                        p6cVar.users.add(getMessagesController().u1(b24));
                    }
                } else {
                    o6cVar.chats.add(Long.valueOf(-longValue3));
                }
            }
            qmdVar2.rules.add(p6cVar);
            qmdVar2.rules.add(o6cVar);
        }
        byte b7 = this.N;
        if (b7 == 0) {
            qmdVar2.rules.add(new i6c());
        } else if (b7 == 1) {
            qmdVar2.rules.add(new j6c(b3));
        } else if (b7 == 2) {
            qmdVar2.rules.add(new m6c());
        }
        byte b8 = this.N;
        if (b8 != 0) {
            if (this.I[b8 == 2 ? (char) 0 : (char) 1]) {
                qmdVar2.rules.add(new j6c(b4));
            }
        }
        byte b9 = this.N;
        if (this.J[b9]) {
            ArrayList<h6c> arrayList3 = qmdVar2.rules;
            if (b9 == 0) {
                arrayList3.add(new j6c(b2));
            } else {
                arrayList3.add(new j6c(objArr == true ? 1 : 0));
            }
        }
        atomicInteger2.incrementAndGet();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(qmdVar2, new RequestDelegate(this) { // from class: nv8
            public final /* synthetic */ PrivacyControlActivity b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                switch (b4) {
                    case 0:
                        final byte b72 = 0;
                        final PrivacyControlActivity privacyControlActivity = this.b;
                        final AtomicInteger atomicInteger3 = atomicInteger2;
                        nm.h3(new Runnable() { // from class: qv8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b82 = b72;
                                AtomicInteger atomicInteger42 = atomicInteger3;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                switch (b82) {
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
                        final byte b82 = 1;
                        final PrivacyControlActivity privacyControlActivity2 = this.b;
                        final AtomicInteger atomicInteger4 = atomicInteger2;
                        nm.h3(new Runnable() { // from class: qv8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b822 = b82;
                                AtomicInteger atomicInteger42 = atomicInteger4;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                switch (b822) {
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
            final omd omdVar2 = new omd();
            omdVar2.settings = new y0c();
            final x0c x0cVar4 = getContactsController().b0;
            x0c x0cVar5 = omdVar2.settings;
            x0cVar5.archive_and_mute_new_noncontact_peers = x0cVar4.archive_and_mute_new_noncontact_peers;
            x0cVar5.keep_archived_folders = x0cVar4.keep_archived_folders;
            x0cVar5.keep_archived_unmuted = x0cVar4.keep_archived_unmuted;
            x0cVar5.new_noncontact_peers_require_premium = x0cVar4.new_noncontact_peers_require_premium;
            x0cVar5.noncontact_peers_paid_stars = x0cVar4.noncontact_peers_paid_stars;
            x0cVar5.hide_read_marks = this.G0;
            x0cVar5.display_gifts_button = x0cVar4.display_gifts_button;
            atomicInteger = atomicInteger2;
            final byte b10 = 0;
            getConnectionsManager().sendRequest(omdVar2, new RequestDelegate(this) { // from class: ov8
                public final /* synthetic */ PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b10) {
                        case 0:
                            final byte b11 = 0;
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final x0c x0cVar6 = x0cVar4;
                            final omd omdVar3 = omdVar2;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            nm.h3(new Runnable() { // from class: rv8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rzc c2;
                                    byte b12 = b11;
                                    AtomicInteger atomicInteger4 = atomicInteger3;
                                    omd omdVar4 = omdVar3;
                                    x0c x0cVar7 = x0cVar6;
                                    PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                    switch (b12) {
                                        case 0:
                                            boolean z = omdVar4.settings.hide_read_marks;
                                            privacyControlActivity2.F0 = z;
                                            x0cVar7.hide_read_marks = z;
                                            if (atomicInteger4.decrementAndGet() == 0) {
                                                privacyControlActivity2.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (x0cVar7.display_gifts_button != omdVar4.settings.display_gifts_button && (c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = omdVar4.settings.display_gifts_button;
                                                privacyControlActivity2.getMessagesStorage().q2(c2, false);
                                            }
                                            boolean z2 = omdVar4.settings.display_gifts_button;
                                            privacyControlActivity2.H0 = z2;
                                            x0cVar7.display_gifts_button = z2;
                                            lyb lybVar = x0cVar7.disallowed_stargifts;
                                            if (lybVar == null) {
                                                lybVar = new lyb();
                                                x0cVar7.disallowed_stargifts = lybVar;
                                            }
                                            lyb lybVar2 = omdVar4.settings.disallowed_stargifts;
                                            if (lybVar2 != null) {
                                                x0cVar7.flags |= 64;
                                                boolean z3 = lybVar2.disallow_unlimited_stargifts;
                                                lybVar.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity2.J0 = !z3;
                                                boolean z4 = lybVar2.disallow_limited_stargifts;
                                                lybVar.disallow_limited_stargifts = z4;
                                                privacyControlActivity2.L0 = !z4;
                                                boolean z5 = lybVar2.disallow_unique_stargifts;
                                                lybVar.disallow_unique_stargifts = z5;
                                                privacyControlActivity2.N0 = !z5;
                                                boolean z6 = lybVar2.disallow_stargifts_from_channels;
                                                lybVar.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity2.P0 = !z6;
                                                boolean z7 = lybVar2.disallow_premium_gifts;
                                                lybVar.disallow_premium_gifts = z7;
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
                            final byte b12 = 1;
                            final PrivacyControlActivity privacyControlActivity2 = this.b;
                            final x0c x0cVar7 = x0cVar4;
                            final omd omdVar4 = omdVar2;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            nm.h3(new Runnable() { // from class: rv8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rzc c2;
                                    byte b122 = b12;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    omd omdVar42 = omdVar4;
                                    x0c x0cVar72 = x0cVar7;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b122) {
                                        case 0:
                                            boolean z = omdVar42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z;
                                            x0cVar72.hide_read_marks = z;
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (x0cVar72.display_gifts_button != omdVar42.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = omdVar42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().q2(c2, false);
                                            }
                                            boolean z2 = omdVar42.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z2;
                                            x0cVar72.display_gifts_button = z2;
                                            lyb lybVar = x0cVar72.disallowed_stargifts;
                                            if (lybVar == null) {
                                                lybVar = new lyb();
                                                x0cVar72.disallowed_stargifts = lybVar;
                                            }
                                            lyb lybVar2 = omdVar42.settings.disallowed_stargifts;
                                            if (lybVar2 != null) {
                                                x0cVar72.flags |= 64;
                                                boolean z3 = lybVar2.disallow_unlimited_stargifts;
                                                lybVar.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity22.J0 = !z3;
                                                boolean z4 = lybVar2.disallow_limited_stargifts;
                                                lybVar.disallow_limited_stargifts = z4;
                                                privacyControlActivity22.L0 = !z4;
                                                boolean z5 = lybVar2.disallow_unique_stargifts;
                                                lybVar.disallow_unique_stargifts = z5;
                                                privacyControlActivity22.N0 = !z5;
                                                boolean z6 = lybVar2.disallow_stargifts_from_channels;
                                                lybVar.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity22.P0 = !z6;
                                                boolean z7 = lybVar2.disallow_premium_gifts;
                                                lybVar.disallow_premium_gifts = z7;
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
            final omd omdVar3 = new omd();
            omdVar3.settings = new y0c();
            final x0c x0cVar6 = getContactsController().b0;
            x0c x0cVar7 = omdVar3.settings;
            x0cVar7.archive_and_mute_new_noncontact_peers = x0cVar6.archive_and_mute_new_noncontact_peers;
            x0cVar7.keep_archived_folders = x0cVar6.keep_archived_folders;
            x0cVar7.keep_archived_unmuted = x0cVar6.keep_archived_unmuted;
            x0cVar7.new_noncontact_peers_require_premium = x0cVar6.new_noncontact_peers_require_premium;
            x0cVar7.noncontact_peers_paid_stars = x0cVar6.noncontact_peers_paid_stars;
            x0cVar7.hide_read_marks = x0cVar6.hide_read_marks;
            x0cVar7.display_gifts_button = this.I0;
            if (getUserConfig().p()) {
                x0c x0cVar8 = omdVar3.settings;
                x0cVar8.flags |= 64;
                x0cVar8.disallowed_stargifts = new lyb();
                lyb lybVar = omdVar3.settings.disallowed_stargifts;
                lybVar.disallow_unlimited_stargifts = !this.K0;
                lybVar.disallow_limited_stargifts = !this.M0;
                lybVar.disallow_unique_stargifts = !this.O0;
                lybVar.disallow_premium_gifts = !this.S0;
            }
            final byte b11 = 1;
            getConnectionsManager().sendRequest(omdVar3, new RequestDelegate(this) { // from class: ov8
                public final /* synthetic */ PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b11) {
                        case 0:
                            final byte b112 = 0;
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final x0c x0cVar62 = x0cVar6;
                            final omd omdVar32 = omdVar3;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            nm.h3(new Runnable() { // from class: rv8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rzc c2;
                                    byte b122 = b112;
                                    AtomicInteger atomicInteger42 = atomicInteger3;
                                    omd omdVar42 = omdVar32;
                                    x0c x0cVar72 = x0cVar62;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                    switch (b122) {
                                        case 0:
                                            boolean z = omdVar42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z;
                                            x0cVar72.hide_read_marks = z;
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (x0cVar72.display_gifts_button != omdVar42.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = omdVar42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().q2(c2, false);
                                            }
                                            boolean z2 = omdVar42.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z2;
                                            x0cVar72.display_gifts_button = z2;
                                            lyb lybVar2 = x0cVar72.disallowed_stargifts;
                                            if (lybVar2 == null) {
                                                lybVar2 = new lyb();
                                                x0cVar72.disallowed_stargifts = lybVar2;
                                            }
                                            lyb lybVar22 = omdVar42.settings.disallowed_stargifts;
                                            if (lybVar22 != null) {
                                                x0cVar72.flags |= 64;
                                                boolean z3 = lybVar22.disallow_unlimited_stargifts;
                                                lybVar2.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity22.J0 = !z3;
                                                boolean z4 = lybVar22.disallow_limited_stargifts;
                                                lybVar2.disallow_limited_stargifts = z4;
                                                privacyControlActivity22.L0 = !z4;
                                                boolean z5 = lybVar22.disallow_unique_stargifts;
                                                lybVar2.disallow_unique_stargifts = z5;
                                                privacyControlActivity22.N0 = !z5;
                                                boolean z6 = lybVar22.disallow_stargifts_from_channels;
                                                lybVar2.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity22.P0 = !z6;
                                                boolean z7 = lybVar22.disallow_premium_gifts;
                                                lybVar2.disallow_premium_gifts = z7;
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
                            final byte b12 = 1;
                            final PrivacyControlActivity privacyControlActivity2 = this.b;
                            final x0c x0cVar72 = x0cVar6;
                            final omd omdVar4 = omdVar3;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            nm.h3(new Runnable() { // from class: rv8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rzc c2;
                                    byte b122 = b12;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    omd omdVar42 = omdVar4;
                                    x0c x0cVar722 = x0cVar72;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b122) {
                                        case 0:
                                            boolean z = omdVar42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z;
                                            x0cVar722.hide_read_marks = z;
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (x0cVar722.display_gifts_button != omdVar42.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = omdVar42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().q2(c2, false);
                                            }
                                            boolean z2 = omdVar42.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z2;
                                            x0cVar722.display_gifts_button = z2;
                                            lyb lybVar2 = x0cVar722.disallowed_stargifts;
                                            if (lybVar2 == null) {
                                                lybVar2 = new lyb();
                                                x0cVar722.disallowed_stargifts = lybVar2;
                                            }
                                            lyb lybVar22 = omdVar42.settings.disallowed_stargifts;
                                            if (lybVar22 != null) {
                                                x0cVar722.flags |= 64;
                                                boolean z3 = lybVar22.disallow_unlimited_stargifts;
                                                lybVar2.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity22.J0 = !z3;
                                                boolean z4 = lybVar22.disallow_limited_stargifts;
                                                lybVar2.disallow_limited_stargifts = z4;
                                                privacyControlActivity22.L0 = !z4;
                                                boolean z5 = lybVar22.disallow_unique_stargifts;
                                                lybVar2.disallow_unique_stargifts = z5;
                                                privacyControlActivity22.N0 = !z5;
                                                boolean z6 = lybVar22.disallow_stargifts_from_channels;
                                                lybVar2.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity22.P0 = !z6;
                                                boolean z7 = lybVar22.disallow_premium_gifts;
                                                lybVar2.disallow_premium_gifts = z7;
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
            String M0 = ki6.M0(2131743175, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131746336, null);
            alertDialog$Builder.j(ki6.M0(2131754169, null), new sv8(this, b));
            alertDialog$Builder.g(ki6.M0(2131747145, null), new sv8(this, (byte) 2));
            showDialog(zeVar);
        }
        return false;
    }

    public final void I0() {
        lyb lybVar;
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
            x0c x0cVar = hx2.r(this.currentAccount).b0;
            byte b3 = (x0cVar == null || !x0cVar.new_noncontact_peers_require_premium) ? (byte) 0 : (byte) 2;
            this.N = b3;
            this.h = b3;
            this.M = new ArrayList();
            this.L = new ArrayList();
            if (x0cVar == null || (x0cVar.flags & 32) == 0) {
                this.Q = 10L;
                this.P = 10L;
            } else {
                long k = Utilities.k(x0cVar.noncontact_peers_paid_stars, getMessagesController().r4.X1.f(), 1L);
                this.Q = k;
                this.P = k;
                this.N = (byte) 3;
                this.h = (byte) 3;
            }
            ArrayList v = hx2.r(this.currentAccount).v(13);
            this.L = new ArrayList();
            if (v != null) {
                for (int i2 = 0; i2 < v.size(); i2++) {
                    kkc kkcVar = (kkc) v.get(i2);
                    if (kkcVar instanceof nkc) {
                        nkc nkcVar = (nkc) kkcVar;
                        int size = nkcVar.chats.size();
                        int i3 = 0;
                        while (i3 < size) {
                            i3 = fhg.f(i3, 1, -nkcVar.chats.get(i3).longValue(), this.L);
                        }
                    } else if (kkcVar instanceof rkc) {
                        this.L.addAll(((rkc) kkcVar).users);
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
        ArrayList v2 = hx2.r(this.currentAccount).v(i);
        if (v2 == null || v2.size() == 0) {
            this.N = (byte) 1;
        } else {
            Boolean bool2 = null;
            int i4 = 0;
            boolean z4 = false;
            boolean z5 = false;
            char c = 65535;
            while (i4 < v2.size()) {
                kkc kkcVar2 = (kkc) v2.get(i4);
                if (kkcVar2 instanceof nkc) {
                    nkc nkcVar2 = (nkc) kkcVar2;
                    int size2 = nkcVar2.chats.size();
                    int i5 = 0;
                    while (true) {
                        zArr = zArr6;
                        if (i5 >= size2) {
                            break;
                        }
                        i5 = fhg.f(i5, 1, -nkcVar2.chats.get(i5).longValue(), this.L);
                        zArr6 = zArr;
                        v2 = v2;
                        nkcVar2 = nkcVar2;
                        zArr4 = zArr4;
                    }
                    arrayList = v2;
                    zArr2 = zArr4;
                } else {
                    zArr = zArr6;
                    arrayList = v2;
                    zArr2 = zArr4;
                    if (kkcVar2 instanceof ukc) {
                        ukc ukcVar = (ukc) kkcVar2;
                        int i6 = 0;
                        for (int size3 = ukcVar.chats.size(); i6 < size3; size3 = size3) {
                            i6 = fhg.f(i6, 1, -ukcVar.chats.get(i6).longValue(), this.M);
                            zArr5 = zArr5;
                        }
                    } else {
                        zArr3 = zArr5;
                        if (kkcVar2 instanceof rkc) {
                            this.L.addAll(((rkc) kkcVar2).users);
                        } else if (kkcVar2 instanceof wkc) {
                            this.M.addAll(((wkc) kkcVar2).users);
                        } else if (kkcVar2 instanceof qkc) {
                            z4 = true;
                        } else {
                            if (kkcVar2 instanceof mkc) {
                                bool = Boolean.TRUE;
                            } else if (kkcVar2 instanceof tkc) {
                                bool = Boolean.FALSE;
                            } else {
                                boolean z6 = kkcVar2 instanceof lkc;
                                if (!z6) {
                                    boolean z7 = kkcVar2 instanceof skc;
                                    if (!z7 || z5) {
                                        if (kkcVar2 instanceof pkc) {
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
            pta ptaVar = this.b;
            if (ptaVar != null) {
                ptaVar.a(false, false);
            }
        }
        arrayList2.clear();
        ArrayList arrayList3 = this.s;
        arrayList3.clear();
        this.h = this.N;
        arrayList2.addAll(this.L);
        arrayList3.addAll(this.M);
        if (i == 6) {
            ArrayList v3 = hx2.r(this.currentAccount).v(7);
            if (v3 == null || v3.size() == 0) {
                this.O = (byte) 0;
            } else {
                int i7 = 0;
                while (true) {
                    if (i7 >= v3.size()) {
                        break;
                    }
                    kkc kkcVar3 = (kkc) v3.get(i7);
                    if (kkcVar3 instanceof lkc) {
                        this.O = (byte) 0;
                        break;
                    } else if (kkcVar3 instanceof skc) {
                        this.O = (byte) 2;
                        break;
                    } else {
                        if (kkcVar3 instanceof pkc) {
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
            x0c x0cVar2 = getContactsController().b0;
            boolean z9 = x0cVar2 != null && x0cVar2.hide_read_marks;
            this.F0 = z9;
            this.G0 = z9;
        }
        if (i == 12) {
            x0c x0cVar3 = getContactsController().b0;
            boolean z10 = x0cVar3 != null && x0cVar3.display_gifts_button;
            this.H0 = z10;
            this.I0 = z10;
            if (x0cVar3 == null || (lybVar = x0cVar3.disallowed_stargifts) == null) {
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
                boolean z11 = !lybVar.disallow_unlimited_stargifts;
                this.K0 = z11;
                this.J0 = z11;
                boolean z12 = !lybVar.disallow_limited_stargifts;
                this.M0 = z12;
                this.L0 = z12;
                boolean z13 = !lybVar.disallow_unique_stargifts;
                this.O0 = z13;
                this.N0 = z13;
                boolean z14 = !lybVar.disallow_stargifts_from_channels;
                this.Q0 = z14;
                this.P0 = z14;
                boolean z15 = !lybVar.disallow_premium_gifts;
                this.S0 = z15;
                this.R0 = z15;
            }
        }
        Y0(false);
        nm.a4(this.c);
    }

    public final void J0() {
        x0c x0cVar;
        kkc kkcVar;
        this.b.b(false);
        byte b = 1;
        int i = this.H;
        if ((i == 10 || i == 1 || i == 2) && this.N != 0 && (x0cVar = hx2.r(this.currentAccount).b0) != null && (x0cVar.new_noncontact_peers_require_premium || x0cVar.noncontact_peers_paid_stars > 0)) {
            int[] iArr = {1, 2};
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = iArr[i2];
                ArrayList v = hx2.r(this.currentAccount).v(i3);
                if (i3 != i) {
                    if (v != null) {
                        int size = v.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = v.get(i4);
                            i4++;
                            kkc kkcVar2 = (kkc) obj;
                            if (lkc.class.isInstance(kkcVar2)) {
                                kkcVar = (kkc) lkc.class.cast(kkcVar2);
                                break;
                            }
                        }
                    }
                    kkcVar = null;
                    if (kkcVar != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                        String M0 = ki6.M0(i3 == 1 ? 2131752070 : 2131752072, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = ki6.M0(i3 == 1 ? 2131752071 : 2131752073, null);
                        alertDialog$Builder.j(ki6.M0(2131752069, null), new oi((Object) this, i3, (byte) 19));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), new sv8(this, b));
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
        u3d u3dVar = (u3d) tLObject;
        gj7.w1(this.currentAccount).q4(u3dVar.users, false);
        gj7.w1(this.currentAccount).j4(u3dVar.chats, false);
        hx2.r(this.currentAccount).M(13, u3dVar.rules);
        nm.h3(new nd8(this, zArr, (byte) 27));
    }

    public final void M0(TLRPC.TL_error tL_error, TLObject tLObject, AtomicInteger atomicInteger) {
        if (tL_error != null) {
            u41.b0(this).g0(tL_error, false);
            return;
        }
        hx2.r(this.currentAccount).M(7, ((u3d) tLObject).rules);
        if (atomicInteger.decrementAndGet() == 0) {
            J0();
        }
    }

    public final /* synthetic */ void N0(TLRPC.TL_error tL_error, TLObject tLObject, AtomicInteger atomicInteger) {
        if (tL_error != null) {
            T0();
            return;
        }
        u3d u3dVar = (u3d) tLObject;
        gj7.w1(this.currentAccount).q4(u3dVar.users, false);
        gj7.w1(this.currentAccount).j4(u3dVar.chats, false);
        hx2.r(this.currentAccount).M(this.H, u3dVar.rules);
        if (atomicInteger.decrementAndGet() == 0) {
            J0();
        }
    }

    public final void O0() {
        TLRPC.Photo photo;
        this.C0 = null;
        this.D0 = null;
        rzc c2 = getMessagesController().c2(getUserConfig().n);
        if (c2 == null || (photo = c2.fallback_photo) == null) {
            return;
        }
        c2.flags &= -4194305;
        c2.fallback_photo = null;
        getMessagesStorage().q2(c2, true);
        V0();
        Y0(true);
        f6c f6cVar = new f6c((byte) 0);
        f6cVar.id = photo.id;
        f6cVar.access_hash = photo.access_hash;
        byte[] bArr = photo.file_reference;
        f6cVar.file_reference = bArr;
        if (bArr == null) {
            f6cVar.file_reference = new byte[0];
        }
        gj7.w1(this.currentAccount).k0(f6cVar);
        yv7.f(this.currentAccount).k(yv7.e0, new Object[0]);
    }

    public final void P0(int i, View view) {
        boolean z;
        byte b;
        oy0 oy0Var = oy0.H;
        byte b2 = 1;
        if (i == this.currentPhotoForRestRow) {
            ze zeVar = qk.L(getParentActivity(), ki6.M0(2131745853, null), ki6.M0(2131745854, null), ki6.M0(2131745885, null), new pv8(this, b2), null).a;
            zeVar.show();
            zeVar.i();
            return;
        }
        byte b3 = 10;
        byte b4 = 2;
        r9 = false;
        boolean z2 = false;
        if (i == this.photoForRestRow) {
            ou5 ou5Var = this.x0;
            if (ou5Var != null) {
                ou5Var.n(false, new sd(b3), new ri8(this, b4), 0);
                this.y0.I(0);
                this.y0.L(43);
                this.z0.e.d();
                return;
            }
            return;
        }
        if (this.H == 10 && i == this.T && !getMessagesController().r4.D2.f && !getUserConfig().p()) {
            u41.b0(this).L(R.raw.star_premium_2, ki6.M0(2131747336, null), nm.X2(ki6.M0(2131747337, null)), ki6.M0(2131747338, null), new pv8(this, b4)).j();
            oy0Var.a();
            int i2 = -this.T0;
            this.T0 = i2;
            nm.F3(i2, view, null);
            return;
        }
        byte b5 = 3;
        if (this.H == 8 && ((i == this.T || i == this.nobodyRow) && !getUserConfig().p())) {
            u41.b0(this).L(R.raw.star_premium_2, ki6.M0(2131747336, null), nm.X2(ki6.M0(2131747337, null)), ki6.M0(2131747338, null), new pv8(this, b5)).j();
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
            n41.e();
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
            jj5 jj5Var = new jj5(bundle);
            if (this.H == 10) {
                jj5Var.P = ki6.M0(2131745855, null);
            }
            if (i == this.X) {
                if (this.I[this.N == 2 ? (char) 0 : (char) 1]) {
                    z = true;
                    if (z3 && this.J[this.N]) {
                        z2 = true;
                    }
                    jj5Var.B0(arrayList, z, z2);
                    jj5Var.x = new ir3(i, this, z3);
                    jj5Var.i0 = true;
                    presentFragment(jj5Var);
                    return;
                }
            }
            z = false;
            if (z3) {
                z2 = true;
            }
            jj5Var.B0(arrayList, z, z2);
            jj5Var.x = new ir3(i, this, z3);
            jj5Var.i0 = true;
            presentFragment(jj5Var);
            return;
        }
        if (i == this.g0) {
            presentFragment(new PrivacyControlActivity(3, false));
            return;
        }
        if (i == this.readRow) {
            this.G0 = !this.G0;
            W0();
            ((xfe) view).setChecked(this.G0);
            return;
        }
        if (i == this.j0) {
            presentFragment(new PremiumPreviewFragment(0, "lastseen"));
            return;
        }
        if (i == this.showGiftIconRow) {
            this.I0 = !this.I0;
            W0();
            ((xfe) view).setChecked(this.I0);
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
            xfe xfeVar = (xfe) view;
            xfeVar.setChecked(this.M0);
            if (this.M0 && !getUserConfig().p()) {
                xfeVar.setCheckBoxIcon(R.drawable.permission_locked);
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
            xfe xfeVar2 = (xfe) view;
            xfeVar2.setChecked(this.K0);
            if (this.K0 && !getUserConfig().p()) {
                xfeVar2.setCheckBoxIcon(R.drawable.permission_locked);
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
            xfe xfeVar3 = (xfe) view;
            xfeVar3.setChecked(this.O0);
            if (this.O0 && !getUserConfig().p()) {
                xfeVar3.setCheckBoxIcon(R.drawable.permission_locked);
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
            xfe xfeVar4 = (xfe) view;
            xfeVar4.setChecked(this.Q0);
            if (this.Q0 && !getUserConfig().p()) {
                xfeVar4.setCheckBoxIcon(R.drawable.permission_locked);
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
            xfe xfeVar5 = (xfe) view;
            xfeVar5.setChecked(this.S0);
            if (this.S0 && !getUserConfig().p()) {
                xfeVar5.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (G05 != G0()) {
                Y0(true);
                nm.a4(this.c);
            }
        }
    }

    public final void Q0(TLObject tLObject) {
        if (tLObject != null) {
            vgd vgdVar = (vgd) tLObject;
            rzc c2 = getMessagesController().c2(getUserConfig().n);
            c2.flags |= TLObject.FLAG_22;
            c2.fallback_photo = vgdVar.photo;
            getMessagesStorage().q2(c2, true);
            yv7.f(this.currentAccount).k(yv7.e0, new Object[0]);
            TLRPC.PhotoSize y = og4.y(vgdVar.photo.sizes, 100, false, null, false);
            TLRPC.PhotoSize y2 = og4.y(vgdVar.photo.sizes, 1000, false, null, false);
            if (y != null && this.C0 != null) {
                og4.I(this.currentAccount);
                File M = og4.M(y, null, true, true);
                og4.I(this.currentAccount);
                og4.M(this.C0, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.C0.location.volume_id);
                sb.append("_");
                String k = emb.k(sb, this.C0.location.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                xt5.z().P(k, emb.k(sb2, y.location.local_id, "@50_50"), yt5.e(y.location));
            }
            if (y2 == null || this.C0 == null) {
                return;
            }
            og4.I(this.currentAccount);
            File M2 = og4.M(y2, null, true, true);
            og4.I(this.currentAccount);
            og4.M(this.C0.location, null, true, true).renameTo(M2);
        }
    }

    public final void R0() {
        if (getParentActivity() == null) {
            return;
        }
        int i = this.H;
        if (i == 10 && this.N == 3 && !getUserConfig().p()) {
            showDialog(new lt8((org.telegram.ui.ActionBar.e) this, 27, true));
            return;
        }
        if (this.N != 0 && i == 0 && !getUserConfig().p()) {
            SharedPreferences g1 = gj7.g1();
            if (!g1.getBoolean("privacyAlertShowed", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                ze zeVar = alertDialog$Builder.a;
                if (i == 1) {
                    zeVar.X = ki6.M0(2131742227, null);
                } else {
                    zeVar.X = ki6.M0(2131751608, null);
                }
                zeVar.V = ki6.M0(R.string.AppName, null);
                alertDialog$Builder.j(ki6.M0(2131747396, null), new ed8((Object) this, (Object) g1, (byte) 15));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                showDialog(zeVar);
                return;
            }
        }
        F0();
    }

    public final void S0() {
        bw8 bw8Var;
        bw8 bw8Var2 = this.d;
        if (bw8Var2 != null) {
            bw8Var2.e.k.fwd_from.from_id = new tic();
            byte b = this.N;
            if (b == 0) {
                String M0 = ki6.M0(2131746401, null);
                ym5 ym5Var = this.e;
                if (ym5Var != null) {
                    ym5Var.v(M0);
                }
                bw8Var = this.d;
                bw8Var.e.k.fwd_from.from_id.user_id = 1L;
            } else if (b == 1) {
                String M02 = ki6.M0(2131746397, null);
                ym5 ym5Var2 = this.e;
                if (ym5Var2 != null) {
                    ym5Var2.v(M02);
                }
                bw8Var = this.d;
                bw8Var.e.k.fwd_from.from_id.user_id = 0L;
            } else {
                String M03 = ki6.M0(2131746402, null);
                ym5 ym5Var3 = this.e;
                if (ym5Var3 != null) {
                    ym5Var3.v(M03);
                }
                bw8Var = this.d;
                bw8Var.e.k.fwd_from.from_id.user_id = 1L;
            }
            bw8Var.b.N1();
        }
    }

    public final void T0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(R.string.AppName, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131746404, null);
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        showDialog(zeVar);
    }

    public final void U0() {
        u41.b0(this).L(R.raw.star_premium_2, ki6.M0(2131747336, null), nm.X2(ki6.M0(2131747337, null)), ki6.M0(2131747338, null), new pv8(this, (byte) 0)).j();
    }

    public final void V0() {
        TLRPC.PhotoSize photoSize;
        tfe tfeVar = this.z0;
        if (tfeVar != null) {
            if (this.C0 == null) {
                tfeVar.getTextView().k(ki6.a0("SetPhotoForRest", null, 2131745073, new Object[0]));
                this.z0.setNeedDivider(false);
            } else {
                tfeVar.getTextView().k(ki6.a0("UpdatePhotoForRest", null, 2131743266, new Object[0]));
                this.z0.setNeedDivider(true);
            }
        }
        cg0 cg0Var = this.A0;
        if (cg0Var == null || (photoSize = this.C0) == null) {
            return;
        }
        TLRPC.Photo photo = this.D0;
        if (photo != null) {
            cg0Var.m(yt5.i(photoSize, photo), "50_50", null, b6f.h(this.currentAccount).f());
        } else {
            cg0Var.m(yt5.e(photoSize.location), "50_50", null, b6f.h(this.currentAccount).f());
        }
    }

    public final void W0() {
        this.b.a(K0(), true);
    }

    public final void X0() {
        bw8 bw8Var;
        if (this.e == null || (bw8Var = this.d) == null || this.fragmentView == null) {
            return;
        }
        if (bw8Var.getParent() != this.c || !this.d.isAttachedToWindow()) {
            this.e.f(false);
            return;
        }
        bw8 bw8Var2 = this.d;
        int[] iArr = this.f;
        bw8Var2.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        this.fragmentView.getLocationInWindow(iArr);
        this.e.z(this.d.b.getForwardNameCenterX() + this.d.b.getLeft() + (i - iArr[0]), nm.M(44.0f) + this.d.getPaddingTop() + (i2 - iArr[1]), false);
    }

    public final void Y0(boolean z) {
        wv8 wv8Var;
        int i;
        ArrayList arrayList;
        byte b;
        rzc c2;
        if (z) {
            wv8Var = new wv8(this);
            wv8Var.e(wv8Var.b);
            wv8Var.a = this.w0;
        } else {
            wv8Var = null;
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
        if (getMessagesController().r4.a2.f && this.H == 10) {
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
            if (this.H == 0 && !getMessagesController().T3()) {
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
        aw8 aw8Var = this.a;
        if (aw8Var != null) {
            if (!z) {
                aw8Var.f();
                return;
            }
            int childCount = this.c.getChildCount();
            for (int i28 = 0; i28 < childCount; i28++) {
                View childAt = this.c.getChildAt(i28);
                if (childAt instanceof wa9) {
                    kf9 kf9Var = this.c;
                    View I = kf9Var.I(childAt);
                    kg9 W = I == null ? null : kf9Var.W(I);
                    if (W != null) {
                        int b3 = W.b();
                        wa9 wa9Var = (wa9) childAt;
                        int i29 = this.everybodyRow;
                        if (b3 == i29 || b3 == this.T || b3 == this.nobodyRow || b3 == this.l0) {
                            wa9Var.a(this.N == (b3 == i29 ? (byte) 0 : b3 == this.T ? (byte) 2 : b3 == this.nobodyRow ? (byte) 1 : (byte) 3), true);
                        } else {
                            wa9Var.a(this.O == (b3 == this.c0 ? (byte) 1 : (byte) 0), true);
                        }
                    }
                }
            }
            wv8Var.e(wv8Var.c);
            s2f.b(wv8Var, true).c(this.a);
            nm.a4(this.c);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.dd));
        hashSet.add(Integer.valueOf(aje.xb));
        hashSet.add(Integer.valueOf(aje.wb));
        hashSet.add(Integer.valueOf(aje.vb));
        hashSet.add(Integer.valueOf(aje.ub));
        hashSet.add(Integer.valueOf(aje.nb));
        hashSet.add(Integer.valueOf(aje.mb));
        hashSet.add(Integer.valueOf(aje.qb));
        hashSet.add(Integer.valueOf(aje.pb));
        hashSet.add(Integer.valueOf(aje.ob));
        hashSet.add(Integer.valueOf(aje.lb));
        hashSet.add(Integer.valueOf(aje.na));
        hashSet.add(Integer.valueOf(aje.Oc));
        hashSet.add(Integer.valueOf(aje.la));
        hashSet.add(Integer.valueOf(aje.b7));
        hashSet.add(Integer.valueOf(aje.a7));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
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
            this.d = new bw8(this, context);
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        byte b = 10;
        if (i == 6) {
            this.simpleActionBar.setTitle(ki6.M0(2131746356, null));
        } else if (i == 5) {
            this.simpleActionBar.setTitle(ki6.M0(2131746403, null));
        } else if (i == 4) {
            this.simpleActionBar.setTitle(ki6.M0(2131746343, null));
        } else if (i == 9) {
            this.simpleActionBar.setTitle(ki6.M0(2131746433, null));
        } else if (i == 14) {
            this.simpleActionBar.setTitle(ki6.M0(2131746370, null));
        } else if (i == 3) {
            this.simpleActionBar.setTitle(ki6.M0(2131746366, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(ki6.M0(2131752539, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(ki6.M0(2131746383, null));
        } else if (i == 8) {
            this.simpleActionBar.setTitle(ki6.M0(2131746324, null));
        } else if (i == 0) {
            this.simpleActionBar.setTitle(ki6.M0(2131746381, null));
        } else if (i == 10) {
            this.simpleActionBar.setTitle(ki6.M0(2131746376, null));
        } else if (i == 11) {
            this.simpleActionBar.setTitle(ki6.M0(2131746426, null));
        } else if (i == 12) {
            this.simpleActionBar.setTitle(ki6.M0(2131746395, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 0));
        this.simpleActionBar.E();
        pta D = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        this.b = D;
        D.a(K0(), false);
        this.a = new aw8(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.c = kf9Var;
        kf9Var.z1();
        this.c.setLayoutManager(new tb6(1, false));
        this.c.setSectionsDrawBackground(true);
        this.c.setVerticalScrollBarEnabled(false);
        ((qe3) this.c.getItemAnimator()).C = false;
        frameLayout.addView(this.c, nqh.c(-1.0f, -1));
        if (this.d != null) {
            ym5 ym5Var = new ym5(context, 1);
            ym5Var.r(true);
            ym5Var.h = nm.M(250.0f);
            ym5Var.d = -1L;
            ym5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
            ym5Var.a0 = false;
            this.e = ym5Var;
            ym5Var.setPadding(nm.M(19.0f), 0, nm.M(19.0f), 0);
            this.e.l(getBaseSimpleGlass().c, null);
            frameLayout.addView(this.e, nqh.e(-1, yv7.f2, 55));
            this.c.l(new rc7(this, b));
        }
        this.c.setAdapter(this.a);
        this.c.setOnItemClickListener(new dl4(this, (byte) 26));
        vv8 vv8Var = new vv8(this);
        vv8Var.n(350L);
        vv8Var.o(h63.h);
        vv8Var.C = false;
        this.c.setItemAnimator(vv8Var);
        S0();
        return this.fragmentView;
    }

    @Override // nu5
    public final boolean d() {
        return true;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bw8 bw8Var;
        if (i == yv7.m0) {
            I0();
            return;
        }
        if (i == yv7.r4) {
            this.c.n1();
        } else {
            if (i != yv7.I4 || (bw8Var = this.d) == null) {
                return;
            }
            bw8Var.invalidate();
        }
    }

    @Override // nu5
    public final ol8 getCloseIntoObject() {
        return null;
    }

    @Override // nu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Pc));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Qc));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Fd));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Lb));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Hd));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Nb));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Jd));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ob));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ld));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Qb));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Yd));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.dc));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Zd));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Yb));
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
        yv7.f(this.currentAccount).b(this, yv7.m0);
        yv7.e().b(this, yv7.I4);
        yv7.e().b(this, yv7.r4);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.m0);
        yv7.e().n(this, yv7.I4);
        yv7.e().n(this, yv7.r4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ou5 ou5Var = this.x0;
        if (ou5Var != null) {
            ou5Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        Y0(false);
        ou5 ou5Var = this.x0;
        if (ou5Var != null) {
            ou5Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            bw8 bw8Var = this.d;
            if (bw8Var != null) {
                bw8Var.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // nu5
    public final void p(final p3c p3cVar, final p3c p3cVar2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        nm.h3(new Runnable() { // from class: tv8
            @Override // java.lang.Runnable
            public final void run() {
                PrivacyControlActivity privacyControlActivity = PrivacyControlActivity.this;
                TLRPC.PhotoSize photoSize3 = photoSize2;
                privacyControlActivity.C0 = photoSize3;
                privacyControlActivity.D0 = null;
                privacyControlActivity.V0();
                p3c p3cVar3 = p3cVar;
                p3c p3cVar4 = p3cVar2;
                if (p3cVar3 != null || p3cVar4 != null) {
                    e9e e9eVar = new e9e();
                    if (p3cVar3 != null) {
                        e9eVar.file = p3cVar3;
                        e9eVar.flags |= 1;
                    }
                    if (p3cVar4 != null) {
                        e9eVar.video = p3cVar4;
                        int i = e9eVar.flags;
                        e9eVar.video_start_ts = d;
                        e9eVar.flags = i | 6;
                    }
                    TLRPC.VideoSize videoSize2 = videoSize;
                    if (videoSize2 != null) {
                        e9eVar.video_emoji_markup = videoSize2;
                        e9eVar.flags |= 16;
                    }
                    e9eVar.fallback = true;
                    e9eVar.flags |= 8;
                    privacyControlActivity.getConnectionsManager().sendRequest(e9eVar, new wj5(privacyControlActivity, (byte) 18));
                    y0d y0dVar = new y0d();
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    y0dVar.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_small = photoSize3.location;
                    tL_userProfilePhoto.photo_big = photoSize.location;
                    y0dVar.first_name = privacyControlActivity.getUserConfig().f().first_name;
                    y0dVar.last_name = privacyControlActivity.getUserConfig().f().last_name;
                    y0dVar.access_hash = privacyControlActivity.getUserConfig().f().access_hash;
                    u41.b0(privacyControlActivity).V(Collections.singletonList(y0dVar), ki6.M0(2131746830, null), null, null).j();
                }
                privacyControlActivity.Y0(false);
            }
        });
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // nu5
    public final void c0() {
    }

    @Override // nu5
    public final void N(float f) {
    }

    @Override // nu5
    public final void V(boolean z, boolean z2) {
    }

    public PrivacyControlActivity(int i) {
        this(i, false);
    }
}

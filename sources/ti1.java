// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class ti1 extends e implements ss7 {
    public final Drawable A0;
    public final Drawable B0;
    public final Paint C0;
    public rwb H;
    public ibd I;
    public ibd J;
    public ibd K;
    public Drawable L;
    public SpannableStringBuilder M;
    public boolean N;
    public a79 O;
    public t7 P;
    public rb9 Q;
    public hi1 R;
    public FrameLayout S;
    public k61 T;
    public di1 U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public int b0;
    public osd c;
    public int c0;
    public boolean d;
    public int d0;
    public int e;
    public boolean e0;
    public int f;
    public int f0;
    public int g0;
    public long h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public long n;
    public int n0;
    public int o0;
    public e p0;
    public ei1 q0;
    public int r;
    public float r0;
    public int s;
    public ValueAnimator s0;
    public boolean t0;
    public wue u0;
    public final SparseIntArray v0;
    public long w;
    public final c77 w0;
    public long x;
    public final c77 x0;
    public rwb y;
    public final c77 y0;
    public final c77 z0;

    public ti1(long j) {
        super(null);
        boolean o = ave.I.o();
        this.N = o;
        this.V = 0;
        this.t0 = o;
        this.v0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.C0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(ave.u0(ave.X6, this.resourceProvider));
        this.A0 = a.b.getDrawable(R.drawable.msg_check_s).mutate();
        this.B0 = a.b.getDrawable(R.drawable.msg_halfcheck).mutate();
        this.a = j;
        iqb O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            this.b = O0.level;
        }
        gg7.w1(this.currentAccount).I0().j(j, new x0(this, O0, (byte) 16));
        this.resourceProvider = new si1(this);
        this.w0 = new c77(0, false, false, this.resourceProvider);
        this.x0 = new c77(0, false, true, this.resourceProvider);
        this.y0 = new c77(0, true, false, this.resourceProvider);
        this.z0 = new c77(0, true, true, this.resourceProvider);
    }

    public static void n1(View view) {
        if (view instanceof ii1) {
            ((ii1) view).updateColors();
            return;
        }
        if (view instanceof rre) {
            ((rre) view).updateColors();
        } else if (view instanceof li1) {
            ((li1) view).updateColors();
        } else if (view instanceof ri1) {
            ((ri1) view).updateColors();
        }
    }

    public final void F0() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        aVar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(ave.u8) : -1);
        this.actionBar.L((!this.d || this.s == -1) ? getThemedColor(ave.p8) : -1, false);
    }

    public void H0() {
        F0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(ave.m8));
        }
        rb9 rb9Var = this.Q;
        if (rb9Var != null && this.d) {
            rb9Var.setBackgroundColor(getThemedColor(ave.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(ave.U6));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0() {
        int[] iArr;
        long j;
        byte b;
        boolean z;
        long j2;
        long j3;
        dnc dncVar;
        int i;
        int i2;
        long j4;
        int i3;
        long j5;
        if (this.c == null || this.T.U) {
            return;
        }
        int i4 = this.b;
        int h1 = h1();
        long j6 = this.a;
        final byte b2 = 0;
        if (i4 < h1) {
            this.T.setLoading(true);
            getMessagesController().I0().G(j6, this.c, new xh1(this, b2));
            return;
        }
        int[] iArr2 = {0};
        final qv0 qv0Var = new qv0((Object) this, (Object) new boolean[]{false}, (Object) new int[]{0}, (Object) iArr2, (byte) 2);
        long j7 = -j6;
        iqb O0 = getMessagesController().O0(Long.valueOf(j7));
        if (O0 == null) {
            qe4.d("channel is null in ChannelColorAcitivity");
            os2.v(null, 2131743292, j41.b0(this), R.raw.error, 36);
            return;
        }
        this.T.setLoading(true);
        if (this.e == this.f) {
            iArr = iArr2;
            j = j6;
            if (this.h == this.n) {
                z = true;
                j2 = j7;
                b = 3;
                final byte b3 = 2;
                if (this.r == this.s || this.w != this.x) {
                    y3e y3eVar = new y3e();
                    j3 = j2;
                    y3eVar.channel = getMessagesController().j1(j3);
                    y3eVar.for_profile = z;
                    dncVar = O0.profile_color;
                    if (dncVar == null) {
                        dncVar = new fnc();
                        O0.profile_color = dncVar;
                        O0.flags2 |= 256;
                    }
                    i = this.s;
                    if (i < 0) {
                        y3eVar.flags |= 4;
                        y3eVar.color = i;
                        i2 = dncVar.flags | 1;
                        dncVar.flags = i2;
                        dncVar.color = i;
                    } else {
                        i2 = dncVar.flags & (-2);
                        dncVar.flags = i2;
                    }
                    j4 = this.x;
                    if (j4 == 0) {
                        i3 = 4;
                        y3eVar.flags |= 1;
                        y3eVar.background_emoji_id = j4;
                        dncVar.flags = i2 | 2;
                        dncVar.background_emoji_id = j4;
                    } else {
                        i3 = 4;
                        dncVar.flags = i2 & (-3);
                        dncVar.background_emoji_id = 0L;
                    }
                    final byte b4 = 1;
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(y3eVar, new RequestDelegate(this) { // from class: wh1
                        public final /* synthetic */ ti1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, jxb jxbVar) {
                            byte b5 = b4;
                            qv0 qv0Var2 = qv0Var;
                            ti1 ti1Var = this.b;
                            switch (b5) {
                                case 0:
                                    if (tLObject instanceof g8d) {
                                        ti1Var.getMessagesController().d4((g8d) tLObject, false);
                                    } else {
                                        ti1Var.getClass();
                                    }
                                    qv0Var2.a(jxbVar);
                                    break;
                                case 1:
                                    if (tLObject instanceof g8d) {
                                        ti1Var.getMessagesController().d4((g8d) tLObject, false);
                                    } else {
                                        ti1Var.getClass();
                                    }
                                    qv0Var2.a(jxbVar);
                                    break;
                                case 2:
                                    if (tLObject instanceof g8d) {
                                        ti1Var.getMessagesController().d4((g8d) tLObject, false);
                                    } else {
                                        ti1Var.getClass();
                                    }
                                    qv0Var2.a(jxbVar);
                                    break;
                                default:
                                    if (tLObject instanceof g8d) {
                                        ti1Var.getMessagesController().d4((g8d) tLObject, false);
                                    } else {
                                        ti1Var.getClass();
                                    }
                                    qv0Var2.a(jxbVar);
                                    break;
                            }
                        }
                    });
                } else {
                    j3 = j2;
                    i3 = 4;
                }
                if (gf2.t(this.I, this.J)) {
                    gfe gfeVar = new gfe();
                    j5 = j;
                    gfeVar.peer = getMessagesController().n1(j5);
                    ibd ibdVar = this.J;
                    if (ibdVar != null) {
                        boolean isEmpty = TextUtils.isEmpty(gf2.h(ibdVar));
                        int i5 = gfeVar.flags | 1;
                        if (isEmpty) {
                            gfeVar.flags = i5;
                            ibd ibdVar2 = this.J;
                            if (ibdVar2 instanceof mbd) {
                                e8c e8cVar = new e8c();
                                ibd ibdVar3 = this.J;
                                e8cVar.id = ibdVar3.id;
                                e8cVar.access_hash = ibdVar3.access_hash;
                                gfeVar.wallpaper = e8cVar;
                            } else if (ibdVar2 instanceof nbd) {
                                f8c f8cVar = new f8c();
                                f8cVar.id = this.J.id;
                                gfeVar.wallpaper = f8cVar;
                            }
                        } else {
                            gfeVar.flags = i5;
                            f8c f8cVar2 = new f8c();
                            gfeVar.wallpaper = f8cVar2;
                            f8cVar2.id = 0L;
                            gfeVar.flags |= 4;
                            kbd kbdVar = new kbd();
                            gfeVar.settings = kbdVar;
                            kbdVar.flags |= 128;
                            kbdVar.emoticon = gf2.h(this.J);
                        }
                    }
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(gfeVar, new RequestDelegate(this) { // from class: wh1
                        public final /* synthetic */ ti1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, jxb jxbVar) {
                            byte b5 = b3;
                            qv0 qv0Var2 = qv0Var;
                            ti1 ti1Var = this.b;
                            switch (b5) {
                                case 0:
                                    if (tLObject instanceof g8d) {
                                        ti1Var.getMessagesController().d4((g8d) tLObject, false);
                                    } else {
                                        ti1Var.getClass();
                                    }
                                    qv0Var2.a(jxbVar);
                                    break;
                                case 1:
                                    if (tLObject instanceof g8d) {
                                        ti1Var.getMessagesController().d4((g8d) tLObject, false);
                                    } else {
                                        ti1Var.getClass();
                                    }
                                    qv0Var2.a(jxbVar);
                                    break;
                                case 2:
                                    if (tLObject instanceof g8d) {
                                        ti1Var.getMessagesController().d4((g8d) tLObject, false);
                                    } else {
                                        ti1Var.getClass();
                                    }
                                    qv0Var2.a(jxbVar);
                                    break;
                                default:
                                    if (tLObject instanceof g8d) {
                                        ti1Var.getMessagesController().d4((g8d) tLObject, false);
                                    } else {
                                        ti1Var.getClass();
                                    }
                                    qv0Var2.a(jxbVar);
                                    break;
                            }
                        }
                    });
                    lqb P0 = getMessagesController().P0(j3);
                    gf2.e(this.currentAccount).p(j5, this.J);
                    if (P0 != null) {
                        ibd ibdVar4 = this.J;
                        int i6 = P0.flags2;
                        if (ibdVar4 == null) {
                            P0.flags2 = i6 & (-129);
                            P0.wallpaper = null;
                        } else {
                            P0.flags2 = i6 | 128;
                            P0.wallpaper = ibdVar4;
                        }
                        getMessagesController().g4(P0);
                        ws7 notificationCenter = getNotificationCenter();
                        Object[] objArr = new Object[i3];
                        objArr[0] = P0;
                        objArr[1] = 0;
                        Boolean bool = Boolean.FALSE;
                        objArr[2] = bool;
                        objArr[b] = bool;
                        notificationCenter.k(ws7.V, objArr);
                    }
                } else {
                    j5 = j;
                }
                if (!nth.a(this.y, this.H)) {
                    z3e z3eVar = new z3e();
                    z3eVar.channel = getMessagesController().j1(j3);
                    rwb rwbVar = this.H;
                    if (rwbVar == null || (rwbVar instanceof uwb)) {
                        z3eVar.emoji_status = new uwb();
                        O0.emoji_status = new uwb();
                        O0.flags2 &= -513;
                    } else if (rwbVar instanceof twb) {
                        twb twbVar = (twb) rwbVar;
                        wwb wwbVar = new wwb();
                        wwbVar.collectible_id = twbVar.collectible_id;
                        wwbVar.flags = twbVar.flags;
                        wwbVar.until = twbVar.until;
                        z3eVar.emoji_status = wwbVar;
                        O0.emoji_status = this.H;
                        O0.flags |= 512;
                    } else {
                        z3eVar.emoji_status = rwbVar;
                        O0.emoji_status = rwbVar;
                        O0.flags |= 512;
                    }
                    getMessagesController().C5(j5, this.H);
                    iArr[0] = iArr[0] + 1;
                    final byte b5 = b;
                    getConnectionsManager().sendRequest(z3eVar, new RequestDelegate(this) { // from class: wh1
                        public final /* synthetic */ ti1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, jxb jxbVar) {
                            byte b52 = b5;
                            qv0 qv0Var2 = qv0Var;
                            ti1 ti1Var = this.b;
                            switch (b52) {
                                case 0:
                                    if (tLObject instanceof g8d) {
                                        ti1Var.getMessagesController().d4((g8d) tLObject, false);
                                    } else {
                                        ti1Var.getClass();
                                    }
                                    qv0Var2.a(jxbVar);
                                    break;
                                case 1:
                                    if (tLObject instanceof g8d) {
                                        ti1Var.getMessagesController().d4((g8d) tLObject, false);
                                    } else {
                                        ti1Var.getClass();
                                    }
                                    qv0Var2.a(jxbVar);
                                    break;
                                case 2:
                                    if (tLObject instanceof g8d) {
                                        ti1Var.getMessagesController().d4((g8d) tLObject, false);
                                    } else {
                                        ti1Var.getClass();
                                    }
                                    qv0Var2.a(jxbVar);
                                    break;
                                default:
                                    if (tLObject instanceof g8d) {
                                        ti1Var.getMessagesController().d4((g8d) tLObject, false);
                                    } else {
                                        ti1Var.getClass();
                                    }
                                    qv0Var2.a(jxbVar);
                                    break;
                            }
                        }
                    });
                }
                if (iArr[0] != 0) {
                    finishFragment();
                    this.T.setLoading(false);
                    return;
                } else {
                    getMessagesController().f4(false, O0);
                    ws7 notificationCenter2 = getNotificationCenter();
                    int i7 = gg7.A5;
                    notificationCenter2.k(2, Integer.valueOf(TLObject.FLAG_19));
                    return;
                }
            }
        } else {
            iArr = iArr2;
            j = j6;
        }
        y3e y3eVar2 = new y3e();
        y3eVar2.channel = getMessagesController().j1(j7);
        y3eVar2.for_profile = false;
        dnc dncVar2 = O0.color;
        if (dncVar2 == null) {
            dncVar2 = new fnc();
            O0.color = dncVar2;
            O0.flags2 |= 128;
        }
        int i8 = y3eVar2.flags;
        y3eVar2.flags = i8 | 4;
        int i9 = this.f;
        y3eVar2.color = i9;
        int i10 = dncVar2.flags;
        b = 3;
        int i11 = i10 | 1;
        dncVar2.flags = i11;
        dncVar2.color = i9;
        z = true;
        j2 = j7;
        long j8 = this.n;
        if (j8 != 0) {
            y3eVar2.flags = i8 | 5;
            y3eVar2.background_emoji_id = j8;
            dncVar2.flags = i10 | 3;
            dncVar2.background_emoji_id = j8;
        } else {
            dncVar2.flags = i11 & (-3);
            dncVar2.background_emoji_id = 0L;
        }
        iArr[0] = iArr[0] + 1;
        getConnectionsManager().sendRequest(y3eVar2, new RequestDelegate(this) { // from class: wh1
            public final /* synthetic */ ti1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                byte b52 = b2;
                qv0 qv0Var2 = qv0Var;
                ti1 ti1Var = this.b;
                switch (b52) {
                    case 0:
                        if (tLObject instanceof g8d) {
                            ti1Var.getMessagesController().d4((g8d) tLObject, false);
                        } else {
                            ti1Var.getClass();
                        }
                        qv0Var2.a(jxbVar);
                        break;
                    case 1:
                        if (tLObject instanceof g8d) {
                            ti1Var.getMessagesController().d4((g8d) tLObject, false);
                        } else {
                            ti1Var.getClass();
                        }
                        qv0Var2.a(jxbVar);
                        break;
                    case 2:
                        if (tLObject instanceof g8d) {
                            ti1Var.getMessagesController().d4((g8d) tLObject, false);
                        } else {
                            ti1Var.getClass();
                        }
                        qv0Var2.a(jxbVar);
                        break;
                    default:
                        if (tLObject instanceof g8d) {
                            ti1Var.getMessagesController().d4((g8d) tLObject, false);
                        } else {
                            ti1Var.getClass();
                        }
                        qv0Var2.a(jxbVar);
                        break;
                }
            }
        });
        final byte b32 = 2;
        if (this.r == this.s) {
        }
        y3e y3eVar3 = new y3e();
        j3 = j2;
        y3eVar3.channel = getMessagesController().j1(j3);
        y3eVar3.for_profile = z;
        dncVar = O0.profile_color;
        if (dncVar == null) {
        }
        i = this.s;
        if (i < 0) {
        }
        j4 = this.x;
        if (j4 == 0) {
        }
        final byte b42 = 1;
        iArr[0] = iArr[0] + 1;
        getConnectionsManager().sendRequest(y3eVar3, new RequestDelegate(this) { // from class: wh1
            public final /* synthetic */ ti1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                byte b52 = b42;
                qv0 qv0Var2 = qv0Var;
                ti1 ti1Var = this.b;
                switch (b52) {
                    case 0:
                        if (tLObject instanceof g8d) {
                            ti1Var.getMessagesController().d4((g8d) tLObject, false);
                        } else {
                            ti1Var.getClass();
                        }
                        qv0Var2.a(jxbVar);
                        break;
                    case 1:
                        if (tLObject instanceof g8d) {
                            ti1Var.getMessagesController().d4((g8d) tLObject, false);
                        } else {
                            ti1Var.getClass();
                        }
                        qv0Var2.a(jxbVar);
                        break;
                    case 2:
                        if (tLObject instanceof g8d) {
                            ti1Var.getMessagesController().d4((g8d) tLObject, false);
                        } else {
                            ti1Var.getClass();
                        }
                        qv0Var2.a(jxbVar);
                        break;
                    default:
                        if (tLObject instanceof g8d) {
                            ti1Var.getMessagesController().d4((g8d) tLObject, false);
                        } else {
                            ti1Var.getClass();
                        }
                        qv0Var2.a(jxbVar);
                        break;
                }
            }
        });
        if (gf2.t(this.I, this.J)) {
        }
        if (!nth.a(this.y, this.H)) {
        }
        if (iArr[0] != 0) {
        }
    }

    public void J0() {
        rb9 rb9Var = new rb9(getParentActivity(), this.resourceProvider);
        this.Q = rb9Var;
        rb9Var.setSections(false);
    }

    public final View K0(int i) {
        for (int i2 = 0; i2 < this.Q.getChildCount(); i2++) {
            View childAt = this.Q.getChildAt(i2);
            this.Q.getClass();
            if (RecyclerView.U(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    public int L0() {
        return getMessagesController().r4.y2.f();
    }

    public int M0() {
        return 0;
    }

    public int N0() {
        return 0;
    }

    public final TLRPC.Document O0(rzc rzcVar) {
        if (rzcVar != null && rzcVar.thumb_document_id == 0) {
            dpd b0 = getMediaDataController().b0(rzcVar);
            if (!b0.documents.isEmpty()) {
                return b0.documents.get(0);
            }
        }
        return null;
    }

    public final long P0(rzc rzcVar) {
        if (rzcVar == null) {
            return 0L;
        }
        long j = rzcVar.thumb_document_id;
        if (j == 0) {
            dpd b0 = getMediaDataController().b0(rzcVar);
            if (!b0.documents.isEmpty()) {
                return b0.documents.get(0).id;
            }
        }
        return j;
    }

    public int Q0() {
        return 2131752343;
    }

    public int R0() {
        return getMessagesController().r4.p2.f();
    }

    public int S0() {
        return 2131752344;
    }

    public int T0() {
        return 0;
    }

    public int U0() {
        return 3;
    }

    public int V0() {
        return getMessagesController().r4.o2.f();
    }

    public int W0() {
        return 2131752249;
    }

    public int X0() {
        return 0;
    }

    public int Y0() {
        return 0;
    }

    public int Z0() {
        return 2131752187;
    }

    public int a1() {
        return getMessagesController().r4.x2.f();
    }

    public int b1() {
        return 2131752188;
    }

    public final boolean c1() {
        return (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && nth.a(this.y, this.H) && gf2.t(this.I, this.J)) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        t7 c;
        gg7 messagesController = getMessagesController();
        long j = -this.a;
        iqb O0 = messagesController.O0(Long.valueOf(j));
        if (O0 != null) {
            int F = gd2.F(O0);
            this.f = F;
            this.e = F;
            long G = gd2.G(O0);
            this.n = G;
            this.h = G;
            int I = gd2.I(O0);
            this.s = I;
            this.r = I;
            long J = gd2.J(O0);
            this.x = J;
            this.w = J;
            rwb rwbVar = O0.emoji_status;
            this.H = rwbVar;
            this.y = rwbVar;
        }
        lqb P0 = getMessagesController().P0(j);
        if (P0 != null) {
            ibd ibdVar = P0.wallpaper;
            this.J = ibdVar;
            this.I = ibdVar;
            String h = gf2.h(ibdVar);
            if (h != null && h.length() == 0) {
                this.K = this.I;
            }
        }
        u8 u8Var = new u8(this, (byte) 22);
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            poaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setTitle(rf6.M0(2131752360, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(u8Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setTitle(rf6.M0(2131752360, null));
            this.actionBar.setActionBarMenuOnItemClick(u8Var);
        }
        a79 a79Var = new a79(R.raw.sun_outline, pm.M(28.0f), pm.M(28.0f), true, null);
        this.O = a79Var;
        a79Var.h = true;
        if (this.N) {
            a79Var.I(35);
            this.O.L(36);
        } else {
            a79Var.L(0);
            this.O.I(0);
        }
        this.O.d0 = true;
        int u0 = ave.u0(ave.D9, this.resourceProvider);
        this.O.M(u0, "Sunny");
        this.O.M(u0, "Path 6");
        this.O.M(u0, "Path");
        this.O.M(u0, "Path 5");
        poa poaVar2 = this.simpleActionBar;
        if (poaVar2 != null) {
            voa E = poaVar2.E();
            a79 a79Var2 = this.O;
            E.getClass();
            c = E.b(1, 0, null, a79Var2, pm.M(48.0f), null);
        } else {
            c = this.actionBar.y().c(1, this.O);
        }
        this.P = c;
        FrameLayout frameLayout = new FrameLayout(context);
        r1();
        J0();
        if (this.d) {
            this.Q.setBackgroundColor(getThemedColor(ave.U6));
        } else {
            setHasOwnBackground(true);
            this.Q.setSectionsDrawBackground(true);
        }
        rb9 rb9Var = this.Q;
        hi1 hi1Var = new hi1(this);
        this.R = hi1Var;
        rb9Var.setAdapter(hi1Var);
        new va5(3);
        this.Q.setLayoutManager(new l86());
        frameLayout.addView(this.Q, g2i.d(-1, -1.0f, ws7.D1, 0.0f, 0.0f, 0.0f, this.d ? 68.0f : 0.0f));
        this.Q.setOnItemClickListener(new k0(this, P0, (byte) 5));
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        this.Q.setItemAnimator(ad3Var);
        k61 k61Var = new k61(this.resourceProvider, context, true);
        k61Var.setRoundRadius(24);
        this.T = k61Var;
        k61Var.i(rf6.M0(2131754171, null), false, true);
        this.T.setOnClickListener(new d81(this, (byte) 9));
        m1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        if (this.d) {
            bwe.h(ave.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.S));
        }
        this.S.addView(this.T, g2i.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.S, g2i.e(-1, 68, 80));
        setBulletinDelegate(new pz(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public boolean d1() {
        return false;
    }

    @Override // ss7
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.v3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                l1((osd) objArr[0]);
                return;
            }
            return;
        }
        if (i == ws7.Y2) {
            byte b = 1;
            if (((Boolean) objArr[1]).booleanValue()) {
                return;
            }
            getMessagesController().I0().j(j, new xh1(this, b));
            return;
        }
        if (i == ws7.A1 && j == ((Long) objArr[0]).longValue()) {
            fo5 fo5Var = this.parentLayout;
            if (fo5Var == null || fo5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e1(lqb lqbVar, View view, int i) {
        long j;
        long f;
        boolean z = view instanceof ii1;
        long j2 = this.a;
        if (!z) {
            if (i == this.i0) {
                this.s = -1;
                this.x = 0L;
                if (this.H instanceof twb) {
                    this.H = null;
                }
                q1();
                m1(true);
                r1();
                o1(true);
                return;
            }
            if (i == this.b0) {
                Activity parentActivity = getParentActivity();
                wue wueVar = this.resourceProvider;
                xh1 xh1Var = new xh1(this, (byte) 2);
                jt2 jt2Var = new jt2((Object) this, (byte) 18);
                osd osdVar = this.c;
                int i2 = we2.e2;
                s12 s12Var = new s12(parentActivity, this, false, false, false, wueVar);
                s12Var.Y0(rf6.M0(2131752062, null));
                re2 re2Var = new re2();
                re2Var.b = s12Var;
                re2Var.c = osdVar;
                re2Var.d = wueVar;
                re2Var.e = jt2Var;
                re2Var.a = j2;
                re2Var.f = xh1Var;
                re2Var.h = this;
                s12Var.g3 = re2Var;
                s12Var.X0(1, false);
                s12Var.u0();
                s12Var.s1.getClass();
                ChatAttachAlertPhotoLayout.C0();
                s12Var.show();
                return;
            }
            return;
        }
        if (i == this.n0) {
            if (lqbVar != null) {
                ch5 ch5Var = new ch5(-j2);
                ch5Var.q0(lqbVar);
                presentFragment(ch5Var);
                return;
            }
            return;
        }
        if (i == this.Y) {
            f = this.n;
        } else if (i == this.g0) {
            f = this.x;
        } else {
            if (i != this.j0) {
                j = 0;
                if (i != this.l0) {
                    int T0 = T0();
                    osd osdVar2 = this.c;
                    if (osdVar2 != null && osdVar2.level < T0) {
                        i1(29);
                        return;
                    }
                    ch5 ch5Var2 = new ch5(-j2, 0);
                    ch5Var2.q0(lqbVar);
                    presentFragment(ch5Var2);
                    return;
                }
                ii1 ii1Var = (ii1) view;
                boolean z2 = i == this.j0;
                ai1 ai1Var = new ai1(this, i, view);
                int u0 = this.H instanceof twb ? ave.u0(ave.p6, this.resourceProvider) : ii1Var.f;
                if (this.U == null) {
                    cn cnVar = ii1Var.c;
                    h5a[] h5aVarArr = new h5a[1];
                    boolean z3 = ((float) (ii1Var.getHeight() + ii1Var.getTop())) > ((float) this.Q.getMeasuredHeight()) / 2.0f;
                    float M = pm.M(330.0f);
                    Point point = pm.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(pm.M(324.0f), point.x * 0.95f);
                    Drawable[] drawableArr = cnVar.f;
                    Drawable drawable = drawableArr[1];
                    if (drawable != null) {
                        if (drawable instanceof en) {
                            ((en) drawable).n(cnVar);
                        }
                        drawableArr[1] = null;
                    }
                    cnVar.f();
                    ii1Var.f();
                    Rect rect = pm.Q;
                    rect.set(cnVar.getBounds());
                    int M2 = z3 ? (pm.M(12.0f) + (-rect.centerY())) - min : (-(ii1Var.getHeight() - rect.centerY())) - pm.M(16.0f);
                    ci1 ci1Var = new ci1(this, this, getParentActivity(), Integer.valueOf(rect.centerX() - (point.x - min2)), z2 ? z3 ? 10 : 9 : z3 ? 5 : 7, getResourceProvider(), z3 ? 24 : 16, u0, ai1Var, h5aVarArr);
                    ci1Var.k1 = true;
                    ci1Var.setSelected(j == 0 ? null : Long.valueOf(j));
                    ci1Var.setSaveState(3);
                    ci1Var.x(cnVar, ii1Var);
                    di1 di1Var = new di1(this, ci1Var);
                    this.U = di1Var;
                    h5aVarArr[0] = di1Var;
                    di1Var.showAsDropDown(ii1Var, 0, M2, 53);
                    h5aVarArr[0].a();
                    return;
                }
                return;
            }
            rwb rwbVar = this.H;
            f = rwbVar instanceof twb ? ((twb) rwbVar).collectible_id : nth.f(rwbVar);
        }
        j = f;
        if (i != this.l0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f1(vh1 vh1Var) {
        int i;
        int i2;
        if (this.e != this.f) {
            a01 a01Var = getMessagesController().K3;
            wf7 g = a01Var == null ? null : a01Var.g(this.f);
            if (g != null && g.l(this.d) > this.b) {
                i = g.l(this.d);
                if (this.r != this.s) {
                    a01 a01Var2 = getMessagesController().L3;
                    wf7 g2 = a01Var2 != null ? a01Var2.g(this.s) : null;
                    if (g2 != null && g2.l(this.d) > this.b) {
                        i = g2.l(this.d);
                        i2 = 24;
                        int i3 = i;
                        if (this.h != this.n && getMessagesController().r4.n2.f() > this.b) {
                            i2 = 27;
                        }
                        if (this.w != this.x && V0() > this.b) {
                            i2 = 28;
                        }
                        byte b = 26;
                        if (!nth.a(this.y, this.H) && R0() > this.b) {
                            i2 = !(this.H instanceof twb) ? 26 : 25;
                        }
                        if (!gf2.t(this.I, this.J)) {
                            i2 = !TextUtils.isEmpty(gf2.h(this.J)) ? 22 : 23;
                        }
                        int i4 = i2;
                        if (getParentActivity() == null || getParentActivity() == null) {
                            return;
                        }
                        bi1 bi1Var = new bi1(this, getParentActivity(), i4, this.currentAccount, getResourceProvider(), i3);
                        bi1Var.n1(vh1Var);
                        bi1Var.m1(this.c, true);
                        long j = this.a;
                        bi1Var.o1(j);
                        iqb O0 = getMessagesController().O0(Long.valueOf(-j));
                        if (O0 != null) {
                            bi1Var.K2 = new p11(this, O0, b);
                        }
                        showDialog(bi1Var);
                        this.T.setLoading(false);
                        return;
                    }
                }
                i2 = 20;
                int i32 = i;
                if (this.h != this.n) {
                    i2 = 27;
                }
                if (this.w != this.x) {
                    i2 = 28;
                }
                byte b2 = 26;
                if (!nth.a(this.y, this.H)) {
                    if (!(this.H instanceof twb)) {
                    }
                }
                if (!gf2.t(this.I, this.J)) {
                }
                int i42 = i2;
                if (getParentActivity() == null) {
                    return;
                } else {
                    return;
                }
            }
        }
        i = 0;
        if (this.r != this.s) {
        }
        i2 = 20;
        int i322 = i;
        if (this.h != this.n) {
        }
        if (this.w != this.x) {
        }
        byte b22 = 26;
        if (!nth.a(this.y, this.H)) {
        }
        if (!gf2.t(this.I, this.J)) {
        }
        int i422 = i2;
        if (getParentActivity() == null) {
        }
    }

    public final void g1() {
        wue wueVar = this.resourceProvider;
        if (wueVar instanceof si1) {
            ti1 ti1Var = ((si1) wueVar).a;
            ti1Var.N = !ti1Var.N;
            ti1Var.s1();
            ti1Var.o1(false);
        } else {
            this.N = !this.N;
            s1();
        }
        j1(this.N, true);
        o1(false);
        ave.wm++;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        if (this.d) {
            return null;
        }
        return this.Q;
    }

    public final int h1() {
        int i = 0;
        if (this.e != this.f) {
            a01 a01Var = getMessagesController().K3;
            wf7 g = a01Var == null ? null : a01Var.g(this.f);
            if (g != null) {
                i = Math.max(0, g.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().r4.n2.f());
        }
        if (this.r != this.s) {
            a01 a01Var2 = getMessagesController().L3;
            wf7 g2 = a01Var2 != null ? a01Var2.g(this.s) : null;
            if (g2 != null) {
                i = Math.max(i, g2.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, V0());
        }
        if (!nth.a(this.y, this.H)) {
            i = Math.max(i, R0());
        }
        return !gf2.t(this.I, this.J) ? Math.max(i, a1()) : i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return !this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !c1() || this.b < h1();
    }

    public final void j1(boolean z, boolean z2) {
        if (this.t0 != z) {
            this.t0 = z;
            if (z2) {
                a79 a79Var = this.O;
                a79Var.L(z ? a79Var.e[0] : 0);
                a79 a79Var2 = this.O;
                if (a79Var2 != null) {
                    a79Var2.start();
                    return;
                }
                return;
            }
            int i = z ? this.O.e[0] - 1 : 0;
            this.O.J(i, false, true);
            this.O.L(i);
            t7 t7Var = this.P;
            if (t7Var != null) {
                t7Var.invalidate();
            }
        }
    }

    public final void k1() {
        if (getVisibleDialog() != null) {
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = rf6.M0(2131752359, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131752358, null);
        alertDialog$Builder.g(rf6.M0(2131751292, null), new te(this) { // from class: zh1
            public final /* synthetic */ ti1 b;

            {
                this.b = this;
            }

            @Override // te
            public final void q(bf bfVar2, int i) {
                byte b2 = b;
                ti1 ti1Var = this.b;
                switch (b2) {
                    case 0:
                        ti1Var.finishFragment();
                        break;
                    default:
                        ti1Var.I0();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.j(rf6.M0(2131754169, null), new te(this) { // from class: zh1
            public final /* synthetic */ ti1 b;

            {
                this.b = this;
            }

            @Override // te
            public final void q(bf bfVar2, int i) {
                byte b22 = b2;
                ti1 ti1Var = this.b;
                switch (b22) {
                    case 0:
                        ti1Var.finishFragment();
                        break;
                    default:
                        ti1Var.I0();
                        break;
                }
            }
        });
        showDialog(bfVar);
        bwe.X((TextView) bfVar.d(-2), ave.k7, getResourceProvider());
    }

    public final void l1(osd osdVar) {
        if (osdVar != null) {
            iqb O0 = getMessagesController().O0(Long.valueOf(-this.a));
            this.c = osdVar;
            int i = osdVar.level;
            this.b = i;
            if (O0 != null) {
                O0.level = i;
            }
            hi1 hi1Var = this.R;
            if (hi1Var != null) {
                hi1Var.f();
            }
            m1(true);
        }
    }

    public void m1(boolean z) {
        if (this.T == null || this.c == null) {
            return;
        }
        int h1 = h1();
        if (this.b >= h1) {
            this.T.g(null, z);
            return;
        }
        if (this.M == null) {
            this.M = new SpannableStringBuilder("l");
            fn2 fn2Var = new fn2(R.drawable.mini_switch_lock, 0);
            fn2Var.n = 1;
            this.M.setSpan(fn2Var, 0, 1, 33);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.M).append((CharSequence) rf6.G(h1, "BoostLevelRequired", new Object[0]));
        this.T.g(spannableStringBuilder, z);
    }

    public void o1(boolean z) {
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            poaVar.updateColors();
        } else {
            this.actionBar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(ave.u8) : -1);
            this.actionBar.L((!this.d || this.s == -1) ? getThemedColor(ave.p8) : -1, false);
            this.actionBar.K(getThemedColor(ave.n8), false);
        }
        if (z) {
            return;
        }
        this.R.f();
        pm.e0(this.Q, new un0(this));
        if (this.d) {
            this.S.setBackgroundColor(getThemedColor(ave.U6));
        }
        this.T.updateColors();
        setNavigationBarColor(getNavigationBarColor());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.b < h1() || !c1()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        k1();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onFragmentCreate() {
        getMediaDataController().b1();
        getNotificationCenter().b(this, ws7.Y2);
        getNotificationCenter().b(this, ws7.v3);
        getNotificationCenter().b(this, ws7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.Y2);
        getNotificationCenter().n(this, ws7.v3);
        getNotificationCenter().n(this, ws7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.d || this.S == null) {
            return;
        }
        int M = pm.M(68.0f) + i4;
        ViewGroup.LayoutParams layoutParams = this.S.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.S.setLayoutParams(layoutParams);
        }
        if (this.S.getPaddingLeft() != i || this.S.getPaddingRight() != i3 || this.S.getPaddingBottom() != i4) {
            this.S.setPadding(i, 0, i3, i4);
        }
        xh0.i(this.Q, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), pm.M(68.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            H0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ut5 ut5Var = this.mSystemInsets;
        onInsets(ut5Var.a, ut5Var.b, ut5Var.c, ut5Var.d);
    }

    public final void p1(boolean z) {
        z77 messageObject;
        View K0 = K0(this.W);
        View K02 = K0(this.X ? 1 : 0);
        View K03 = K0(this.Y);
        View K04 = K0(this.a0);
        if (K0 instanceof pxe) {
            pxe pxeVar = (pxe) K0;
            hc2[] cells = pxeVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                hc2 hc2Var = cells[i];
                if (hc2Var != null && (messageObject = hc2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = ur8.e(this.L, this.currentAccount, this.J, this.N);
            this.L = e;
            pxeVar.setOverrideBackground(e);
        }
        if (K02 instanceof r98) {
            ((r98) K02).a(this.f, z);
        } else if (K02 instanceof li1) {
            ((li1) K02).a(this.f, z);
        }
        if (K03 instanceof ii1) {
            ii1 ii1Var = (ii1) K03;
            ii1Var.a(this.currentAccount, this.f, true);
            ii1Var.c(this.n, false, z);
        }
        if (K04 instanceof ri1) {
            ri1 ri1Var = (ri1) K04;
            String h = gf2.h(this.J);
            if (h == null && this.J == null && this.K != null) {
                h = "❌";
            }
            ri1Var.a(h, z);
            ri1Var.setGalleryWallpaper(this.K);
        }
    }

    public final void q1() {
        rzc rzcVar;
        rzc rzcVar2;
        View K0 = K0(this.d0);
        View K02 = K0(this.f0);
        View K03 = K0(this.g0);
        View K04 = K0(this.j0);
        View K05 = K0(this.l0);
        View K06 = K0(this.n0);
        if (K0 instanceof ni1) {
            rwb rwbVar = this.H;
            if (rwbVar instanceof twb) {
                ni1 ni1Var = (ni1) K0;
                mi1 mi1Var = ni1Var.b;
                wf7 a = wf7.a(rwbVar);
                mi1Var.c(a, true);
                ni1Var.a.c(a, true);
                mi1Var.d(((twb) this.H).pattern_document_id, true, true);
            } else {
                ni1 ni1Var2 = (ni1) K0;
                mi1 mi1Var2 = ni1Var2.b;
                int i = this.s;
                mi1Var2.b(i, true);
                ni1Var2.a.b(ni1Var2.h.currentAccount, i, true);
                mi1Var2.d(this.x, false, true);
            }
            ni1 ni1Var3 = (ni1) K0;
            mi1 mi1Var3 = ni1Var3.b;
            mi1Var3.e(nth.f(this.H), false, true);
            mi1Var3.a(this.f);
            ni1Var3.updateColors();
        }
        if (K02 instanceof r98) {
            ((r98) K02).a(this.s, true);
        } else if (K02 instanceof li1) {
            ((li1) K02).a(this.f, true);
        }
        if (K03 instanceof ii1) {
            ii1 ii1Var = (ii1) K03;
            ii1Var.a(this.currentAccount, this.s, false);
            ii1Var.c(this.x, false, true);
        }
        if (K04 instanceof ii1) {
            rwb rwbVar2 = this.H;
            if (rwbVar2 instanceof twb) {
                ((ii1) K04).b(wf7.a(rwbVar2));
            } else {
                ((ii1) K04).a(this.currentAccount, this.s, false);
            }
            ((ii1) K04).c(nth.f(this.H), nth.A(this.H), true);
        }
        boolean z = K05 instanceof ii1;
        long j = this.a;
        if (z) {
            ii1 ii1Var2 = (ii1) K05;
            ii1Var2.a(this.currentAccount, this.s, false);
            lqb P0 = getMessagesController().P0(-j);
            if (P0 == null || (rzcVar2 = P0.emojiset) == null) {
                ii1Var2.c(0L, false, false);
            } else {
                ii1Var2.c(P0(rzcVar2), false, false);
            }
        }
        if (K06 instanceof ii1) {
            lqb P02 = getMessagesController().P0(-j);
            if (P02 == null || (rzcVar = P02.stickerset) == null) {
                ((ii1) K06).c(0L, false, false);
            } else {
                ((ii1) K06).d(O0(rzcVar));
            }
        }
        r1();
    }

    public void r1() {
        hi1 hi1Var;
        hi1 hi1Var2;
        this.W = 0;
        this.X = true;
        this.Y = 2;
        this.Z = 3;
        this.a0 = 4;
        this.b0 = 5;
        this.c0 = 6;
        this.d0 = 7;
        this.f0 = 8;
        this.V = 10;
        this.g0 = 9;
        if (this.x != 0 || this.s >= 0 || (this.H instanceof twb)) {
            boolean z = this.i0 >= 0;
            this.V = 11;
            this.i0 = 10;
            if (!z && (hi1Var = this.R) != null) {
                hi1Var.i(10);
                this.R.g(this.g0);
            }
        } else {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (hi1Var2 = this.R) != null) {
                hi1Var2.s(i);
                this.R.g(this.g0);
            }
        }
        int i2 = this.V;
        this.h0 = i2;
        this.j0 = i2 + 1;
        this.V = i2 + 3;
        this.k0 = i2 + 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0 A[LOOP:1: B:32:0x009a->B:34:0x00a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s1() {
        SparseIntArray T0;
        int[] iArr;
        int i;
        yue i2;
        View K0;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (ave.Q0(string) == null || ave.Q0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (ave.Q0(string2) == null || !ave.Q0(string2).o()) {
            string2 = "Dark Blue";
        }
        zue zueVar = ave.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (zueVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            zue Q0 = !this.N ? ave.Q0(str2) : ave.Q0(str);
            this.v0.clear();
            String[] strArr = new String[1];
            String str3 = Q0.d;
            T0 = str3 == null ? ave.T0(null, str3, strArr) : ave.T0(new File(Q0.b), null, strArr);
            iArr = ave.Zl;
            if (iArr != null) {
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    this.v0.put(i3, iArr[i3]);
                }
            }
            for (i = 0; i < T0.size(); i++) {
                this.v0.put(T0.keyAt(i), T0.valueAt(i));
            }
            i2 = Q0.i(false);
            if (i2 != null) {
                i2.d(T0, this.v0);
            }
            this.C0.setColor(ave.u0(ave.X6, this.resourceProvider));
            this.L = ur8.e(this.L, this.currentAccount, this.J, this.N);
            K0 = K0(this.W);
            if (K0 instanceof pxe) {
                return;
            }
            ((pxe) K0).setOverrideBackground(this.L);
            return;
        }
        str = string;
        if (!this.N) {
        }
        this.v0.clear();
        String[] strArr2 = new String[1];
        String str32 = Q0.d;
        if (str32 == null) {
        }
        iArr = ave.Zl;
        if (iArr != null) {
        }
        while (i < T0.size()) {
        }
        i2 = Q0.i(false);
        if (i2 != null) {
        }
        this.C0.setColor(ave.u0(ave.X6, this.resourceProvider));
        this.L = ur8.e(this.L, this.currentAccount, this.J, this.N);
        K0 = K0(this.W);
        if (K0 instanceof pxe) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(wue wueVar) {
        this.u0 = wueVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public void i1(int i) {
    }
}

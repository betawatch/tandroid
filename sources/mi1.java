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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class mi1 extends e implements fq7 {
    public final Drawable A0;
    public final Drawable B0;
    public final Paint C0;
    public xtb H;
    public mbd I;
    public mbd J;
    public mbd K;
    public Drawable L;
    public SpannableStringBuilder M;
    public boolean N;
    public n39 O;
    public t7 P;
    public a89 Q;
    public xc R;
    public FrameLayout S;
    public e61 T;
    public xh1 U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public int b0;
    public usd c;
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
    public yh1 q0;
    public int r;
    public float r0;
    public int s;
    public ValueAnimator s0;
    public boolean t0;
    public ave u0;
    public final SparseIntArray v0;
    public long w;
    public final q47 w0;
    public long x;
    public final q47 x0;
    public xtb y;
    public final q47 y0;
    public final q47 z0;

    public mi1(long j) {
        super(null);
        boolean o = eve.I.o();
        this.N = o;
        this.V = 0;
        this.t0 = o;
        this.v0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.C0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(eve.u0(eve.X6, this.resourceProvider));
        this.A0 = a.b.getDrawable(R.drawable.msg_check_s).mutate();
        this.B0 = a.b.getDrawable(R.drawable.msg_halfcheck).mutate();
        this.a = j;
        jlb O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            this.b = O0.level;
        }
        rd7.w1(this.currentAccount).I0().B(j, new x0(this, O0, (byte) 16));
        this.resourceProvider = new li1(this);
        this.w0 = new q47(0, false, false, this.resourceProvider);
        this.x0 = new q47(0, false, true, this.resourceProvider);
        this.y0 = new q47(0, true, false, this.resourceProvider);
        this.z0 = new q47(0, true, true, this.resourceProvider);
    }

    public static void n1(View view) {
        if (view instanceof bi1) {
            ((bi1) view).updateColors();
            return;
        }
        if (view instanceof wre) {
            ((wre) view).updateColors();
        } else if (view instanceof ei1) {
            ((ei1) view).updateColors();
        } else if (view instanceof ki1) {
            ((ki1) view).updateColors();
        }
    }

    public final void G0() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        aVar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(eve.u8) : -1);
        this.actionBar.M((!this.d || this.s == -1) ? getThemedColor(eve.p8) : -1, false);
    }

    public void H0() {
        G0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(eve.m8));
        }
        a89 a89Var = this.Q;
        if (a89Var != null && this.d) {
            a89Var.setBackgroundColor(getThemedColor(eve.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(eve.U6));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0135  */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0() {
        int[] iArr;
        long j;
        byte b;
        boolean z;
        amc amcVar;
        int i;
        int i2;
        long j2;
        long j3;
        ?? r6;
        if (this.c == null || this.T.U) {
            return;
        }
        int i3 = this.b;
        int h1 = h1();
        long j4 = this.a;
        final byte b2 = 0;
        if (i3 < h1) {
            this.T.setLoading(true);
            getMessagesController().I0().W(j4, this.c, new rh1(this, b2));
            return;
        }
        int[] iArr2 = {0};
        final mv0 mv0Var = new mv0((Object) this, (Object) new boolean[]{false}, (Object) new int[]{0}, (Object) iArr2, (byte) 2);
        long j5 = -j4;
        jlb O0 = getMessagesController().O0(Long.valueOf(j5));
        if (O0 == null) {
            xc4.d("channel is null in ChannelColorAcitivity");
            sr2.u(null, 2131743230, d41.b0(this), R.raw.error, 36);
            return;
        }
        this.T.setLoading(true);
        if (this.e == this.f) {
            iArr = iArr2;
            j = j4;
            if (this.h == this.n) {
                z = true;
                b = 3;
                final byte b3 = 2;
                if (this.r == this.s || this.w != this.x) {
                    d4e d4eVar = new d4e();
                    d4eVar.channel = getMessagesController().j1(j5);
                    d4eVar.for_profile = z;
                    amcVar = O0.profile_color;
                    if (amcVar == null) {
                        amcVar = new cmc();
                        O0.profile_color = amcVar;
                        O0.flags2 |= 256;
                    }
                    i = this.s;
                    if (i < 0) {
                        d4eVar.flags |= 4;
                        d4eVar.color = i;
                        i2 = amcVar.flags | 1;
                        amcVar.flags = i2;
                        amcVar.color = i;
                    } else {
                        i2 = amcVar.flags & (-2);
                        amcVar.flags = i2;
                    }
                    j2 = this.x;
                    if (j2 == 0) {
                        d4eVar.flags |= 1;
                        d4eVar.background_emoji_id = j2;
                        amcVar.flags = i2 | 2;
                        amcVar.background_emoji_id = j2;
                    } else {
                        amcVar.flags = i2 & (-3);
                        amcVar.background_emoji_id = 0L;
                    }
                    final byte b4 = 1;
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(d4eVar, new RequestDelegate(this) { // from class: qh1
                        public final /* synthetic */ mi1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, bvb bvbVar) {
                            byte b5 = b4;
                            mv0 mv0Var2 = mv0Var;
                            mi1 mi1Var = this.b;
                            switch (b5) {
                                case 0:
                                    if (tLObject instanceof k8d) {
                                        mi1Var.getMessagesController().d4((k8d) tLObject, false);
                                    } else {
                                        mi1Var.getClass();
                                    }
                                    mv0Var2.a(bvbVar);
                                    break;
                                case 1:
                                    if (tLObject instanceof k8d) {
                                        mi1Var.getMessagesController().d4((k8d) tLObject, false);
                                    } else {
                                        mi1Var.getClass();
                                    }
                                    mv0Var2.a(bvbVar);
                                    break;
                                case 2:
                                    if (tLObject instanceof k8d) {
                                        mi1Var.getMessagesController().d4((k8d) tLObject, false);
                                    } else {
                                        mi1Var.getClass();
                                    }
                                    mv0Var2.a(bvbVar);
                                    break;
                                default:
                                    if (tLObject instanceof k8d) {
                                        mi1Var.getMessagesController().d4((k8d) tLObject, false);
                                    } else {
                                        mi1Var.getClass();
                                    }
                                    mv0Var2.a(bvbVar);
                                    break;
                            }
                        }
                    });
                }
                if (le2.t(this.I, this.J)) {
                    ofe ofeVar = new ofe();
                    j3 = j;
                    ofeVar.peer = getMessagesController().n1(j3);
                    mbd mbdVar = this.J;
                    if (mbdVar != null) {
                        if (TextUtils.isEmpty(le2.h(mbdVar))) {
                            mbd mbdVar2 = this.J;
                            if (mbdVar2 instanceof qbd) {
                                o6c o6cVar = new o6c();
                                mbd mbdVar3 = this.J;
                                o6cVar.id = mbdVar3.id;
                                o6cVar.access_hash = mbdVar3.access_hash;
                                ofeVar.wallpaper = o6cVar;
                            } else if (mbdVar2 instanceof rbd) {
                                p6c p6cVar = new p6c();
                                p6cVar.id = this.J.id;
                                ofeVar.wallpaper = p6cVar;
                            }
                        } else {
                            p6c p6cVar2 = new p6c();
                            ofeVar.wallpaper = p6cVar2;
                            p6cVar2.id = 0L;
                            obd obdVar = new obd();
                            ofeVar.settings = obdVar;
                            obdVar.emoticon = le2.h(this.J);
                        }
                    }
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(ofeVar, new RequestDelegate(this) { // from class: qh1
                        public final /* synthetic */ mi1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, bvb bvbVar) {
                            byte b5 = b3;
                            mv0 mv0Var2 = mv0Var;
                            mi1 mi1Var = this.b;
                            switch (b5) {
                                case 0:
                                    if (tLObject instanceof k8d) {
                                        mi1Var.getMessagesController().d4((k8d) tLObject, false);
                                    } else {
                                        mi1Var.getClass();
                                    }
                                    mv0Var2.a(bvbVar);
                                    break;
                                case 1:
                                    if (tLObject instanceof k8d) {
                                        mi1Var.getMessagesController().d4((k8d) tLObject, false);
                                    } else {
                                        mi1Var.getClass();
                                    }
                                    mv0Var2.a(bvbVar);
                                    break;
                                case 2:
                                    if (tLObject instanceof k8d) {
                                        mi1Var.getMessagesController().d4((k8d) tLObject, false);
                                    } else {
                                        mi1Var.getClass();
                                    }
                                    mv0Var2.a(bvbVar);
                                    break;
                                default:
                                    if (tLObject instanceof k8d) {
                                        mi1Var.getMessagesController().d4((k8d) tLObject, false);
                                    } else {
                                        mi1Var.getClass();
                                    }
                                    mv0Var2.a(bvbVar);
                                    break;
                            }
                        }
                    });
                    nlb P0 = getMessagesController().P0(j5);
                    le2.e(this.currentAccount).p(j3, this.J);
                    if (P0 != null) {
                        mbd mbdVar4 = this.J;
                        int i4 = P0.flags2;
                        if (mbdVar4 == null) {
                            P0.flags2 = i4 & (-129);
                            P0.wallpaper = null;
                        } else {
                            P0.flags2 = i4 | 128;
                            P0.wallpaper = mbdVar4;
                        }
                        getMessagesController().g4(P0);
                        jq7 notificationCenter = getNotificationCenter();
                        Object[] objArr = new Object[4];
                        objArr[0] = P0;
                        objArr[1] = 0;
                        Boolean bool = Boolean.FALSE;
                        objArr[2] = bool;
                        objArr[b] = bool;
                        notificationCenter.k(jq7.V, objArr);
                    }
                } else {
                    j3 = j;
                }
                if (pth.a(this.y, this.H)) {
                    e4e e4eVar = new e4e();
                    e4eVar.channel = getMessagesController().j1(j5);
                    xtb xtbVar = this.H;
                    if (xtbVar == null || (xtbVar instanceof aub)) {
                        e4eVar.emoji_status = new aub();
                        O0.emoji_status = new aub();
                        O0.flags2 &= -513;
                    } else if (xtbVar instanceof ztb) {
                        ztb ztbVar = (ztb) xtbVar;
                        cub cubVar = new cub();
                        cubVar.collectible_id = ztbVar.collectible_id;
                        cubVar.flags = ztbVar.flags;
                        cubVar.until = ztbVar.until;
                        e4eVar.emoji_status = cubVar;
                        O0.emoji_status = this.H;
                        O0.flags |= 512;
                    } else {
                        e4eVar.emoji_status = xtbVar;
                        O0.emoji_status = xtbVar;
                        O0.flags |= 512;
                    }
                    getMessagesController().C5(j3, this.H);
                    r6 = 0;
                    iArr[0] = iArr[0] + 1;
                    final byte b5 = b;
                    getConnectionsManager().sendRequest(e4eVar, new RequestDelegate(this) { // from class: qh1
                        public final /* synthetic */ mi1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, bvb bvbVar) {
                            byte b52 = b5;
                            mv0 mv0Var2 = mv0Var;
                            mi1 mi1Var = this.b;
                            switch (b52) {
                                case 0:
                                    if (tLObject instanceof k8d) {
                                        mi1Var.getMessagesController().d4((k8d) tLObject, false);
                                    } else {
                                        mi1Var.getClass();
                                    }
                                    mv0Var2.a(bvbVar);
                                    break;
                                case 1:
                                    if (tLObject instanceof k8d) {
                                        mi1Var.getMessagesController().d4((k8d) tLObject, false);
                                    } else {
                                        mi1Var.getClass();
                                    }
                                    mv0Var2.a(bvbVar);
                                    break;
                                case 2:
                                    if (tLObject instanceof k8d) {
                                        mi1Var.getMessagesController().d4((k8d) tLObject, false);
                                    } else {
                                        mi1Var.getClass();
                                    }
                                    mv0Var2.a(bvbVar);
                                    break;
                                default:
                                    if (tLObject instanceof k8d) {
                                        mi1Var.getMessagesController().d4((k8d) tLObject, false);
                                    } else {
                                        mi1Var.getClass();
                                    }
                                    mv0Var2.a(bvbVar);
                                    break;
                            }
                        }
                    });
                } else {
                    r6 = 0;
                }
                if (iArr[r6] != 0) {
                    finishFragment();
                    this.T.setLoading(r6);
                    return;
                }
                getMessagesController().f4(r6, O0);
                jq7 notificationCenter2 = getNotificationCenter();
                int i5 = rd7.A5;
                Object[] objArr2 = new Object[1];
                objArr2[r6] = Integer.valueOf(TLObject.FLAG_19);
                notificationCenter2.k(2, objArr2);
                return;
            }
        } else {
            iArr = iArr2;
            j = j4;
        }
        d4e d4eVar2 = new d4e();
        d4eVar2.channel = getMessagesController().j1(j5);
        d4eVar2.for_profile = false;
        amc amcVar2 = O0.color;
        if (amcVar2 == null) {
            amcVar2 = new cmc();
            O0.color = amcVar2;
            O0.flags2 |= 128;
        }
        int i6 = d4eVar2.flags;
        d4eVar2.flags = i6 | 4;
        int i7 = this.f;
        d4eVar2.color = i7;
        int i8 = amcVar2.flags;
        b = 3;
        int i9 = i8 | 1;
        amcVar2.flags = i9;
        amcVar2.color = i7;
        z = true;
        long j6 = this.n;
        if (j6 != 0) {
            d4eVar2.flags = i6 | 5;
            d4eVar2.background_emoji_id = j6;
            amcVar2.flags = i8 | 3;
            amcVar2.background_emoji_id = j6;
        } else {
            amcVar2.flags = i9 & (-3);
            amcVar2.background_emoji_id = 0L;
        }
        iArr[0] = iArr[0] + 1;
        getConnectionsManager().sendRequest(d4eVar2, new RequestDelegate(this) { // from class: qh1
            public final /* synthetic */ mi1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                byte b52 = b2;
                mv0 mv0Var2 = mv0Var;
                mi1 mi1Var = this.b;
                switch (b52) {
                    case 0:
                        if (tLObject instanceof k8d) {
                            mi1Var.getMessagesController().d4((k8d) tLObject, false);
                        } else {
                            mi1Var.getClass();
                        }
                        mv0Var2.a(bvbVar);
                        break;
                    case 1:
                        if (tLObject instanceof k8d) {
                            mi1Var.getMessagesController().d4((k8d) tLObject, false);
                        } else {
                            mi1Var.getClass();
                        }
                        mv0Var2.a(bvbVar);
                        break;
                    case 2:
                        if (tLObject instanceof k8d) {
                            mi1Var.getMessagesController().d4((k8d) tLObject, false);
                        } else {
                            mi1Var.getClass();
                        }
                        mv0Var2.a(bvbVar);
                        break;
                    default:
                        if (tLObject instanceof k8d) {
                            mi1Var.getMessagesController().d4((k8d) tLObject, false);
                        } else {
                            mi1Var.getClass();
                        }
                        mv0Var2.a(bvbVar);
                        break;
                }
            }
        });
        final byte b32 = 2;
        if (this.r == this.s) {
        }
        d4e d4eVar3 = new d4e();
        d4eVar3.channel = getMessagesController().j1(j5);
        d4eVar3.for_profile = z;
        amcVar = O0.profile_color;
        if (amcVar == null) {
        }
        i = this.s;
        if (i < 0) {
        }
        j2 = this.x;
        if (j2 == 0) {
        }
        final byte b42 = 1;
        iArr[0] = iArr[0] + 1;
        getConnectionsManager().sendRequest(d4eVar3, new RequestDelegate(this) { // from class: qh1
            public final /* synthetic */ mi1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                byte b52 = b42;
                mv0 mv0Var2 = mv0Var;
                mi1 mi1Var = this.b;
                switch (b52) {
                    case 0:
                        if (tLObject instanceof k8d) {
                            mi1Var.getMessagesController().d4((k8d) tLObject, false);
                        } else {
                            mi1Var.getClass();
                        }
                        mv0Var2.a(bvbVar);
                        break;
                    case 1:
                        if (tLObject instanceof k8d) {
                            mi1Var.getMessagesController().d4((k8d) tLObject, false);
                        } else {
                            mi1Var.getClass();
                        }
                        mv0Var2.a(bvbVar);
                        break;
                    case 2:
                        if (tLObject instanceof k8d) {
                            mi1Var.getMessagesController().d4((k8d) tLObject, false);
                        } else {
                            mi1Var.getClass();
                        }
                        mv0Var2.a(bvbVar);
                        break;
                    default:
                        if (tLObject instanceof k8d) {
                            mi1Var.getMessagesController().d4((k8d) tLObject, false);
                        } else {
                            mi1Var.getClass();
                        }
                        mv0Var2.a(bvbVar);
                        break;
                }
            }
        });
        if (le2.t(this.I, this.J)) {
        }
        if (pth.a(this.y, this.H)) {
        }
        if (iArr[r6] != 0) {
        }
    }

    public void J0() {
        a89 a89Var = new a89(getParentActivity(), this.resourceProvider);
        this.Q = a89Var;
        a89Var.setSections(false);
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

    public final dsb O0(uzc uzcVar) {
        if (uzcVar != null && uzcVar.thumb_document_id == 0) {
            jpd b0 = getMediaDataController().b0(uzcVar);
            if (!b0.documents.isEmpty()) {
                return b0.documents.get(0);
            }
        }
        return null;
    }

    public final long P0(uzc uzcVar) {
        if (uzcVar == null) {
            return 0L;
        }
        long j = uzcVar.thumb_document_id;
        if (j == 0) {
            jpd b0 = getMediaDataController().b0(uzcVar);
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
        return (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && pth.a(this.y, this.H) && le2.t(this.I, this.J)) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        t7 c;
        rd7 messagesController = getMessagesController();
        long j = -this.a;
        jlb O0 = messagesController.O0(Long.valueOf(j));
        if (O0 != null) {
            int F = lc2.F(O0);
            this.f = F;
            this.e = F;
            long G = lc2.G(O0);
            this.n = G;
            this.h = G;
            int I = lc2.I(O0);
            this.s = I;
            this.r = I;
            long J = lc2.J(O0);
            this.x = J;
            this.w = J;
            xtb xtbVar = O0.emoji_status;
            this.H = xtbVar;
            this.y = xtbVar;
        }
        nlb P0 = getMessagesController().P0(j);
        if (P0 != null) {
            mbd mbdVar = P0.wallpaper;
            this.J = mbdVar;
            this.I = mbdVar;
            String h = le2.h(mbdVar);
            if (h != null && h.length() == 0) {
                this.K = this.I;
            }
        }
        u8 u8Var = new u8(this, (byte) 22);
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null) {
            sjaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setTitle(md6.M0(2131752360, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(u8Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setTitle(md6.M0(2131752360, null));
            this.actionBar.setActionBarMenuOnItemClick(u8Var);
        }
        n39 n39Var = new n39(R.raw.sun_outline, pm.M(28.0f), pm.M(28.0f), true, null);
        this.O = n39Var;
        n39Var.h = true;
        if (this.N) {
            n39Var.I(35);
            this.O.L(36);
        } else {
            n39Var.L(0);
            this.O.I(0);
        }
        this.O.d0 = true;
        int u0 = eve.u0(eve.D9, this.resourceProvider);
        this.O.M(u0, "Sunny");
        this.O.M(u0, "Path 6");
        this.O.M(u0, "Path");
        this.O.M(u0, "Path 5");
        sja sjaVar2 = this.simpleActionBar;
        if (sjaVar2 != null) {
            yja E = sjaVar2.E();
            n39 n39Var2 = this.O;
            E.getClass();
            c = E.b(1, 0, null, n39Var2, pm.M(48.0f), null);
        } else {
            c = this.actionBar.y().c(1, this.O);
        }
        this.P = c;
        FrameLayout frameLayout = new FrameLayout(context);
        r1();
        J0();
        if (this.d) {
            this.Q.setBackgroundColor(getThemedColor(eve.U6));
        } else {
            setHasOwnBackground(true);
            this.Q.setSectionsDrawBackground(true);
        }
        a89 a89Var = this.Q;
        xc xcVar = new xc(this, (byte) 3);
        this.R = xcVar;
        a89Var.setAdapter(xcVar);
        new z85(3);
        this.Q.setLayoutManager(new h66());
        frameLayout.addView(this.Q, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 0.0f, 0.0f, this.d ? 68.0f : 0.0f));
        this.Q.setOnItemClickListener(new k0(this, P0, (byte) 5));
        wb3 wb3Var = new wb3();
        wb3Var.n(350L);
        wb3Var.o(q33.h);
        wb3Var.C = false;
        wb3Var.m = false;
        this.Q.setItemAnimator(wb3Var);
        e61 e61Var = new e61(this.resourceProvider, context, true);
        e61Var.setRoundRadius(24);
        this.T = e61Var;
        e61Var.i(md6.M0(2131754171, null), false, true);
        this.T.setOnClickListener(new x71(this, (byte) 9));
        m1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        if (this.d) {
            fwe.h(eve.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.S));
        }
        this.S.addView(this.T, f2i.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.S, f2i.e(-1, 68, 80));
        setBulletinDelegate(new oz(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public boolean d1() {
        return false;
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.v3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                l1((usd) objArr[0]);
                return;
            }
            return;
        }
        if (i == jq7.Y2) {
            byte b = 1;
            if (((Boolean) objArr[1]).booleanValue()) {
                return;
            }
            getMessagesController().I0().B(j, new rh1(this, b));
            return;
        }
        if (i == jq7.A1 && j == ((Long) objArr[0]).longValue()) {
            hm5 hm5Var = this.parentLayout;
            if (hm5Var == null || hm5Var.getLastFragment() != this) {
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
    public final void e1(nlb nlbVar, View view, int i) {
        long j;
        long f;
        boolean z = view instanceof bi1;
        long j2 = this.a;
        if (!z) {
            if (i == this.i0) {
                this.s = -1;
                this.x = 0L;
                if (this.H instanceof ztb) {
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
                ave aveVar = this.resourceProvider;
                rh1 rh1Var = new rh1(this, (byte) 2);
                pk6 pk6Var = new pk6(this, (byte) 15);
                usd usdVar = this.c;
                int i2 = be2.e2;
                f12 f12Var = new f12(parentActivity, this, false, false, false, aveVar);
                f12Var.Y0(md6.M0(2131752062, null));
                wd2 wd2Var = new wd2();
                wd2Var.b = f12Var;
                wd2Var.c = usdVar;
                wd2Var.d = aveVar;
                wd2Var.e = pk6Var;
                wd2Var.a = j2;
                wd2Var.f = rh1Var;
                wd2Var.h = this;
                f12Var.g3 = wd2Var;
                f12Var.X0(1, false);
                f12Var.v0();
                f12Var.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                f12Var.show();
                return;
            }
            return;
        }
        if (i == this.n0) {
            if (nlbVar != null) {
                gf5 gf5Var = new gf5(-j2);
                gf5Var.r0(nlbVar);
                presentFragment(gf5Var);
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
                    usd usdVar2 = this.c;
                    if (usdVar2 != null && usdVar2.level < T0) {
                        i1(29);
                        return;
                    }
                    gf5 gf5Var2 = new gf5(-j2, 0);
                    gf5Var2.r0(nlbVar);
                    presentFragment(gf5Var2);
                    return;
                }
                bi1 bi1Var = (bi1) view;
                boolean z2 = i == this.j0;
                uh1 uh1Var = new uh1(this, i, view);
                int u0 = this.H instanceof ztb ? eve.u0(eve.p6, this.resourceProvider) : bi1Var.f;
                if (this.U == null) {
                    cn cnVar = bi1Var.c;
                    u0a[] u0aVarArr = new u0a[1];
                    boolean z3 = ((float) (bi1Var.getHeight() + bi1Var.getTop())) > ((float) this.Q.getMeasuredHeight()) / 2.0f;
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
                    bi1Var.f();
                    Rect rect = pm.Q;
                    rect.set(cnVar.getBounds());
                    int M2 = z3 ? (pm.M(12.0f) + (-rect.centerY())) - min : (-(bi1Var.getHeight() - rect.centerY())) - pm.M(16.0f);
                    wh1 wh1Var = new wh1(this, this, getParentActivity(), Integer.valueOf(rect.centerX() - (point.x - min2)), z2 ? z3 ? 10 : 9 : z3 ? 5 : 7, getResourceProvider(), z3 ? 24 : 16, u0, uh1Var, u0aVarArr, (byte) 0);
                    wh1Var.k1 = true;
                    wh1Var.setSelected(j == 0 ? null : Long.valueOf(j));
                    wh1Var.setSaveState(3);
                    wh1Var.x(cnVar, bi1Var);
                    xh1 xh1Var = new xh1(this, wh1Var);
                    this.U = xh1Var;
                    u0aVarArr[0] = xh1Var;
                    xh1Var.showAsDropDown(bi1Var, 0, M2, 53);
                    u0aVarArr[0].a();
                    return;
                }
                return;
            }
            xtb xtbVar = this.H;
            f = xtbVar instanceof ztb ? ((ztb) xtbVar).collectible_id : pth.f(xtbVar);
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
    public final void f1(ph1 ph1Var) {
        int i;
        int i2;
        if (this.e != this.f) {
            vz0 vz0Var = getMessagesController().K3;
            hd7 g = vz0Var == null ? null : vz0Var.g(this.f);
            if (g != null && g.l(this.d) > this.b) {
                i = g.l(this.d);
                if (this.r != this.s) {
                    vz0 vz0Var2 = getMessagesController().L3;
                    hd7 g2 = vz0Var2 != null ? vz0Var2.g(this.s) : null;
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
                        if (!pth.a(this.y, this.H) && R0() > this.b) {
                            i2 = !(this.H instanceof ztb) ? 26 : 25;
                        }
                        if (!le2.t(this.I, this.J)) {
                            i2 = !TextUtils.isEmpty(le2.h(this.J)) ? 22 : 23;
                        }
                        int i4 = i2;
                        if (getParentActivity() == null || getParentActivity() == null) {
                            return;
                        }
                        vh1 vh1Var = new vh1(this, getParentActivity(), i4, this.currentAccount, getResourceProvider(), i3);
                        vh1Var.n1(ph1Var);
                        vh1Var.m1(this.c, true);
                        long j = this.a;
                        vh1Var.o1(j);
                        jlb O0 = getMessagesController().O0(Long.valueOf(-j));
                        if (O0 != null) {
                            vh1Var.K2 = new k11(this, O0, b);
                        }
                        showDialog(vh1Var);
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
                if (!pth.a(this.y, this.H)) {
                    if (!(this.H instanceof ztb)) {
                    }
                }
                if (!le2.t(this.I, this.J)) {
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
        if (!pth.a(this.y, this.H)) {
        }
        if (!le2.t(this.I, this.J)) {
        }
        int i422 = i2;
        if (getParentActivity() == null) {
        }
    }

    public final void g1() {
        ave aveVar = this.resourceProvider;
        if (aveVar instanceof li1) {
            mi1 mi1Var = ((li1) aveVar).a;
            mi1Var.N = !mi1Var.N;
            mi1Var.s1();
            mi1Var.o1(false);
        } else {
            this.N = !this.N;
            s1();
        }
        j1(this.N, true);
        o1(false);
        eve.wm++;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        if (this.d) {
            return null;
        }
        return this.Q;
    }

    public final int h1() {
        int i = 0;
        if (this.e != this.f) {
            vz0 vz0Var = getMessagesController().K3;
            hd7 g = vz0Var == null ? null : vz0Var.g(this.f);
            if (g != null) {
                i = Math.max(0, g.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().r4.n2.f());
        }
        if (this.r != this.s) {
            vz0 vz0Var2 = getMessagesController().L3;
            hd7 g2 = vz0Var2 != null ? vz0Var2.g(this.s) : null;
            if (g2 != null) {
                i = Math.max(i, g2.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, V0());
        }
        if (!pth.a(this.y, this.H)) {
            i = Math.max(i, R0());
        }
        return !le2.t(this.I, this.J) ? Math.max(i, a1()) : i;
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
                n39 n39Var = this.O;
                n39Var.L(z ? n39Var.e[0] : 0);
                n39 n39Var2 = this.O;
                if (n39Var2 != null) {
                    n39Var2.start();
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
        String M0 = md6.M0(2131752359, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131752358, null);
        alertDialog$Builder.g(md6.M0(2131751292, null), new te(this) { // from class: th1
            public final /* synthetic */ mi1 b;

            {
                this.b = this;
            }

            @Override // te
            public final void r(bf bfVar2, int i) {
                byte b2 = b;
                mi1 mi1Var = this.b;
                switch (b2) {
                    case 0:
                        mi1Var.finishFragment();
                        break;
                    default:
                        mi1Var.I0();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.j(md6.M0(2131754169, null), new te(this) { // from class: th1
            public final /* synthetic */ mi1 b;

            {
                this.b = this;
            }

            @Override // te
            public final void r(bf bfVar2, int i) {
                byte b22 = b2;
                mi1 mi1Var = this.b;
                switch (b22) {
                    case 0:
                        mi1Var.finishFragment();
                        break;
                    default:
                        mi1Var.I0();
                        break;
                }
            }
        });
        showDialog(bfVar);
        fwe.X((TextView) bfVar.d(-2), eve.k7, getResourceProvider());
    }

    public final void l1(usd usdVar) {
        if (usdVar != null) {
            jlb O0 = getMessagesController().O0(Long.valueOf(-this.a));
            this.c = usdVar;
            int i = usdVar.level;
            this.b = i;
            if (O0 != null) {
                O0.level = i;
            }
            xc xcVar = this.R;
            if (xcVar != null) {
                xcVar.f();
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
            jm2 jm2Var = new jm2(R.drawable.mini_switch_lock, 0);
            jm2Var.n = 1;
            this.M.setSpan(jm2Var, 0, 1, 33);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.M).append((CharSequence) md6.G(h1, "BoostLevelRequired", new Object[0]));
        this.T.g(spannableStringBuilder, z);
    }

    public void o1(boolean z) {
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null) {
            sjaVar.updateColors();
        } else {
            this.actionBar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(eve.u8) : -1);
            this.actionBar.M((!this.d || this.s == -1) ? getThemedColor(eve.p8) : -1, false);
            this.actionBar.L(getThemedColor(eve.n8), false);
        }
        if (z) {
            return;
        }
        this.R.f();
        pm.e0(this.Q, new rn0(this));
        if (this.d) {
            this.S.setBackgroundColor(getThemedColor(eve.U6));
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
        getNotificationCenter().b(this, jq7.Y2);
        getNotificationCenter().b(this, jq7.v3);
        getNotificationCenter().b(this, jq7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, jq7.Y2);
        getNotificationCenter().n(this, jq7.v3);
        getNotificationCenter().n(this, jq7.A1);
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
        wh0.i(this.Q, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), pm.M(68.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            H0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        wr5 wr5Var = this.mSystemInsets;
        onInsets(wr5Var.a, wr5Var.b, wr5Var.c, wr5Var.d);
    }

    public final void p1(boolean z) {
        n57 messageObject;
        View K0 = K0(this.W);
        View K02 = K0(this.X ? 1 : 0);
        View K03 = K0(this.Y);
        View K04 = K0(this.a0);
        if (K0 instanceof txe) {
            txe txeVar = (txe) K0;
            nb2[] cells = txeVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                nb2 nb2Var = cells[i];
                if (nb2Var != null && (messageObject = nb2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = ro8.e(this.L, this.currentAccount, this.J, this.N);
            this.L = e;
            txeVar.setOverrideBackground(e);
        }
        if (K02 instanceof y68) {
            ((y68) K02).a(this.f, z);
        } else if (K02 instanceof ei1) {
            ((ei1) K02).a(this.f, z);
        }
        if (K03 instanceof bi1) {
            bi1 bi1Var = (bi1) K03;
            bi1Var.a(this.currentAccount, this.f, true);
            bi1Var.c(this.n, false, z);
        }
        if (K04 instanceof ki1) {
            ki1 ki1Var = (ki1) K04;
            String h = le2.h(this.J);
            if (h == null && this.J == null && this.K != null) {
                h = "❌";
            }
            ki1Var.a(h, z);
            ki1Var.setGalleryWallpaper(this.K);
        }
    }

    public final void q1() {
        uzc uzcVar;
        uzc uzcVar2;
        View K0 = K0(this.d0);
        View K02 = K0(this.f0);
        View K03 = K0(this.g0);
        View K04 = K0(this.j0);
        View K05 = K0(this.l0);
        View K06 = K0(this.n0);
        if (K0 instanceof gi1) {
            xtb xtbVar = this.H;
            if (xtbVar instanceof ztb) {
                gi1 gi1Var = (gi1) K0;
                fi1 fi1Var = gi1Var.b;
                hd7 a = hd7.a(xtbVar);
                fi1Var.c(a, true);
                gi1Var.a.c(a, true);
                fi1Var.d(((ztb) this.H).pattern_document_id, true, true);
            } else {
                gi1 gi1Var2 = (gi1) K0;
                fi1 fi1Var2 = gi1Var2.b;
                int i = this.s;
                fi1Var2.b(i, true);
                gi1Var2.a.b(gi1Var2.h.currentAccount, i, true);
                fi1Var2.d(this.x, false, true);
            }
            gi1 gi1Var3 = (gi1) K0;
            fi1 fi1Var3 = gi1Var3.b;
            fi1Var3.e(pth.f(this.H), false, true);
            fi1Var3.a(this.f);
            gi1Var3.updateColors();
        }
        if (K02 instanceof y68) {
            ((y68) K02).a(this.s, true);
        } else if (K02 instanceof ei1) {
            ((ei1) K02).a(this.f, true);
        }
        if (K03 instanceof bi1) {
            bi1 bi1Var = (bi1) K03;
            bi1Var.a(this.currentAccount, this.s, false);
            bi1Var.c(this.x, false, true);
        }
        if (K04 instanceof bi1) {
            xtb xtbVar2 = this.H;
            if (xtbVar2 instanceof ztb) {
                ((bi1) K04).b(hd7.a(xtbVar2));
            } else {
                ((bi1) K04).a(this.currentAccount, this.s, false);
            }
            ((bi1) K04).c(pth.f(this.H), pth.A(this.H), true);
        }
        boolean z = K05 instanceof bi1;
        long j = this.a;
        if (z) {
            bi1 bi1Var2 = (bi1) K05;
            bi1Var2.a(this.currentAccount, this.s, false);
            nlb P0 = getMessagesController().P0(-j);
            if (P0 == null || (uzcVar2 = P0.emojiset) == null) {
                bi1Var2.c(0L, false, false);
            } else {
                bi1Var2.c(P0(uzcVar2), false, false);
            }
        }
        if (K06 instanceof bi1) {
            nlb P02 = getMessagesController().P0(-j);
            if (P02 == null || (uzcVar = P02.stickerset) == null) {
                ((bi1) K06).c(0L, false, false);
            } else {
                ((bi1) K06).d(O0(uzcVar));
            }
        }
        r1();
    }

    public void r1() {
        xc xcVar;
        xc xcVar2;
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
        if (this.x != 0 || this.s >= 0 || (this.H instanceof ztb)) {
            boolean z = this.i0 >= 0;
            this.V = 11;
            this.i0 = 10;
            if (!z && (xcVar = this.R) != null) {
                xcVar.i(10);
                this.R.g(this.g0);
            }
        } else {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (xcVar2 = this.R) != null) {
                xcVar2.s(i);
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
        cve i2;
        View K0;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (eve.Q0(string) == null || eve.Q0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (eve.Q0(string2) == null || !eve.Q0(string2).o()) {
            string2 = "Dark Blue";
        }
        dve dveVar = eve.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (dveVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            dve Q0 = !this.N ? eve.Q0(str2) : eve.Q0(str);
            this.v0.clear();
            String[] strArr = new String[1];
            String str3 = Q0.d;
            T0 = str3 == null ? eve.T0(null, str3, strArr) : eve.T0(new File(Q0.b), null, strArr);
            iArr = eve.Zl;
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
            this.C0.setColor(eve.u0(eve.X6, this.resourceProvider));
            this.L = ro8.e(this.L, this.currentAccount, this.J, this.N);
            K0 = K0(this.W);
            if (K0 instanceof txe) {
                return;
            }
            ((txe) K0).setOverrideBackground(this.L);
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
        iArr = eve.Zl;
        if (iArr != null) {
        }
        while (i < T0.size()) {
        }
        i2 = Q0.i(false);
        if (i2 != null) {
        }
        this.C0.setColor(eve.u0(eve.X6, this.resourceProvider));
        this.L = ro8.e(this.L, this.currentAccount, this.J, this.N);
        K0 = K0(this.W);
        if (K0 instanceof txe) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(ave aveVar) {
        this.u0 = aveVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public void i1(int i) {
    }
}

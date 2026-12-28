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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class jj1 extends e implements uv7 {
    public final Drawable A0;
    public final Drawable B0;
    public final Paint C0;
    public TLRPC.EmojiStatus H;
    public s1d I;
    public s1d J;
    public s1d K;
    public Drawable L;
    public SpannableStringBuilder M;
    public boolean N;
    public pa9 O;
    public r7 P;
    public kf9 Q;
    public wi1 R;
    public FrameLayout S;
    public v61 T;
    public si1 U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public int b0;
    public ahd c;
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
    public ti1 q0;
    public int r;
    public float r0;
    public int s;
    public ValueAnimator s0;
    public boolean t0;
    public wie u0;
    public final SparseIntArray v0;
    public long w;
    public final x97 w0;
    public long x;
    public final x97 x0;
    public TLRPC.EmojiStatus y;
    public final x97 y0;
    public final x97 z0;

    public jj1(long j) {
        super(null);
        boolean o = aje.I.o();
        this.N = o;
        this.V = 0;
        this.t0 = o;
        this.v0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.C0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(aje.u0(aje.X6, this.resourceProvider));
        this.A0 = a.b.getDrawable(R.drawable.msg_check_s).mutate();
        this.B0 = a.b.getDrawable(R.drawable.msg_halfcheck).mutate();
        this.a = j;
        tub O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            this.b = O0.level;
        }
        gj7.w1(this.currentAccount).I0().a(j, new x0(this, O0, (byte) 16));
        this.resourceProvider = new ij1(this);
        this.w0 = new x97(0, false, false, this.resourceProvider);
        this.x0 = new x97(0, false, true, this.resourceProvider);
        this.y0 = new x97(0, true, false, this.resourceProvider);
        this.z0 = new x97(0, true, true, this.resourceProvider);
    }

    public static void n1(View view) {
        if (view instanceof xi1) {
            ((xi1) view).updateColors();
            return;
        }
        if (view instanceof tfe) {
            ((tfe) view).updateColors();
        } else if (view instanceof aj1) {
            ((aj1) view).updateColors();
        } else if (view instanceof hj1) {
            ((hj1) view).updateColors();
        }
    }

    public final void G0() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        aVar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(aje.u8) : -1);
        this.actionBar.M((!this.d || this.s == -1) ? getThemedColor(aje.p8) : -1, false);
    }

    public void H0() {
        G0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(aje.m8));
        }
        kf9 kf9Var = this.Q;
        if (kf9Var != null && this.d) {
            kf9Var.setBackgroundColor(getThemedColor(aje.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(aje.U6));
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
        TLRPC.PeerColor peerColor;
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
            getMessagesController().I0().b(j6, this.c, new mi1(this, b2));
            return;
        }
        int[] iArr2 = {0};
        final bw0 bw0Var = new bw0((Object) this, (Object) new boolean[]{false}, (Object) new int[]{0}, (Object) iArr2, (byte) 2);
        long j7 = -j6;
        tub O0 = getMessagesController().O0(Long.valueOf(j7));
        if (O0 == null) {
            tg4.d("channel is null in ChannelColorAcitivity");
            du2.v(null, 2131743328, u41.b0(this), R.raw.error, 36);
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
                    bsd bsdVar = new bsd();
                    j3 = j2;
                    bsdVar.channel = getMessagesController().j1(j3);
                    bsdVar.for_profile = z;
                    peerColor = O0.profile_color;
                    if (peerColor == null) {
                        peerColor = new TLRPC.TL_peerColor();
                        O0.profile_color = peerColor;
                        O0.flags2 |= 256;
                    }
                    i = this.s;
                    if (i < 0) {
                        bsdVar.flags |= 4;
                        bsdVar.color = i;
                        i2 = peerColor.flags | 1;
                        peerColor.flags = i2;
                        peerColor.color = i;
                    } else {
                        i2 = peerColor.flags & (-2);
                        peerColor.flags = i2;
                    }
                    j4 = this.x;
                    if (j4 == 0) {
                        i3 = 4;
                        bsdVar.flags |= 1;
                        bsdVar.background_emoji_id = j4;
                        peerColor.flags = i2 | 2;
                        peerColor.background_emoji_id = j4;
                    } else {
                        i3 = 4;
                        peerColor.flags = i2 & (-3);
                        peerColor.background_emoji_id = 0L;
                    }
                    final byte b4 = 1;
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(bsdVar, new RequestDelegate(this) { // from class: li1
                        public final /* synthetic */ jj1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b5 = b4;
                            bw0 bw0Var2 = bw0Var;
                            jj1 jj1Var = this.b;
                            switch (b5) {
                                case 0:
                                    if (tLObject instanceof ezc) {
                                        jj1Var.getMessagesController().f4((ezc) tLObject, false);
                                    } else {
                                        jj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof ezc) {
                                        jj1Var.getMessagesController().f4((ezc) tLObject, false);
                                    } else {
                                        jj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof ezc) {
                                        jj1Var.getMessagesController().f4((ezc) tLObject, false);
                                    } else {
                                        jj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof ezc) {
                                        jj1Var.getMessagesController().f4((ezc) tLObject, false);
                                    } else {
                                        jj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                } else {
                    j3 = j2;
                    i3 = 4;
                }
                if (sg2.t(this.I, this.J)) {
                    i3e i3eVar = new i3e();
                    j5 = j;
                    i3eVar.peer = getMessagesController().n1(j5);
                    s1d s1dVar = this.J;
                    if (s1dVar != null) {
                        boolean isEmpty = TextUtils.isEmpty(sg2.h(s1dVar));
                        int i5 = i3eVar.flags | 1;
                        if (isEmpty) {
                            i3eVar.flags = i5;
                            s1d s1dVar2 = this.J;
                            if (s1dVar2 instanceof w1d) {
                                j9c j9cVar = new j9c();
                                s1d s1dVar3 = this.J;
                                j9cVar.id = s1dVar3.id;
                                j9cVar.access_hash = s1dVar3.access_hash;
                                i3eVar.wallpaper = j9cVar;
                            } else if (s1dVar2 instanceof x1d) {
                                k9c k9cVar = new k9c();
                                k9cVar.id = this.J.id;
                                i3eVar.wallpaper = k9cVar;
                            }
                        } else {
                            i3eVar.flags = i5;
                            k9c k9cVar2 = new k9c();
                            i3eVar.wallpaper = k9cVar2;
                            k9cVar2.id = 0L;
                            i3eVar.flags |= 4;
                            u1d u1dVar = new u1d();
                            i3eVar.settings = u1dVar;
                            u1dVar.flags |= 128;
                            u1dVar.emoticon = sg2.h(this.J);
                        }
                    }
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(i3eVar, new RequestDelegate(this) { // from class: li1
                        public final /* synthetic */ jj1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b5 = b3;
                            bw0 bw0Var2 = bw0Var;
                            jj1 jj1Var = this.b;
                            switch (b5) {
                                case 0:
                                    if (tLObject instanceof ezc) {
                                        jj1Var.getMessagesController().f4((ezc) tLObject, false);
                                    } else {
                                        jj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof ezc) {
                                        jj1Var.getMessagesController().f4((ezc) tLObject, false);
                                    } else {
                                        jj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof ezc) {
                                        jj1Var.getMessagesController().f4((ezc) tLObject, false);
                                    } else {
                                        jj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof ezc) {
                                        jj1Var.getMessagesController().f4((ezc) tLObject, false);
                                    } else {
                                        jj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                    vub P0 = getMessagesController().P0(j3);
                    sg2.e(this.currentAccount).p(j5, this.J);
                    if (P0 != null) {
                        s1d s1dVar4 = this.J;
                        int i6 = P0.flags2;
                        if (s1dVar4 == null) {
                            P0.flags2 = i6 & (-129);
                            P0.wallpaper = null;
                        } else {
                            P0.flags2 = i6 | 128;
                            P0.wallpaper = s1dVar4;
                        }
                        getMessagesController().i4(P0);
                        yv7 notificationCenter = getNotificationCenter();
                        Object[] objArr = new Object[i3];
                        objArr[0] = P0;
                        objArr[1] = 0;
                        Boolean bool = Boolean.FALSE;
                        objArr[2] = bool;
                        objArr[b] = bool;
                        notificationCenter.k(yv7.V, objArr);
                    }
                } else {
                    j5 = j;
                }
                if (!fj3.a(this.y, this.H)) {
                    csd csdVar = new csd();
                    csdVar.channel = getMessagesController().j1(j3);
                    TLRPC.EmojiStatus emojiStatus = this.H;
                    if (emojiStatus == null || (emojiStatus instanceof TLRPC.TL_emojiStatusEmpty)) {
                        csdVar.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        O0.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        O0.flags2 &= -513;
                    } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                        TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
                        tL_inputEmojiStatusCollectible.collectible_id = tL_emojiStatusCollectible.collectible_id;
                        tL_inputEmojiStatusCollectible.flags = tL_emojiStatusCollectible.flags;
                        tL_inputEmojiStatusCollectible.until = tL_emojiStatusCollectible.until;
                        csdVar.emoji_status = tL_inputEmojiStatusCollectible;
                        O0.emoji_status = this.H;
                        O0.flags |= 512;
                    } else {
                        csdVar.emoji_status = emojiStatus;
                        O0.emoji_status = emojiStatus;
                        O0.flags |= 512;
                    }
                    getMessagesController().E5(j5, this.H);
                    iArr[0] = iArr[0] + 1;
                    final byte b5 = b;
                    getConnectionsManager().sendRequest(csdVar, new RequestDelegate(this) { // from class: li1
                        public final /* synthetic */ jj1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b52 = b5;
                            bw0 bw0Var2 = bw0Var;
                            jj1 jj1Var = this.b;
                            switch (b52) {
                                case 0:
                                    if (tLObject instanceof ezc) {
                                        jj1Var.getMessagesController().f4((ezc) tLObject, false);
                                    } else {
                                        jj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof ezc) {
                                        jj1Var.getMessagesController().f4((ezc) tLObject, false);
                                    } else {
                                        jj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof ezc) {
                                        jj1Var.getMessagesController().f4((ezc) tLObject, false);
                                    } else {
                                        jj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof ezc) {
                                        jj1Var.getMessagesController().f4((ezc) tLObject, false);
                                    } else {
                                        jj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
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
                    getMessagesController().h4(O0, false);
                    yv7 notificationCenter2 = getNotificationCenter();
                    int i7 = gj7.A5;
                    notificationCenter2.k(2, Integer.valueOf(TLObject.FLAG_19));
                    return;
                }
            }
        } else {
            iArr = iArr2;
            j = j6;
        }
        bsd bsdVar2 = new bsd();
        bsdVar2.channel = getMessagesController().j1(j7);
        bsdVar2.for_profile = false;
        TLRPC.PeerColor peerColor2 = O0.color;
        if (peerColor2 == null) {
            peerColor2 = new TLRPC.TL_peerColor();
            O0.color = peerColor2;
            O0.flags2 |= 128;
        }
        int i8 = bsdVar2.flags;
        bsdVar2.flags = i8 | 4;
        int i9 = this.f;
        bsdVar2.color = i9;
        int i10 = peerColor2.flags;
        b = 3;
        int i11 = i10 | 1;
        peerColor2.flags = i11;
        peerColor2.color = i9;
        z = true;
        j2 = j7;
        long j8 = this.n;
        if (j8 != 0) {
            bsdVar2.flags = i8 | 5;
            bsdVar2.background_emoji_id = j8;
            peerColor2.flags = i10 | 3;
            peerColor2.background_emoji_id = j8;
        } else {
            peerColor2.flags = i11 & (-3);
            peerColor2.background_emoji_id = 0L;
        }
        iArr[0] = iArr[0] + 1;
        getConnectionsManager().sendRequest(bsdVar2, new RequestDelegate(this) { // from class: li1
            public final /* synthetic */ jj1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b52 = b2;
                bw0 bw0Var2 = bw0Var;
                jj1 jj1Var = this.b;
                switch (b52) {
                    case 0:
                        if (tLObject instanceof ezc) {
                            jj1Var.getMessagesController().f4((ezc) tLObject, false);
                        } else {
                            jj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof ezc) {
                            jj1Var.getMessagesController().f4((ezc) tLObject, false);
                        } else {
                            jj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof ezc) {
                            jj1Var.getMessagesController().f4((ezc) tLObject, false);
                        } else {
                            jj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof ezc) {
                            jj1Var.getMessagesController().f4((ezc) tLObject, false);
                        } else {
                            jj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                }
            }
        });
        final byte b32 = 2;
        if (this.r == this.s) {
        }
        bsd bsdVar3 = new bsd();
        j3 = j2;
        bsdVar3.channel = getMessagesController().j1(j3);
        bsdVar3.for_profile = z;
        peerColor = O0.profile_color;
        if (peerColor == null) {
        }
        i = this.s;
        if (i < 0) {
        }
        j4 = this.x;
        if (j4 == 0) {
        }
        final byte b42 = 1;
        iArr[0] = iArr[0] + 1;
        getConnectionsManager().sendRequest(bsdVar3, new RequestDelegate(this) { // from class: li1
            public final /* synthetic */ jj1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b52 = b42;
                bw0 bw0Var2 = bw0Var;
                jj1 jj1Var = this.b;
                switch (b52) {
                    case 0:
                        if (tLObject instanceof ezc) {
                            jj1Var.getMessagesController().f4((ezc) tLObject, false);
                        } else {
                            jj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof ezc) {
                            jj1Var.getMessagesController().f4((ezc) tLObject, false);
                        } else {
                            jj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof ezc) {
                            jj1Var.getMessagesController().f4((ezc) tLObject, false);
                        } else {
                            jj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof ezc) {
                            jj1Var.getMessagesController().f4((ezc) tLObject, false);
                        } else {
                            jj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (sg2.t(this.I, this.J)) {
        }
        if (!fj3.a(this.y, this.H)) {
        }
        if (iArr[0] != 0) {
        }
    }

    public void J0() {
        kf9 kf9Var = new kf9(getParentActivity(), this.resourceProvider);
        this.Q = kf9Var;
        kf9Var.setSections(false);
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
        return getMessagesController().r4.w2.f();
    }

    public int M0() {
        return 0;
    }

    public int N0() {
        return 0;
    }

    public final TLRPC.Document O0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null && stickerSet.thumb_document_id == 0) {
            TLRPC.TL_messages_stickerSet b0 = getMediaDataController().b0(stickerSet);
            if (!b0.documents.isEmpty()) {
                return b0.documents.get(0);
            }
        }
        return null;
    }

    public final long P0(TLRPC.StickerSet stickerSet) {
        if (stickerSet == null) {
            return 0L;
        }
        long j = stickerSet.thumb_document_id;
        if (j == 0) {
            TLRPC.TL_messages_stickerSet b0 = getMediaDataController().b0(stickerSet);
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
        return getMessagesController().r4.n2.f();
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
        return getMessagesController().r4.m2.f();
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
        return getMessagesController().r4.v2.f();
    }

    public int b1() {
        return 2131752188;
    }

    public final boolean c1() {
        return (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && fj3.a(this.y, this.H) && sg2.t(this.I, this.J)) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        r7 c;
        gj7 messagesController = getMessagesController();
        long j = -this.a;
        tub O0 = messagesController.O0(Long.valueOf(j));
        if (O0 != null) {
            int F = pe2.F(O0);
            this.f = F;
            this.e = F;
            long G = pe2.G(O0);
            this.n = G;
            this.h = G;
            int I = pe2.I(O0);
            this.s = I;
            this.r = I;
            long J = pe2.J(O0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = O0.emoji_status;
            this.H = emojiStatus;
            this.y = emojiStatus;
        }
        vub P0 = getMessagesController().P0(j);
        if (P0 != null) {
            s1d s1dVar = P0.wallpaper;
            this.J = s1dVar;
            this.I = s1dVar;
            String h = sg2.h(s1dVar);
            if (h != null && h.length() == 0) {
                this.K = this.I;
            }
        }
        s8 s8Var = new s8(this, (byte) 22);
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            mtaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setTitle(ki6.M0(2131752360, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(s8Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setTitle(ki6.M0(2131752360, null));
            this.actionBar.setActionBarMenuOnItemClick(s8Var);
        }
        pa9 pa9Var = new pa9(R.raw.sun_outline, nm.M(28.0f), nm.M(28.0f), true, null);
        this.O = pa9Var;
        pa9Var.h = true;
        if (this.N) {
            pa9Var.I(35);
            this.O.L(36);
        } else {
            pa9Var.L(0);
            this.O.I(0);
        }
        this.O.d0 = true;
        int u0 = aje.u0(aje.D9, this.resourceProvider);
        this.O.M(u0, "Sunny");
        this.O.M(u0, "Path 6");
        this.O.M(u0, "Path");
        this.O.M(u0, "Path 5");
        mta mtaVar2 = this.simpleActionBar;
        if (mtaVar2 != null) {
            sta E = mtaVar2.E();
            pa9 pa9Var2 = this.O;
            E.getClass();
            c = E.b(1, 0, null, pa9Var2, nm.M(48.0f), null);
        } else {
            c = this.actionBar.y().c(1, this.O);
        }
        this.P = c;
        FrameLayout frameLayout = new FrameLayout(context);
        r1();
        J0();
        if (this.d) {
            this.Q.setBackgroundColor(getThemedColor(aje.U6));
        } else {
            setHasOwnBackground(true);
            this.Q.setSectionsDrawBackground(true);
        }
        kf9 kf9Var = this.Q;
        wi1 wi1Var = new wi1(this);
        this.R = wi1Var;
        kf9Var.setAdapter(wi1Var);
        new nd5(3);
        this.Q.setLayoutManager(new tb6());
        frameLayout.addView(this.Q, nqh.d(-1, -1.0f, yv7.D1, 0.0f, 0.0f, 0.0f, this.d ? 68.0f : 0.0f));
        this.Q.setOnItemClickListener(new k0(this, P0, (byte) 5));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.Q.setItemAnimator(qe3Var);
        v61 v61Var = new v61(this.resourceProvider, context, true);
        v61Var.setRoundRadius(24);
        this.T = v61Var;
        v61Var.i(ki6.M0(2131754171, null), false, true);
        this.T.setOnClickListener(new o81(this, (byte) 9));
        m1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        if (this.d) {
            cke.h(aje.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.S));
        }
        this.S.addView(this.T, nqh.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.S, nqh.e(-1, 68, 80));
        setBulletinDelegate(new tz(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public boolean d1() {
        return false;
    }

    @Override // uv7
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.v3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                l1((ahd) objArr[0]);
                return;
            }
            return;
        }
        if (i == yv7.Y2) {
            byte b = 1;
            if (((Boolean) objArr[1]).booleanValue()) {
                return;
            }
            getMessagesController().I0().a(j, new mi1(this, b));
            return;
        }
        if (i == yv7.A1 && j == ((Long) objArr[0]).longValue()) {
            jr5 jr5Var = this.parentLayout;
            if (jr5Var == null || jr5Var.getLastFragment() != this) {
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
    public final void e1(vub vubVar, View view, int i) {
        long j;
        long f;
        boolean z = view instanceof xi1;
        long j2 = this.a;
        if (!z) {
            if (i == this.i0) {
                this.s = -1;
                this.x = 0L;
                if (this.H instanceof TLRPC.TL_emojiStatusCollectible) {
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
                wie wieVar = this.resourceProvider;
                mi1 mi1Var = new mi1(this, (byte) 2);
                i75 i75Var = new i75((Object) this, (byte) 19);
                ahd ahdVar = this.c;
                int i2 = hg2.e2;
                v22 v22Var = new v22(parentActivity, this, false, false, false, wieVar);
                v22Var.Y0(ki6.M0(2131752062, null));
                ag2 ag2Var = new ag2();
                ag2Var.b = v22Var;
                ag2Var.c = ahdVar;
                ag2Var.d = wieVar;
                ag2Var.e = i75Var;
                ag2Var.a = j2;
                ag2Var.f = mi1Var;
                ag2Var.h = this;
                v22Var.g3 = ag2Var;
                v22Var.X0(1, false);
                v22Var.v0();
                v22Var.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                v22Var.show();
                return;
            }
            return;
        }
        if (i == this.n0) {
            if (vubVar != null) {
                ck5 ck5Var = new ck5(-j2);
                ck5Var.r0(vubVar);
                presentFragment(ck5Var);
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
                    ahd ahdVar2 = this.c;
                    if (ahdVar2 != null && ahdVar2.level < T0) {
                        i1(29);
                        return;
                    }
                    ck5 ck5Var2 = new ck5(-j2, 0);
                    ck5Var2.r0(vubVar);
                    presentFragment(ck5Var2);
                    return;
                }
                xi1 xi1Var = (xi1) view;
                boolean z2 = i == this.j0;
                pi1 pi1Var = new pi1(this, i, view);
                int u0 = this.H instanceof TLRPC.TL_emojiStatusCollectible ? aje.u0(aje.p6, this.resourceProvider) : xi1Var.f;
                if (this.U == null) {
                    an anVar = xi1Var.c;
                    m9a[] m9aVarArr = new m9a[1];
                    boolean z3 = ((float) (xi1Var.getHeight() + xi1Var.getTop())) > ((float) this.Q.getMeasuredHeight()) / 2.0f;
                    float M = nm.M(330.0f);
                    Point point = nm.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(nm.M(324.0f), point.x * 0.95f);
                    Drawable[] drawableArr = anVar.f;
                    Drawable drawable = drawableArr[1];
                    if (drawable != null) {
                        if (drawable instanceof cn) {
                            ((cn) drawable).n(anVar);
                        }
                        drawableArr[1] = null;
                    }
                    anVar.f();
                    xi1Var.f();
                    Rect rect = nm.Q;
                    rect.set(anVar.getBounds());
                    int M2 = z3 ? (nm.M(12.0f) + (-rect.centerY())) - min : (-(xi1Var.getHeight() - rect.centerY())) - nm.M(16.0f);
                    ri1 ri1Var = new ri1(this, this, getParentActivity(), Integer.valueOf(rect.centerX() - (point.x - min2)), z2 ? z3 ? 10 : 9 : z3 ? 5 : 7, getResourceProvider(), z3 ? 24 : 16, u0, pi1Var, m9aVarArr);
                    ri1Var.k1 = true;
                    ri1Var.setSelected(j == 0 ? null : Long.valueOf(j));
                    ri1Var.setSaveState(3);
                    ri1Var.x(anVar, xi1Var);
                    si1 si1Var = new si1(this, ri1Var);
                    this.U = si1Var;
                    m9aVarArr[0] = si1Var;
                    si1Var.showAsDropDown(xi1Var, 0, M2, 53);
                    m9aVarArr[0].a();
                    return;
                }
                return;
            }
            TLRPC.EmojiStatus emojiStatus = this.H;
            f = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id : fj3.f(emojiStatus);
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
    public final void f1(ji1 ji1Var) {
        int i;
        int i2;
        if (this.e != this.f) {
            l01 l01Var = getMessagesController().K3;
            xi7 g = l01Var == null ? null : l01Var.g(this.f);
            if (g != null && g.l(this.d) > this.b) {
                i = g.l(this.d);
                if (this.r != this.s) {
                    l01 l01Var2 = getMessagesController().L3;
                    xi7 g2 = l01Var2 != null ? l01Var2.g(this.s) : null;
                    if (g2 != null && g2.l(this.d) > this.b) {
                        i = g2.l(this.d);
                        i2 = 24;
                        int i3 = i;
                        if (this.h != this.n && getMessagesController().r4.l2.f() > this.b) {
                            i2 = 27;
                        }
                        if (this.w != this.x && V0() > this.b) {
                            i2 = 28;
                        }
                        byte b = 26;
                        if (!fj3.a(this.y, this.H) && R0() > this.b) {
                            i2 = !(this.H instanceof TLRPC.TL_emojiStatusCollectible) ? 26 : 25;
                        }
                        if (!sg2.t(this.I, this.J)) {
                            i2 = !TextUtils.isEmpty(sg2.h(this.J)) ? 22 : 23;
                        }
                        int i4 = i2;
                        if (getParentActivity() == null || getParentActivity() == null) {
                            return;
                        }
                        qi1 qi1Var = new qi1(this, getParentActivity(), i4, this.currentAccount, getResourceProvider(), i3);
                        qi1Var.n1(ji1Var);
                        qi1Var.m1(this.c, true);
                        long j = this.a;
                        qi1Var.o1(j);
                        tub O0 = getMessagesController().O0(Long.valueOf(-j));
                        if (O0 != null) {
                            qi1Var.K2 = new z11(this, O0, b);
                        }
                        showDialog(qi1Var);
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
                if (!fj3.a(this.y, this.H)) {
                    if (!(this.H instanceof TLRPC.TL_emojiStatusCollectible)) {
                    }
                }
                if (!sg2.t(this.I, this.J)) {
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
        if (!fj3.a(this.y, this.H)) {
        }
        if (!sg2.t(this.I, this.J)) {
        }
        int i422 = i2;
        if (getParentActivity() == null) {
        }
    }

    public final void g1() {
        wie wieVar = this.resourceProvider;
        if (wieVar instanceof ij1) {
            jj1 jj1Var = ((ij1) wieVar).a;
            jj1Var.N = !jj1Var.N;
            jj1Var.s1();
            jj1Var.o1(false);
        } else {
            this.N = !this.N;
            s1();
        }
        j1(this.N, true);
        o1(false);
        aje.wm++;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        if (this.d) {
            return null;
        }
        return this.Q;
    }

    public final int h1() {
        int i = 0;
        if (this.e != this.f) {
            l01 l01Var = getMessagesController().K3;
            xi7 g = l01Var == null ? null : l01Var.g(this.f);
            if (g != null) {
                i = Math.max(0, g.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().r4.l2.f());
        }
        if (this.r != this.s) {
            l01 l01Var2 = getMessagesController().L3;
            xi7 g2 = l01Var2 != null ? l01Var2.g(this.s) : null;
            if (g2 != null) {
                i = Math.max(i, g2.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, V0());
        }
        if (!fj3.a(this.y, this.H)) {
            i = Math.max(i, R0());
        }
        return !sg2.t(this.I, this.J) ? Math.max(i, a1()) : i;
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
                pa9 pa9Var = this.O;
                pa9Var.L(z ? pa9Var.e[0] : 0);
                pa9 pa9Var2 = this.O;
                if (pa9Var2 != null) {
                    pa9Var2.start();
                    return;
                }
                return;
            }
            int i = z ? this.O.e[0] - 1 : 0;
            this.O.J(i, false, true);
            this.O.L(i);
            r7 r7Var = this.P;
            if (r7Var != null) {
                r7Var.invalidate();
            }
        }
    }

    public final void k1() {
        if (getVisibleDialog() != null) {
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = ki6.M0(2131752359, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131752358, null);
        alertDialog$Builder.g(ki6.M0(2131751292, null), new re(this) { // from class: oi1
            public final /* synthetic */ jj1 b;

            {
                this.b = this;
            }

            @Override // re
            public final void u(ze zeVar2, int i) {
                byte b2 = b;
                jj1 jj1Var = this.b;
                switch (b2) {
                    case 0:
                        jj1Var.finishFragment();
                        break;
                    default:
                        jj1Var.I0();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.j(ki6.M0(2131754169, null), new re(this) { // from class: oi1
            public final /* synthetic */ jj1 b;

            {
                this.b = this;
            }

            @Override // re
            public final void u(ze zeVar2, int i) {
                byte b22 = b2;
                jj1 jj1Var = this.b;
                switch (b22) {
                    case 0:
                        jj1Var.finishFragment();
                        break;
                    default:
                        jj1Var.I0();
                        break;
                }
            }
        });
        showDialog(zeVar);
        cke.X((TextView) zeVar.d(-2), aje.k7, getResourceProvider());
    }

    public final void l1(ahd ahdVar) {
        if (ahdVar != null) {
            tub O0 = getMessagesController().O0(Long.valueOf(-this.a));
            this.c = ahdVar;
            int i = ahdVar.level;
            this.b = i;
            if (O0 != null) {
                O0.level = i;
            }
            wi1 wi1Var = this.R;
            if (wi1Var != null) {
                wi1Var.f();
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
            so2 so2Var = new so2(R.drawable.mini_switch_lock, 0);
            so2Var.n = 1;
            this.M.setSpan(so2Var, 0, 1, 33);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.M).append((CharSequence) ki6.G(h1, "BoostLevelRequired", new Object[0]));
        this.T.g(spannableStringBuilder, z);
    }

    public void o1(boolean z) {
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            mtaVar.updateColors();
        } else {
            this.actionBar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(aje.u8) : -1);
            this.actionBar.M((!this.d || this.s == -1) ? getThemedColor(aje.p8) : -1, false);
            this.actionBar.L(getThemedColor(aje.n8), false);
        }
        if (z) {
            return;
        }
        this.R.f();
        nm.e0(this.Q, new ao0(this));
        if (this.d) {
            this.S.setBackgroundColor(getThemedColor(aje.U6));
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
        getNotificationCenter().b(this, yv7.Y2);
        getNotificationCenter().b(this, yv7.v3);
        getNotificationCenter().b(this, yv7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.Y2);
        getNotificationCenter().n(this, yv7.v3);
        getNotificationCenter().n(this, yv7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.d || this.S == null) {
            return;
        }
        int M = nm.M(68.0f) + i4;
        ViewGroup.LayoutParams layoutParams = this.S.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.S.setLayoutParams(layoutParams);
        }
        if (this.S.getPaddingLeft() != i || this.S.getPaddingRight() != i3 || this.S.getPaddingBottom() != i4) {
            this.S.setPadding(i, 0, i3, i4);
        }
        di0.i(this.Q, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), nm.M(68.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            H0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        dx5 dx5Var = this.mSystemInsets;
        onInsets(dx5Var.a, dx5Var.b, dx5Var.c, dx5Var.d);
    }

    public final void p1(boolean z) {
        xa7 messageObject;
        View K0 = K0(this.W);
        View K02 = K0(this.X ? 1 : 0);
        View K03 = K0(this.Y);
        View K04 = K0(this.a0);
        if (K0 instanceof ule) {
            ule uleVar = (ule) K0;
            od2[] cells = uleVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                od2 od2Var = cells[i];
                if (od2Var != null && (messageObject = od2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = av8.e(this.L, this.currentAccount, this.J, this.N);
            this.L = e;
            uleVar.setOverrideBackground(e);
        }
        if (K02 instanceof pc8) {
            ((pc8) K02).a(this.f, z);
        } else if (K02 instanceof aj1) {
            ((aj1) K02).a(this.f, z);
        }
        if (K03 instanceof xi1) {
            xi1 xi1Var = (xi1) K03;
            xi1Var.a(this.currentAccount, this.f, true);
            xi1Var.c(this.n, false, z);
        }
        if (K04 instanceof hj1) {
            hj1 hj1Var = (hj1) K04;
            String h = sg2.h(this.J);
            if (h == null && this.J == null && this.K != null) {
                h = "❌";
            }
            hj1Var.a(h, z);
            hj1Var.setGalleryWallpaper(this.K);
        }
    }

    public final void q1() {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        View K0 = K0(this.d0);
        View K02 = K0(this.f0);
        View K03 = K0(this.g0);
        View K04 = K0(this.j0);
        View K05 = K0(this.l0);
        View K06 = K0(this.n0);
        if (K0 instanceof cj1) {
            TLRPC.EmojiStatus emojiStatus = this.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                cj1 cj1Var = (cj1) K0;
                bj1 bj1Var = cj1Var.b;
                xi7 a = xi7.a(emojiStatus);
                bj1Var.c(a, true);
                cj1Var.a.c(a, true);
                bj1Var.d(((TLRPC.TL_emojiStatusCollectible) this.H).pattern_document_id, true, true);
            } else {
                cj1 cj1Var2 = (cj1) K0;
                bj1 bj1Var2 = cj1Var2.b;
                int i = this.s;
                bj1Var2.b(i, true);
                cj1Var2.a.b(cj1Var2.h.currentAccount, i, true);
                bj1Var2.d(this.x, false, true);
            }
            cj1 cj1Var3 = (cj1) K0;
            bj1 bj1Var3 = cj1Var3.b;
            bj1Var3.e(fj3.f(this.H), false, true);
            bj1Var3.a(this.f);
            cj1Var3.updateColors();
        }
        if (K02 instanceof pc8) {
            ((pc8) K02).a(this.s, true);
        } else if (K02 instanceof aj1) {
            ((aj1) K02).a(this.f, true);
        }
        if (K03 instanceof xi1) {
            xi1 xi1Var = (xi1) K03;
            xi1Var.a(this.currentAccount, this.s, false);
            xi1Var.c(this.x, false, true);
        }
        if (K04 instanceof xi1) {
            TLRPC.EmojiStatus emojiStatus2 = this.H;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((xi1) K04).b(xi7.a(emojiStatus2));
            } else {
                ((xi1) K04).a(this.currentAccount, this.s, false);
            }
            ((xi1) K04).c(fj3.f(this.H), fj3.A(this.H), true);
        }
        boolean z = K05 instanceof xi1;
        long j = this.a;
        if (z) {
            xi1 xi1Var2 = (xi1) K05;
            xi1Var2.a(this.currentAccount, this.s, false);
            vub P0 = getMessagesController().P0(-j);
            if (P0 == null || (stickerSet2 = P0.emojiset) == null) {
                xi1Var2.c(0L, false, false);
            } else {
                xi1Var2.c(P0(stickerSet2), false, false);
            }
        }
        if (K06 instanceof xi1) {
            vub P02 = getMessagesController().P0(-j);
            if (P02 == null || (stickerSet = P02.stickerset) == null) {
                ((xi1) K06).c(0L, false, false);
            } else {
                ((xi1) K06).d(O0(stickerSet));
            }
        }
        r1();
    }

    public void r1() {
        wi1 wi1Var;
        wi1 wi1Var2;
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
        if (this.x != 0 || this.s >= 0 || (this.H instanceof TLRPC.TL_emojiStatusCollectible)) {
            boolean z = this.i0 >= 0;
            this.V = 11;
            this.i0 = 10;
            if (!z && (wi1Var = this.R) != null) {
                wi1Var.i(10);
                this.R.g(this.g0);
            }
        } else {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (wi1Var2 = this.R) != null) {
                wi1Var2.s(i);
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
        yie i2;
        View K0;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (aje.Q0(string) == null || aje.Q0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (aje.Q0(string2) == null || !aje.Q0(string2).o()) {
            string2 = "Dark Blue";
        }
        zie zieVar = aje.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (zieVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            zie Q0 = !this.N ? aje.Q0(str2) : aje.Q0(str);
            this.v0.clear();
            String[] strArr = new String[1];
            String str3 = Q0.d;
            T0 = str3 == null ? aje.T0(null, str3, strArr) : aje.T0(new File(Q0.b), null, strArr);
            iArr = aje.Zl;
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
            this.C0.setColor(aje.u0(aje.X6, this.resourceProvider));
            this.L = av8.e(this.L, this.currentAccount, this.J, this.N);
            K0 = K0(this.W);
            if (K0 instanceof ule) {
                return;
            }
            ((ule) K0).setOverrideBackground(this.L);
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
        iArr = aje.Zl;
        if (iArr != null) {
        }
        while (i < T0.size()) {
        }
        i2 = Q0.i(false);
        if (i2 != null) {
        }
        this.C0.setColor(aje.u0(aje.X6, this.resourceProvider));
        this.L = av8.e(this.L, this.currentAccount, this.J, this.N);
        K0 = K0(this.W);
        if (K0 instanceof ule) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(wie wieVar) {
        this.u0 = wieVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public void i1(int i) {
    }
}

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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class kj1 extends e implements ax7 {
    public final Drawable A0;
    public final Drawable B0;
    public final Paint C0;
    public TLRPC.EmojiStatus H;
    public m4d I;
    public m4d J;
    public m4d K;
    public Drawable L;
    public SpannableStringBuilder M;
    public boolean N;
    public ic9 O;
    public r7 P;
    public ch9 Q;
    public xi1 R;
    public FrameLayout S;
    public w61 T;
    public ti1 U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public int b0;
    public ujd c;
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
    public ui1 q0;
    public int r;
    public float r0;
    public int s;
    public ValueAnimator s0;
    public boolean t0;
    public ule u0;
    public final SparseIntArray v0;
    public long w;
    public final db7 w0;
    public long x;
    public final db7 x0;
    public TLRPC.EmojiStatus y;
    public final db7 y0;
    public final db7 z0;

    public kj1(long j) {
        super(null);
        boolean o = yle.I.o();
        this.N = o;
        this.V = 0;
        this.t0 = o;
        this.v0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.C0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(yle.u0(yle.X6, this.resourceProvider));
        this.A0 = a.b.getDrawable(R.drawable.msg_check_s).mutate();
        this.B0 = a.b.getDrawable(R.drawable.msg_halfcheck).mutate();
        this.a = j;
        bxb O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            this.b = O0.level;
        }
        mk7.w1(this.currentAccount).I0().a(j, new x0(this, O0, (byte) 16));
        this.resourceProvider = new jj1(this);
        this.w0 = new db7(0, false, false, this.resourceProvider);
        this.x0 = new db7(0, false, true, this.resourceProvider);
        this.y0 = new db7(0, true, false, this.resourceProvider);
        this.z0 = new db7(0, true, true, this.resourceProvider);
    }

    public static void n1(View view) {
        if (view instanceof yi1) {
            ((yi1) view).updateColors();
            return;
        }
        if (view instanceof pie) {
            ((pie) view).updateColors();
        } else if (view instanceof bj1) {
            ((bj1) view).updateColors();
        } else if (view instanceof ij1) {
            ((ij1) view).updateColors();
        }
    }

    public final void G0() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        aVar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(yle.u8) : -1);
        this.actionBar.M((!this.d || this.s == -1) ? getThemedColor(yle.p8) : -1, false);
    }

    public void H0() {
        G0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(yle.m8));
        }
        ch9 ch9Var = this.Q;
        if (ch9Var != null && this.d) {
            ch9Var.setBackgroundColor(getThemedColor(yle.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(yle.U6));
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
            getMessagesController().I0().b(j6, this.c, new ni1(this, b2));
            return;
        }
        int[] iArr2 = {0};
        final bw0 bw0Var = new bw0((Object) this, (Object) new boolean[]{false}, (Object) new int[]{0}, (Object) iArr2, (byte) 2);
        long j7 = -j6;
        bxb O0 = getMessagesController().O0(Long.valueOf(j7));
        if (O0 == null) {
            ug4.d("channel is null in ChannelColorAcitivity");
            eu2.v(null, 2131743294, v41.b0(this), R.raw.error, 36);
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
                    wud wudVar = new wud();
                    j3 = j2;
                    wudVar.channel = getMessagesController().j1(j3);
                    wudVar.for_profile = z;
                    peerColor = O0.profile_color;
                    if (peerColor == null) {
                        peerColor = new TLRPC.TL_peerColor();
                        O0.profile_color = peerColor;
                        O0.flags2 |= 256;
                    }
                    i = this.s;
                    if (i < 0) {
                        wudVar.flags |= 4;
                        wudVar.color = i;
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
                        wudVar.flags |= 1;
                        wudVar.background_emoji_id = j4;
                        peerColor.flags = i2 | 2;
                        peerColor.background_emoji_id = j4;
                    } else {
                        i3 = 4;
                        peerColor.flags = i2 & (-3);
                        peerColor.background_emoji_id = 0L;
                    }
                    final byte b4 = 1;
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(wudVar, new RequestDelegate(this) { // from class: mi1
                        public final /* synthetic */ kj1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b5 = b4;
                            bw0 bw0Var2 = bw0Var;
                            kj1 kj1Var = this.b;
                            switch (b5) {
                                case 0:
                                    if (tLObject instanceof y1d) {
                                        kj1Var.getMessagesController().d4((y1d) tLObject, false);
                                    } else {
                                        kj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof y1d) {
                                        kj1Var.getMessagesController().d4((y1d) tLObject, false);
                                    } else {
                                        kj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof y1d) {
                                        kj1Var.getMessagesController().d4((y1d) tLObject, false);
                                    } else {
                                        kj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof y1d) {
                                        kj1Var.getMessagesController().d4((y1d) tLObject, false);
                                    } else {
                                        kj1Var.getClass();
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
                if (tg2.t(this.I, this.J)) {
                    f6e f6eVar = new f6e();
                    j5 = j;
                    f6eVar.peer = getMessagesController().n1(j5);
                    m4d m4dVar = this.J;
                    if (m4dVar != null) {
                        boolean isEmpty = TextUtils.isEmpty(tg2.h(m4dVar));
                        int i5 = f6eVar.flags | 1;
                        if (isEmpty) {
                            f6eVar.flags = i5;
                            m4d m4dVar2 = this.J;
                            if (m4dVar2 instanceof q4d) {
                                acc accVar = new acc();
                                m4d m4dVar3 = this.J;
                                accVar.id = m4dVar3.id;
                                accVar.access_hash = m4dVar3.access_hash;
                                f6eVar.wallpaper = accVar;
                            } else if (m4dVar2 instanceof r4d) {
                                bcc bccVar = new bcc();
                                bccVar.id = this.J.id;
                                f6eVar.wallpaper = bccVar;
                            }
                        } else {
                            f6eVar.flags = i5;
                            bcc bccVar2 = new bcc();
                            f6eVar.wallpaper = bccVar2;
                            bccVar2.id = 0L;
                            f6eVar.flags |= 4;
                            o4d o4dVar = new o4d();
                            f6eVar.settings = o4dVar;
                            o4dVar.flags |= 128;
                            o4dVar.emoticon = tg2.h(this.J);
                        }
                    }
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(f6eVar, new RequestDelegate(this) { // from class: mi1
                        public final /* synthetic */ kj1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b5 = b3;
                            bw0 bw0Var2 = bw0Var;
                            kj1 kj1Var = this.b;
                            switch (b5) {
                                case 0:
                                    if (tLObject instanceof y1d) {
                                        kj1Var.getMessagesController().d4((y1d) tLObject, false);
                                    } else {
                                        kj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof y1d) {
                                        kj1Var.getMessagesController().d4((y1d) tLObject, false);
                                    } else {
                                        kj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof y1d) {
                                        kj1Var.getMessagesController().d4((y1d) tLObject, false);
                                    } else {
                                        kj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof y1d) {
                                        kj1Var.getMessagesController().d4((y1d) tLObject, false);
                                    } else {
                                        kj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                    dxb P0 = getMessagesController().P0(j3);
                    tg2.e(this.currentAccount).p(j5, this.J);
                    if (P0 != null) {
                        m4d m4dVar4 = this.J;
                        int i6 = P0.flags2;
                        if (m4dVar4 == null) {
                            P0.flags2 = i6 & (-129);
                            P0.wallpaper = null;
                        } else {
                            P0.flags2 = i6 | 128;
                            P0.wallpaper = m4dVar4;
                        }
                        getMessagesController().g4(P0);
                        ex7 notificationCenter = getNotificationCenter();
                        Object[] objArr = new Object[i3];
                        objArr[0] = P0;
                        objArr[1] = 0;
                        Boolean bool = Boolean.FALSE;
                        objArr[2] = bool;
                        objArr[b] = bool;
                        notificationCenter.k(ex7.V, objArr);
                    }
                } else {
                    j5 = j;
                }
                if (!gj3.a(this.y, this.H)) {
                    xud xudVar = new xud();
                    xudVar.channel = getMessagesController().j1(j3);
                    TLRPC.EmojiStatus emojiStatus = this.H;
                    if (emojiStatus == null || (emojiStatus instanceof TLRPC.TL_emojiStatusEmpty)) {
                        xudVar.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        O0.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        O0.flags2 &= -513;
                    } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                        TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
                        tL_inputEmojiStatusCollectible.collectible_id = tL_emojiStatusCollectible.collectible_id;
                        tL_inputEmojiStatusCollectible.flags = tL_emojiStatusCollectible.flags;
                        tL_inputEmojiStatusCollectible.until = tL_emojiStatusCollectible.until;
                        xudVar.emoji_status = tL_inputEmojiStatusCollectible;
                        O0.emoji_status = this.H;
                        O0.flags |= 512;
                    } else {
                        xudVar.emoji_status = emojiStatus;
                        O0.emoji_status = emojiStatus;
                        O0.flags |= 512;
                    }
                    getMessagesController().C5(j5, this.H);
                    iArr[0] = iArr[0] + 1;
                    final byte b5 = b;
                    getConnectionsManager().sendRequest(xudVar, new RequestDelegate(this) { // from class: mi1
                        public final /* synthetic */ kj1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b52 = b5;
                            bw0 bw0Var2 = bw0Var;
                            kj1 kj1Var = this.b;
                            switch (b52) {
                                case 0:
                                    if (tLObject instanceof y1d) {
                                        kj1Var.getMessagesController().d4((y1d) tLObject, false);
                                    } else {
                                        kj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof y1d) {
                                        kj1Var.getMessagesController().d4((y1d) tLObject, false);
                                    } else {
                                        kj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof y1d) {
                                        kj1Var.getMessagesController().d4((y1d) tLObject, false);
                                    } else {
                                        kj1Var.getClass();
                                    }
                                    bw0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof y1d) {
                                        kj1Var.getMessagesController().d4((y1d) tLObject, false);
                                    } else {
                                        kj1Var.getClass();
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
                    getMessagesController().f4(O0, false);
                    ex7 notificationCenter2 = getNotificationCenter();
                    int i7 = mk7.A5;
                    notificationCenter2.k(2, Integer.valueOf(TLObject.FLAG_19));
                    return;
                }
            }
        } else {
            iArr = iArr2;
            j = j6;
        }
        wud wudVar2 = new wud();
        wudVar2.channel = getMessagesController().j1(j7);
        wudVar2.for_profile = false;
        TLRPC.PeerColor peerColor2 = O0.color;
        if (peerColor2 == null) {
            peerColor2 = new TLRPC.TL_peerColor();
            O0.color = peerColor2;
            O0.flags2 |= 128;
        }
        int i8 = wudVar2.flags;
        wudVar2.flags = i8 | 4;
        int i9 = this.f;
        wudVar2.color = i9;
        int i10 = peerColor2.flags;
        b = 3;
        int i11 = i10 | 1;
        peerColor2.flags = i11;
        peerColor2.color = i9;
        z = true;
        j2 = j7;
        long j8 = this.n;
        if (j8 != 0) {
            wudVar2.flags = i8 | 5;
            wudVar2.background_emoji_id = j8;
            peerColor2.flags = i10 | 3;
            peerColor2.background_emoji_id = j8;
        } else {
            peerColor2.flags = i11 & (-3);
            peerColor2.background_emoji_id = 0L;
        }
        iArr[0] = iArr[0] + 1;
        getConnectionsManager().sendRequest(wudVar2, new RequestDelegate(this) { // from class: mi1
            public final /* synthetic */ kj1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b52 = b2;
                bw0 bw0Var2 = bw0Var;
                kj1 kj1Var = this.b;
                switch (b52) {
                    case 0:
                        if (tLObject instanceof y1d) {
                            kj1Var.getMessagesController().d4((y1d) tLObject, false);
                        } else {
                            kj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof y1d) {
                            kj1Var.getMessagesController().d4((y1d) tLObject, false);
                        } else {
                            kj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof y1d) {
                            kj1Var.getMessagesController().d4((y1d) tLObject, false);
                        } else {
                            kj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof y1d) {
                            kj1Var.getMessagesController().d4((y1d) tLObject, false);
                        } else {
                            kj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                }
            }
        });
        final byte b32 = 2;
        if (this.r == this.s) {
        }
        wud wudVar3 = new wud();
        j3 = j2;
        wudVar3.channel = getMessagesController().j1(j3);
        wudVar3.for_profile = z;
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
        getConnectionsManager().sendRequest(wudVar3, new RequestDelegate(this) { // from class: mi1
            public final /* synthetic */ kj1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b52 = b42;
                bw0 bw0Var2 = bw0Var;
                kj1 kj1Var = this.b;
                switch (b52) {
                    case 0:
                        if (tLObject instanceof y1d) {
                            kj1Var.getMessagesController().d4((y1d) tLObject, false);
                        } else {
                            kj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof y1d) {
                            kj1Var.getMessagesController().d4((y1d) tLObject, false);
                        } else {
                            kj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof y1d) {
                            kj1Var.getMessagesController().d4((y1d) tLObject, false);
                        } else {
                            kj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof y1d) {
                            kj1Var.getMessagesController().d4((y1d) tLObject, false);
                        } else {
                            kj1Var.getClass();
                        }
                        bw0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (tg2.t(this.I, this.J)) {
        }
        if (!gj3.a(this.y, this.H)) {
        }
        if (iArr[0] != 0) {
        }
    }

    public void J0() {
        ch9 ch9Var = new ch9(getParentActivity(), this.resourceProvider);
        this.Q = ch9Var;
        ch9Var.setSections(false);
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
        return (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && gj3.a(this.y, this.H) && tg2.t(this.I, this.J)) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        r7 c;
        mk7 messagesController = getMessagesController();
        long j = -this.a;
        bxb O0 = messagesController.O0(Long.valueOf(j));
        if (O0 != null) {
            int F = qe2.F(O0);
            this.f = F;
            this.e = F;
            long G = qe2.G(O0);
            this.n = G;
            this.h = G;
            int I = qe2.I(O0);
            this.s = I;
            this.r = I;
            long J = qe2.J(O0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = O0.emoji_status;
            this.H = emojiStatus;
            this.y = emojiStatus;
        }
        dxb P0 = getMessagesController().P0(j);
        if (P0 != null) {
            m4d m4dVar = P0.wallpaper;
            this.J = m4dVar;
            this.I = m4dVar;
            String h = tg2.h(m4dVar);
            if (h != null && h.length() == 0) {
                this.K = this.I;
            }
        }
        s8 s8Var = new s8(this, (byte) 22);
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setTitle(fj6.M0(2131752360, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(s8Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setTitle(fj6.M0(2131752360, null));
            this.actionBar.setActionBarMenuOnItemClick(s8Var);
        }
        ic9 ic9Var = new ic9(R.raw.sun_outline, nm.M(28.0f), nm.M(28.0f), true, null);
        this.O = ic9Var;
        ic9Var.h = true;
        if (this.N) {
            ic9Var.I(35);
            this.O.L(36);
        } else {
            ic9Var.L(0);
            this.O.I(0);
        }
        this.O.d0 = true;
        int u0 = yle.u0(yle.D9, this.resourceProvider);
        this.O.M(u0, "Sunny");
        this.O.M(u0, "Path 6");
        this.O.M(u0, "Path");
        this.O.M(u0, "Path 5");
        gva gvaVar2 = this.simpleActionBar;
        if (gvaVar2 != null) {
            mva E = gvaVar2.E();
            ic9 ic9Var2 = this.O;
            E.getClass();
            c = E.b(1, 0, null, ic9Var2, nm.M(48.0f), null);
        } else {
            c = this.actionBar.y().c(1, this.O);
        }
        this.P = c;
        FrameLayout frameLayout = new FrameLayout(context);
        r1();
        J0();
        if (this.d) {
            this.Q.setBackgroundColor(getThemedColor(yle.U6));
        } else {
            setHasOwnBackground(true);
            this.Q.setSectionsDrawBackground(true);
        }
        ch9 ch9Var = this.Q;
        xi1 xi1Var = new xi1(this);
        this.R = xi1Var;
        ch9Var.setAdapter(xi1Var);
        new pd5(3);
        this.Q.setLayoutManager(new xb6());
        frameLayout.addView(this.Q, euh.d(-1, -1.0f, ex7.D1, 0.0f, 0.0f, 0.0f, this.d ? 68.0f : 0.0f));
        this.Q.setOnItemClickListener(new k0(this, P0, (byte) 5));
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        this.Q.setItemAnimator(re3Var);
        w61 w61Var = new w61(this.resourceProvider, context, true);
        w61Var.setRoundRadius(24);
        this.T = w61Var;
        w61Var.i(fj6.M0(2131754171, null), false, true);
        this.T.setOnClickListener(new p81(this, (byte) 9));
        m1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        if (this.d) {
            ane.h(yle.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.S));
        }
        this.S.addView(this.T, euh.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.S, euh.e(-1, 68, 80));
        setBulletinDelegate(new tz(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public boolean d1() {
        return false;
    }

    @Override // ax7
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.v3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                l1((ujd) objArr[0]);
                return;
            }
            return;
        }
        if (i == ex7.Y2) {
            byte b = 1;
            if (((Boolean) objArr[1]).booleanValue()) {
                return;
            }
            getMessagesController().I0().a(j, new ni1(this, b));
            return;
        }
        if (i == ex7.A1 && j == ((Long) objArr[0]).longValue()) {
            lr5 lr5Var = this.parentLayout;
            if (lr5Var == null || lr5Var.getLastFragment() != this) {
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
    public final void e1(dxb dxbVar, View view, int i) {
        long j;
        long f;
        boolean z = view instanceof yi1;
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
                ule uleVar = this.resourceProvider;
                ni1 ni1Var = new ni1(this, (byte) 2);
                j75 j75Var = new j75((Object) this, (byte) 19);
                ujd ujdVar = this.c;
                int i2 = ig2.e2;
                w22 w22Var = new w22(parentActivity, this, false, false, false, uleVar);
                w22Var.Y0(fj6.M0(2131752062, null));
                bg2 bg2Var = new bg2();
                bg2Var.b = w22Var;
                bg2Var.c = ujdVar;
                bg2Var.d = uleVar;
                bg2Var.e = j75Var;
                bg2Var.a = j2;
                bg2Var.f = ni1Var;
                bg2Var.h = this;
                w22Var.g3 = bg2Var;
                w22Var.X0(1, false);
                w22Var.v0();
                w22Var.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                w22Var.show();
                return;
            }
            return;
        }
        if (i == this.n0) {
            if (dxbVar != null) {
                ek5 ek5Var = new ek5(-j2);
                ek5Var.r0(dxbVar);
                presentFragment(ek5Var);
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
                    ujd ujdVar2 = this.c;
                    if (ujdVar2 != null && ujdVar2.level < T0) {
                        i1(29);
                        return;
                    }
                    ek5 ek5Var2 = new ek5(-j2, 0);
                    ek5Var2.r0(dxbVar);
                    presentFragment(ek5Var2);
                    return;
                }
                yi1 yi1Var = (yi1) view;
                boolean z2 = i == this.j0;
                qi1 qi1Var = new qi1(this, i, view);
                int u0 = this.H instanceof TLRPC.TL_emojiStatusCollectible ? yle.u0(yle.p6, this.resourceProvider) : yi1Var.f;
                if (this.U == null) {
                    an anVar = yi1Var.c;
                    hba[] hbaVarArr = new hba[1];
                    boolean z3 = ((float) (yi1Var.getHeight() + yi1Var.getTop())) > ((float) this.Q.getMeasuredHeight()) / 2.0f;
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
                    yi1Var.f();
                    Rect rect = nm.Q;
                    rect.set(anVar.getBounds());
                    int M2 = z3 ? (nm.M(12.0f) + (-rect.centerY())) - min : (-(yi1Var.getHeight() - rect.centerY())) - nm.M(16.0f);
                    si1 si1Var = new si1(this, this, getParentActivity(), Integer.valueOf(rect.centerX() - (point.x - min2)), z2 ? z3 ? 10 : 9 : z3 ? 5 : 7, getResourceProvider(), z3 ? 24 : 16, u0, qi1Var, hbaVarArr);
                    si1Var.k1 = true;
                    si1Var.setSelected(j == 0 ? null : Long.valueOf(j));
                    si1Var.setSaveState(3);
                    si1Var.x(anVar, yi1Var);
                    ti1 ti1Var = new ti1(this, si1Var);
                    this.U = ti1Var;
                    hbaVarArr[0] = ti1Var;
                    ti1Var.showAsDropDown(yi1Var, 0, M2, 53);
                    hbaVarArr[0].a();
                    return;
                }
                return;
            }
            TLRPC.EmojiStatus emojiStatus = this.H;
            f = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id : gj3.f(emojiStatus);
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
    public final void f1(ki1 ki1Var) {
        int i;
        int i2;
        if (this.e != this.f) {
            l01 l01Var = getMessagesController().K3;
            ck7 g = l01Var == null ? null : l01Var.g(this.f);
            if (g != null && g.l(this.d) > this.b) {
                i = g.l(this.d);
                if (this.r != this.s) {
                    l01 l01Var2 = getMessagesController().L3;
                    ck7 g2 = l01Var2 != null ? l01Var2.g(this.s) : null;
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
                        if (!gj3.a(this.y, this.H) && R0() > this.b) {
                            i2 = !(this.H instanceof TLRPC.TL_emojiStatusCollectible) ? 26 : 25;
                        }
                        if (!tg2.t(this.I, this.J)) {
                            i2 = !TextUtils.isEmpty(tg2.h(this.J)) ? 22 : 23;
                        }
                        int i4 = i2;
                        if (getParentActivity() == null || getParentActivity() == null) {
                            return;
                        }
                        ri1 ri1Var = new ri1(this, getParentActivity(), i4, this.currentAccount, getResourceProvider(), i3);
                        ri1Var.n1(ki1Var);
                        ri1Var.m1(this.c, true);
                        long j = this.a;
                        ri1Var.o1(j);
                        bxb O0 = getMessagesController().O0(Long.valueOf(-j));
                        if (O0 != null) {
                            ri1Var.K2 = new a21(this, O0, b);
                        }
                        showDialog(ri1Var);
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
                if (!gj3.a(this.y, this.H)) {
                    if (!(this.H instanceof TLRPC.TL_emojiStatusCollectible)) {
                    }
                }
                if (!tg2.t(this.I, this.J)) {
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
        if (!gj3.a(this.y, this.H)) {
        }
        if (!tg2.t(this.I, this.J)) {
        }
        int i422 = i2;
        if (getParentActivity() == null) {
        }
    }

    public final void g1() {
        ule uleVar = this.resourceProvider;
        if (uleVar instanceof jj1) {
            kj1 kj1Var = ((jj1) uleVar).a;
            kj1Var.N = !kj1Var.N;
            kj1Var.s1();
            kj1Var.o1(false);
        } else {
            this.N = !this.N;
            s1();
        }
        j1(this.N, true);
        o1(false);
        yle.wm++;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        if (this.d) {
            return null;
        }
        return this.Q;
    }

    public final int h1() {
        int i = 0;
        if (this.e != this.f) {
            l01 l01Var = getMessagesController().K3;
            ck7 g = l01Var == null ? null : l01Var.g(this.f);
            if (g != null) {
                i = Math.max(0, g.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().r4.n2.f());
        }
        if (this.r != this.s) {
            l01 l01Var2 = getMessagesController().L3;
            ck7 g2 = l01Var2 != null ? l01Var2.g(this.s) : null;
            if (g2 != null) {
                i = Math.max(i, g2.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, V0());
        }
        if (!gj3.a(this.y, this.H)) {
            i = Math.max(i, R0());
        }
        return !tg2.t(this.I, this.J) ? Math.max(i, a1()) : i;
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
                ic9 ic9Var = this.O;
                ic9Var.L(z ? ic9Var.e[0] : 0);
                ic9 ic9Var2 = this.O;
                if (ic9Var2 != null) {
                    ic9Var2.start();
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
        String M0 = fj6.M0(2131752359, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131752358, null);
        alertDialog$Builder.g(fj6.M0(2131751292, null), new re(this) { // from class: pi1
            public final /* synthetic */ kj1 b;

            {
                this.b = this;
            }

            @Override // re
            public final void u(ze zeVar2, int i) {
                byte b2 = b;
                kj1 kj1Var = this.b;
                switch (b2) {
                    case 0:
                        kj1Var.finishFragment();
                        break;
                    default:
                        kj1Var.I0();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.j(fj6.M0(2131754169, null), new re(this) { // from class: pi1
            public final /* synthetic */ kj1 b;

            {
                this.b = this;
            }

            @Override // re
            public final void u(ze zeVar2, int i) {
                byte b22 = b2;
                kj1 kj1Var = this.b;
                switch (b22) {
                    case 0:
                        kj1Var.finishFragment();
                        break;
                    default:
                        kj1Var.I0();
                        break;
                }
            }
        });
        showDialog(zeVar);
        ane.X((TextView) zeVar.d(-2), yle.k7, getResourceProvider());
    }

    public final void l1(ujd ujdVar) {
        if (ujdVar != null) {
            bxb O0 = getMessagesController().O0(Long.valueOf(-this.a));
            this.c = ujdVar;
            int i = ujdVar.level;
            this.b = i;
            if (O0 != null) {
                O0.level = i;
            }
            xi1 xi1Var = this.R;
            if (xi1Var != null) {
                xi1Var.f();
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
            to2 to2Var = new to2(R.drawable.mini_switch_lock, 0);
            to2Var.n = 1;
            this.M.setSpan(to2Var, 0, 1, 33);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.M).append((CharSequence) fj6.G(h1, "BoostLevelRequired", new Object[0]));
        this.T.g(spannableStringBuilder, z);
    }

    public void o1(boolean z) {
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.updateColors();
        } else {
            this.actionBar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(yle.u8) : -1);
            this.actionBar.M((!this.d || this.s == -1) ? getThemedColor(yle.p8) : -1, false);
            this.actionBar.L(getThemedColor(yle.n8), false);
        }
        if (z) {
            return;
        }
        this.R.f();
        nm.e0(this.Q, new ao0(this));
        if (this.d) {
            this.S.setBackgroundColor(getThemedColor(yle.U6));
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
        getNotificationCenter().b(this, ex7.Y2);
        getNotificationCenter().b(this, ex7.v3);
        getNotificationCenter().b(this, ex7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.Y2);
        getNotificationCenter().n(this, ex7.v3);
        getNotificationCenter().n(this, ex7.A1);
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
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ex5 ex5Var = this.mSystemInsets;
        onInsets(ex5Var.a, ex5Var.b, ex5Var.c, ex5Var.d);
    }

    public final void p1(boolean z) {
        dc7 messageObject;
        View K0 = K0(this.W);
        View K02 = K0(this.X ? 1 : 0);
        View K03 = K0(this.Y);
        View K04 = K0(this.a0);
        if (K0 instanceof toe) {
            toe toeVar = (toe) K0;
            pd2[] cells = toeVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                pd2 pd2Var = cells[i];
                if (pd2Var != null && (messageObject = pd2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = tw8.e(this.L, this.currentAccount, this.J, this.N);
            this.L = e;
            toeVar.setOverrideBackground(e);
        }
        if (K02 instanceof ie8) {
            ((ie8) K02).a(this.f, z);
        } else if (K02 instanceof bj1) {
            ((bj1) K02).a(this.f, z);
        }
        if (K03 instanceof yi1) {
            yi1 yi1Var = (yi1) K03;
            yi1Var.a(this.currentAccount, this.f, true);
            yi1Var.c(this.n, false, z);
        }
        if (K04 instanceof ij1) {
            ij1 ij1Var = (ij1) K04;
            String h = tg2.h(this.J);
            if (h == null && this.J == null && this.K != null) {
                h = "❌";
            }
            ij1Var.a(h, z);
            ij1Var.setGalleryWallpaper(this.K);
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
        if (K0 instanceof dj1) {
            TLRPC.EmojiStatus emojiStatus = this.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                dj1 dj1Var = (dj1) K0;
                cj1 cj1Var = dj1Var.b;
                ck7 a = ck7.a(emojiStatus);
                cj1Var.c(a, true);
                dj1Var.a.c(a, true);
                cj1Var.d(((TLRPC.TL_emojiStatusCollectible) this.H).pattern_document_id, true, true);
            } else {
                dj1 dj1Var2 = (dj1) K0;
                cj1 cj1Var2 = dj1Var2.b;
                int i = this.s;
                cj1Var2.b(i, true);
                dj1Var2.a.b(dj1Var2.h.currentAccount, i, true);
                cj1Var2.d(this.x, false, true);
            }
            dj1 dj1Var3 = (dj1) K0;
            cj1 cj1Var3 = dj1Var3.b;
            cj1Var3.e(gj3.f(this.H), false, true);
            cj1Var3.a(this.f);
            dj1Var3.updateColors();
        }
        if (K02 instanceof ie8) {
            ((ie8) K02).a(this.s, true);
        } else if (K02 instanceof bj1) {
            ((bj1) K02).a(this.f, true);
        }
        if (K03 instanceof yi1) {
            yi1 yi1Var = (yi1) K03;
            yi1Var.a(this.currentAccount, this.s, false);
            yi1Var.c(this.x, false, true);
        }
        if (K04 instanceof yi1) {
            TLRPC.EmojiStatus emojiStatus2 = this.H;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((yi1) K04).b(ck7.a(emojiStatus2));
            } else {
                ((yi1) K04).a(this.currentAccount, this.s, false);
            }
            ((yi1) K04).c(gj3.f(this.H), gj3.A(this.H), true);
        }
        boolean z = K05 instanceof yi1;
        long j = this.a;
        if (z) {
            yi1 yi1Var2 = (yi1) K05;
            yi1Var2.a(this.currentAccount, this.s, false);
            dxb P0 = getMessagesController().P0(-j);
            if (P0 == null || (stickerSet2 = P0.emojiset) == null) {
                yi1Var2.c(0L, false, false);
            } else {
                yi1Var2.c(P0(stickerSet2), false, false);
            }
        }
        if (K06 instanceof yi1) {
            dxb P02 = getMessagesController().P0(-j);
            if (P02 == null || (stickerSet = P02.stickerset) == null) {
                ((yi1) K06).c(0L, false, false);
            } else {
                ((yi1) K06).d(O0(stickerSet));
            }
        }
        r1();
    }

    public void r1() {
        xi1 xi1Var;
        xi1 xi1Var2;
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
            if (!z && (xi1Var = this.R) != null) {
                xi1Var.i(10);
                this.R.g(this.g0);
            }
        } else {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (xi1Var2 = this.R) != null) {
                xi1Var2.s(i);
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
        wle i2;
        View K0;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (yle.Q0(string) == null || yle.Q0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (yle.Q0(string2) == null || !yle.Q0(string2).o()) {
            string2 = "Dark Blue";
        }
        xle xleVar = yle.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (xleVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            xle Q0 = !this.N ? yle.Q0(str2) : yle.Q0(str);
            this.v0.clear();
            String[] strArr = new String[1];
            String str3 = Q0.d;
            T0 = str3 == null ? yle.T0(null, str3, strArr) : yle.T0(new File(Q0.b), null, strArr);
            iArr = yle.Zl;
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
            this.C0.setColor(yle.u0(yle.X6, this.resourceProvider));
            this.L = tw8.e(this.L, this.currentAccount, this.J, this.N);
            K0 = K0(this.W);
            if (K0 instanceof toe) {
                return;
            }
            ((toe) K0).setOverrideBackground(this.L);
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
        iArr = yle.Zl;
        if (iArr != null) {
        }
        while (i < T0.size()) {
        }
        i2 = Q0.i(false);
        if (i2 != null) {
        }
        this.C0.setColor(yle.u0(yle.X6, this.resourceProvider));
        this.L = tw8.e(this.L, this.currentAccount, this.J, this.N);
        K0 = K0(this.W);
        if (K0 instanceof toe) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(ule uleVar) {
        this.u0 = uleVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public void i1(int i) {
    }
}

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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_channels_updateColor;
import org.telegram.tlgen.TLMethod_channels_updateEmojiStatus;
import org.telegram.tlgen.TLMethod_messages_setChatWallPaper;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class al1 extends e implements f38 {
    public final Drawable A0;
    public final Drawable B0;
    public final Paint C0;
    public TLRPC.EmojiStatus H;
    public TLRPC.WallPaper I;
    public TLRPC.WallPaper J;
    public TLRPC.WallPaper K;
    public Drawable L;
    public SpannableStringBuilder M;
    public boolean N;
    public vj9 O;
    public t7 P;
    public uo9 Q;
    public nk1 R;
    public FrameLayout S;
    public f81 T;
    public jk1 U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public int b0;
    public TL_stories.TL_premium_boostsStatus c;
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
    public kk1 q0;
    public int r;
    public float r0;
    public int s;
    public ValueAnimator s0;
    public boolean t0;
    public h8c u0;
    public final SparseIntArray v0;
    public long w;
    public final fh7 w0;
    public long x;
    public final fh7 x0;
    public TLRPC.EmojiStatus y;
    public final fh7 y0;
    public final fh7 z0;

    public al1(long j) {
        super(null);
        boolean o = l8c.I.o();
        this.N = o;
        this.V = 0;
        this.t0 = o;
        this.v0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.C0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(l8c.u0(l8c.X6, this.resourceProvider));
        this.A0 = a.b.getDrawable(R.drawable.msg_check_s).mutate();
        this.B0 = a.b.getDrawable(R.drawable.msg_halfcheck).mutate();
        this.a = j;
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
        if (N0 != null) {
            this.b = N0.level;
        }
        pq7.v1(this.currentAccount).H0().a(j, new x0(this, N0, (byte) 16));
        this.resourceProvider = new zk1(this);
        this.w0 = new fh7(0, false, false, this.resourceProvider);
        this.x0 = new fh7(0, false, true, this.resourceProvider);
        this.y0 = new fh7(0, true, false, this.resourceProvider);
        this.z0 = new fh7(0, true, true, this.resourceProvider);
    }

    public static void n1(View view) {
        if (view instanceof ok1) {
            ((ok1) view).updateColors();
            return;
        }
        if (view instanceof c5c) {
            ((c5c) view).updateColors();
        } else if (view instanceof rk1) {
            ((rk1) view).updateColors();
        } else if (view instanceof yk1) {
            ((yk1) view).updateColors();
        }
    }

    public final void G0() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        aVar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(l8c.u8) : -1);
        this.actionBar.L((!this.d || this.s == -1) ? getThemedColor(l8c.p8) : -1, false);
    }

    public void H0() {
        G0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(l8c.m8));
        }
        uo9 uo9Var = this.Q;
        if (uo9Var != null && this.d) {
            uo9Var.setBackgroundColor(getThemedColor(l8c.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(l8c.U6));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013b  */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0() {
        byte b;
        byte b2;
        byte b3;
        boolean z;
        TLRPC.PeerColor peerColor;
        int i;
        int i2;
        long j;
        ?? r13;
        if (this.c == null || this.T.U) {
            return;
        }
        int i3 = this.b;
        int h1 = h1();
        long j2 = this.a;
        byte b4 = 1;
        if (i3 < h1) {
            this.T.setLoading(true);
            getMessagesController().H0().b(j2, this.c, new ek1(this, b4));
            return;
        }
        int[] iArr = {0};
        final gx0 gx0Var = new gx0((Object) this, (Object) new boolean[]{false}, (Object) new int[]{0}, (Object) iArr, (byte) 2);
        long j3 = -j2;
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j3));
        if (N0 == null) {
            tk4.d("channel is null in ChannelColorAcitivity");
            ax2.v(null, 2131743325, d61.b0(this), R.raw.error, 36);
            return;
        }
        this.T.setLoading(true);
        if (this.e == this.f) {
            b = 3;
            if (this.h == this.n) {
                b2 = 3;
                z = true;
                b3 = 0;
                if (this.r == this.s || this.w != this.x) {
                    TLMethod_channels_updateColor tLMethod_channels_updateColor = new TLMethod_channels_updateColor();
                    tLMethod_channels_updateColor.channel = getMessagesController().i1(j3);
                    tLMethod_channels_updateColor.for_profile = z;
                    peerColor = N0.profile_color;
                    if (peerColor == null) {
                        peerColor = new TLRPC.TL_peerColor();
                        N0.profile_color = peerColor;
                        N0.flags2 |= 256;
                    }
                    i = this.s;
                    if (i < 0) {
                        tLMethod_channels_updateColor.flags |= 4;
                        tLMethod_channels_updateColor.color = i;
                        i2 = peerColor.flags | 1;
                        peerColor.flags = i2;
                        peerColor.color = i;
                    } else {
                        i2 = peerColor.flags & (-2);
                        peerColor.flags = i2;
                    }
                    j = this.x;
                    if (j == 0) {
                        tLMethod_channels_updateColor.flags |= 1;
                        tLMethod_channels_updateColor.background_emoji_id = j;
                        peerColor.flags = i2 | 2;
                        peerColor.background_emoji_id = j;
                    } else {
                        peerColor.flags = i2 & (-3);
                        peerColor.background_emoji_id = 0L;
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b5 = b2;
                    getConnectionsManager().sendRequest(tLMethod_channels_updateColor, new RequestDelegate(this) { // from class: ck1
                        public final /* synthetic */ al1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b6 = b5;
                            gx0 gx0Var2 = gx0Var;
                            al1 al1Var = this.b;
                            switch (b6) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        al1Var.getClass();
                                    }
                                    gx0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        al1Var.getClass();
                                    }
                                    gx0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        al1Var.getClass();
                                    }
                                    gx0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        al1Var.getClass();
                                    }
                                    gx0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                }
                if (!oj2.t(this.I, this.J)) {
                    TLMethod_messages_setChatWallPaper tLMethod_messages_setChatWallPaper = new TLMethod_messages_setChatWallPaper();
                    tLMethod_messages_setChatWallPaper.peer = getMessagesController().m1(j2);
                    TLRPC.WallPaper wallPaper = this.J;
                    if (wallPaper != null) {
                        boolean isEmpty = TextUtils.isEmpty(oj2.h(wallPaper));
                        int i4 = tLMethod_messages_setChatWallPaper.flags | 1;
                        if (isEmpty) {
                            tLMethod_messages_setChatWallPaper.flags = i4;
                            TLRPC.WallPaper wallPaper2 = this.J;
                            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
                                TLRPC.WallPaper wallPaper3 = this.J;
                                tL_inputWallPaper.id = wallPaper3.id;
                                tL_inputWallPaper.access_hash = wallPaper3.access_hash;
                                tLMethod_messages_setChatWallPaper.wallpaper = tL_inputWallPaper;
                            } else if (wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) {
                                TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                                tL_inputWallPaperNoFile.id = this.J.id;
                                tLMethod_messages_setChatWallPaper.wallpaper = tL_inputWallPaperNoFile;
                            }
                        } else {
                            tLMethod_messages_setChatWallPaper.flags = i4;
                            TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile2 = new TLRPC.TL_inputWallPaperNoFile();
                            tLMethod_messages_setChatWallPaper.wallpaper = tL_inputWallPaperNoFile2;
                            tL_inputWallPaperNoFile2.id = 0L;
                            tLMethod_messages_setChatWallPaper.flags |= 4;
                            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                            tLMethod_messages_setChatWallPaper.settings = tL_wallPaperSettings;
                            tL_wallPaperSettings.flags |= 128;
                            tL_wallPaperSettings.emoticon = oj2.h(this.J);
                        }
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b6 = b3;
                    getConnectionsManager().sendRequest(tLMethod_messages_setChatWallPaper, new RequestDelegate(this) { // from class: ck1
                        public final /* synthetic */ al1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b6;
                            gx0 gx0Var2 = gx0Var;
                            al1 al1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        al1Var.getClass();
                                    }
                                    gx0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        al1Var.getClass();
                                    }
                                    gx0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        al1Var.getClass();
                                    }
                                    gx0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        al1Var.getClass();
                                    }
                                    gx0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                    TLRPC.ChatFull O0 = getMessagesController().O0(j3);
                    oj2.e(this.currentAccount).p(j2, this.J);
                    if (O0 != null) {
                        TLRPC.WallPaper wallPaper4 = this.J;
                        int i5 = O0.flags2;
                        if (wallPaper4 == null) {
                            O0.flags2 = i5 & (-129);
                            O0.wallpaper = null;
                        } else {
                            O0.flags2 = i5 | 128;
                            O0.wallpaper = wallPaper4;
                        }
                        getMessagesController().g4(O0);
                        j38 notificationCenter = getNotificationCenter();
                        Boolean bool = Boolean.FALSE;
                        notificationCenter.k(j38.V, O0, 0, bool, bool);
                    }
                }
                if (km3.a(this.y, this.H)) {
                    TLMethod_channels_updateEmojiStatus tLMethod_channels_updateEmojiStatus = new TLMethod_channels_updateEmojiStatus();
                    tLMethod_channels_updateEmojiStatus.channel = getMessagesController().i1(j3);
                    TLRPC.EmojiStatus emojiStatus = this.H;
                    if (emojiStatus == null || (emojiStatus instanceof TLRPC.TL_emojiStatusEmpty)) {
                        tLMethod_channels_updateEmojiStatus.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        N0.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        N0.flags2 &= -513;
                    } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                        TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
                        tL_inputEmojiStatusCollectible.collectible_id = tL_emojiStatusCollectible.collectible_id;
                        tL_inputEmojiStatusCollectible.flags = tL_emojiStatusCollectible.flags;
                        tL_inputEmojiStatusCollectible.until = tL_emojiStatusCollectible.until;
                        tLMethod_channels_updateEmojiStatus.emoji_status = tL_inputEmojiStatusCollectible;
                        N0.emoji_status = this.H;
                        N0.flags |= 512;
                    } else {
                        tLMethod_channels_updateEmojiStatus.emoji_status = emojiStatus;
                        N0.emoji_status = emojiStatus;
                        N0.flags |= 512;
                    }
                    getMessagesController().C5(j2, this.H);
                    r13 = 0;
                    final byte b7 = 1;
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(tLMethod_channels_updateEmojiStatus, new RequestDelegate(this) { // from class: ck1
                        public final /* synthetic */ al1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b7;
                            gx0 gx0Var2 = gx0Var;
                            al1 al1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        al1Var.getClass();
                                    }
                                    gx0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        al1Var.getClass();
                                    }
                                    gx0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        al1Var.getClass();
                                    }
                                    gx0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        al1Var.getClass();
                                    }
                                    gx0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                } else {
                    r13 = 0;
                }
                if (iArr[r13] != 0) {
                    finishFragment();
                    this.T.setLoading(r13);
                    return;
                }
                getMessagesController().f4(N0, r13);
                j38 notificationCenter2 = getNotificationCenter();
                int i6 = pq7.A5;
                Object[] objArr = new Object[1];
                objArr[r13] = Integer.valueOf(TLObject.FLAG_19);
                notificationCenter2.k(2, objArr);
                return;
            }
        } else {
            b = 3;
        }
        TLMethod_channels_updateColor tLMethod_channels_updateColor2 = new TLMethod_channels_updateColor();
        tLMethod_channels_updateColor2.channel = getMessagesController().i1(j3);
        tLMethod_channels_updateColor2.for_profile = false;
        TLRPC.PeerColor peerColor2 = N0.color;
        if (peerColor2 == null) {
            peerColor2 = new TLRPC.TL_peerColor();
            N0.color = peerColor2;
            N0.flags2 |= 128;
        }
        int i7 = tLMethod_channels_updateColor2.flags;
        b2 = b;
        tLMethod_channels_updateColor2.flags = i7 | 4;
        int i8 = this.f;
        tLMethod_channels_updateColor2.color = i8;
        int i9 = peerColor2.flags;
        b3 = 0;
        int i10 = i9 | 1;
        peerColor2.flags = i10;
        peerColor2.color = i8;
        z = true;
        long j4 = this.n;
        if (j4 != 0) {
            tLMethod_channels_updateColor2.flags = i7 | 5;
            tLMethod_channels_updateColor2.background_emoji_id = j4;
            peerColor2.flags = i9 | 3;
            peerColor2.background_emoji_id = j4;
        } else {
            peerColor2.flags = i10 & (-3);
            peerColor2.background_emoji_id = 0L;
        }
        iArr[0] = iArr[0] + 1;
        final byte b8 = 2;
        getConnectionsManager().sendRequest(tLMethod_channels_updateColor2, new RequestDelegate(this) { // from class: ck1
            public final /* synthetic */ al1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b8;
                gx0 gx0Var2 = gx0Var;
                al1 al1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                        } else {
                            al1Var.getClass();
                        }
                        gx0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                        } else {
                            al1Var.getClass();
                        }
                        gx0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                        } else {
                            al1Var.getClass();
                        }
                        gx0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                        } else {
                            al1Var.getClass();
                        }
                        gx0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (this.r == this.s) {
        }
        TLMethod_channels_updateColor tLMethod_channels_updateColor3 = new TLMethod_channels_updateColor();
        tLMethod_channels_updateColor3.channel = getMessagesController().i1(j3);
        tLMethod_channels_updateColor3.for_profile = z;
        peerColor = N0.profile_color;
        if (peerColor == null) {
        }
        i = this.s;
        if (i < 0) {
        }
        j = this.x;
        if (j == 0) {
        }
        iArr[b3] = iArr[b3] + 1;
        final byte b52 = b2;
        getConnectionsManager().sendRequest(tLMethod_channels_updateColor3, new RequestDelegate(this) { // from class: ck1
            public final /* synthetic */ al1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b52;
                gx0 gx0Var2 = gx0Var;
                al1 al1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                        } else {
                            al1Var.getClass();
                        }
                        gx0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                        } else {
                            al1Var.getClass();
                        }
                        gx0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                        } else {
                            al1Var.getClass();
                        }
                        gx0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            al1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                        } else {
                            al1Var.getClass();
                        }
                        gx0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (!oj2.t(this.I, this.J)) {
        }
        if (km3.a(this.y, this.H)) {
        }
        if (iArr[r13] != 0) {
        }
    }

    public void J0() {
        uo9 uo9Var = new uo9(getParentActivity(), this.resourceProvider);
        this.Q = uo9Var;
        uo9Var.setSections(false);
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
        return getMessagesController().r4.v2.f();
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
        return getMessagesController().r4.m2.f();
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
        return getMessagesController().r4.l2.f();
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
        return getMessagesController().r4.u2.f();
    }

    public int b1() {
        return 2131752188;
    }

    public final boolean c1() {
        return (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && km3.a(this.y, this.H) && oj2.t(this.I, this.J)) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        t7 c;
        pq7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        if (N0 != null) {
            int F = hh2.F(N0);
            this.f = F;
            this.e = F;
            long G = hh2.G(N0);
            this.n = G;
            this.h = G;
            int I = hh2.I(N0);
            this.s = I;
            this.r = I;
            long J = hh2.J(N0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = N0.emoji_status;
            this.H = emojiStatus;
            this.y = emojiStatus;
        }
        TLRPC.ChatFull O0 = getMessagesController().O0(j);
        if (O0 != null) {
            TLRPC.WallPaper wallPaper = O0.wallpaper;
            this.J = wallPaper;
            this.I = wallPaper;
            String h = oj2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.K = this.I;
            }
        }
        u8 u8Var = new u8(this, (byte) 22);
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null) {
            v4bVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setTitle(xo6.M0(2131752360, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(u8Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setTitle(xo6.M0(2131752360, null));
            this.actionBar.setActionBarMenuOnItemClick(u8Var);
        }
        vj9 vj9Var = new vj9(R.raw.sun_outline, cn.M(28.0f), cn.M(28.0f), true, null);
        this.O = vj9Var;
        vj9Var.h = true;
        if (this.N) {
            vj9Var.I(35);
            this.O.L(36);
        } else {
            vj9Var.L(0);
            this.O.I(0);
        }
        this.O.d0 = true;
        int u0 = l8c.u0(l8c.D9, this.resourceProvider);
        this.O.M(u0, "Sunny");
        this.O.M(u0, "Path 6");
        this.O.M(u0, "Path");
        this.O.M(u0, "Path 5");
        v4b v4bVar2 = this.simpleActionBar;
        if (v4bVar2 != null) {
            b5b E = v4bVar2.E();
            vj9 vj9Var2 = this.O;
            E.getClass();
            c = E.b(1, 0, null, vj9Var2, cn.M(48.0f), null);
        } else {
            c = this.actionBar.y().c(1, this.O);
        }
        this.P = c;
        FrameLayout frameLayout = new FrameLayout(context);
        r1();
        J0();
        if (this.d) {
            this.Q.setBackgroundColor(getThemedColor(l8c.U6));
        } else {
            setHasOwnBackground(true);
            this.Q.setSectionsDrawBackground(true);
        }
        uo9 uo9Var = this.Q;
        nk1 nk1Var = new nk1(this);
        this.R = nk1Var;
        uo9Var.setAdapter(nk1Var);
        new ai5(3);
        this.Q.setLayoutManager(new di6());
        frameLayout.addView(this.Q, mgf.d(-1, -1.0f, j38.D1, 0.0f, 0.0f, 0.0f, this.d ? 68.0f : 0.0f));
        this.Q.setOnItemClickListener(new k0(this, O0, (byte) 5));
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        this.Q.setItemAnimator(th3Var);
        f81 f81Var = new f81(this.resourceProvider, context, true);
        f81Var.setRoundRadius(24);
        this.T = f81Var;
        f81Var.i(xo6.M0(2131754171, null), false, true);
        this.T.setOnClickListener(new z91(this, (byte) 9));
        m1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        if (this.d) {
            n9c.h(l8c.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.S));
        }
        this.S.addView(this.T, mgf.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.S, mgf.e(-1, 68, 80));
        setBulletinDelegate(new k00(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public boolean d1() {
        return false;
    }

    @Override // f38
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.v3;
        byte b = 2;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                l1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == j38.Y2) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return;
            }
            getMessagesController().H0().a(j, new ek1(this, b));
        } else if (i == j38.A1 && j == ((Long) objArr[0]).longValue()) {
            hx5 hx5Var = this.parentLayout;
            if (hx5Var == null || hx5Var.getLastFragment() != this) {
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
    public final void e1(TLRPC.ChatFull chatFull, View view, int i) {
        long j;
        long f;
        byte b = 0;
        if (!(view instanceof ok1)) {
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
                h8c h8cVar = this.resourceProvider;
                ek1 ek1Var = new ek1(this, b);
                qb5 qb5Var = new qb5(this);
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
                int i2 = cj2.e2;
                a52 a52Var = new a52(parentActivity, this, false, false, false, h8cVar);
                a52Var.Y0(xo6.M0(2131752062, null));
                a52Var.g3 = new si2(a52Var, tL_premium_boostsStatus, h8cVar, qb5Var, this.a, ek1Var, this);
                a52Var.X0(1, false);
                a52Var.u0();
                a52Var.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                a52Var.show();
                return;
            }
            return;
        }
        int i3 = this.n0;
        long j2 = this.a;
        if (i == i3) {
            if (chatFull != null) {
                yp5 yp5Var = new yp5(-j2);
                yp5Var.q0(chatFull);
                presentFragment(yp5Var);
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
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.c;
                    if (tL_premium_boostsStatus2 != null && tL_premium_boostsStatus2.level < T0) {
                        i1(29);
                        return;
                    }
                    yp5 yp5Var2 = new yp5(-j2, 0);
                    yp5Var2.q0(chatFull);
                    presentFragment(yp5Var2);
                    return;
                }
                ok1 ok1Var = (ok1) view;
                boolean z = i == this.j0;
                dk1 dk1Var = new dk1(this, i, view);
                int u0 = this.H instanceof TLRPC.TL_emojiStatusCollectible ? l8c.u0(l8c.p6, this.resourceProvider) : ok1Var.f;
                if (this.U == null) {
                    pn pnVar = ok1Var.c;
                    oja[] ojaVarArr = new oja[1];
                    boolean z2 = ((float) (ok1Var.getHeight() + ok1Var.getTop())) > ((float) this.Q.getMeasuredHeight()) / 2.0f;
                    float M = cn.M(330.0f);
                    Point point = cn.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(cn.M(324.0f), point.x * 0.95f);
                    Drawable[] drawableArr = pnVar.f;
                    Drawable drawable = drawableArr[1];
                    if (drawable != null) {
                        if (drawable instanceof rn) {
                            ((rn) drawable).n(pnVar);
                        }
                        drawableArr[1] = null;
                    }
                    pnVar.f();
                    ok1Var.f();
                    Rect rect = cn.Q;
                    rect.set(pnVar.getBounds());
                    int M2 = z2 ? (cn.M(12.0f) + (-rect.centerY())) - min : (-(ok1Var.getHeight() - rect.centerY())) - cn.M(16.0f);
                    ik1 ik1Var = new ik1(this, this, getParentActivity(), Integer.valueOf(rect.centerX() - (point.x - min2)), z ? z2 ? 10 : 9 : z2 ? 5 : 7, getResourceProvider(), z2 ? 24 : 16, u0, dk1Var, ojaVarArr);
                    ik1Var.k1 = true;
                    ik1Var.setSelected(j == 0 ? null : Long.valueOf(j));
                    ik1Var.setSaveState(3);
                    ik1Var.x(pnVar, ok1Var);
                    jk1 jk1Var = new jk1(this, ik1Var);
                    this.U = jk1Var;
                    ojaVarArr[0] = jk1Var;
                    jk1Var.showAsDropDown(ok1Var, 0, M2, 53);
                    ojaVarArr[0].a();
                    return;
                }
                return;
            }
            TLRPC.EmojiStatus emojiStatus = this.H;
            f = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id : km3.f(emojiStatus);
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
    public final void f1(ak1 ak1Var) {
        int i;
        int i2;
        if (this.e != this.f) {
            gq7 gq7Var = getMessagesController().K3;
            fq7 d = gq7Var == null ? null : gq7Var.d(this.f);
            if (d != null && d.l(this.d) > this.b) {
                i = d.l(this.d);
                if (this.r != this.s) {
                    gq7 gq7Var2 = getMessagesController().L3;
                    fq7 d2 = gq7Var2 != null ? gq7Var2.d(this.s) : null;
                    if (d2 != null && d2.l(this.d) > this.b) {
                        i = d2.l(this.d);
                        i2 = 24;
                        int i3 = i;
                        if (this.h != this.n && getMessagesController().r4.k2.f() > this.b) {
                            i2 = 27;
                        }
                        if (this.w != this.x && V0() > this.b) {
                            i2 = 28;
                        }
                        byte b = 26;
                        if (!km3.a(this.y, this.H) && R0() > this.b) {
                            i2 = !(this.H instanceof TLRPC.TL_emojiStatusCollectible) ? 26 : 25;
                        }
                        if (!oj2.t(this.I, this.J)) {
                            i2 = !TextUtils.isEmpty(oj2.h(this.J)) ? 22 : 23;
                        }
                        int i4 = i2;
                        if (getParentActivity() == null || getParentActivity() == null) {
                            return;
                        }
                        hk1 hk1Var = new hk1(this, getParentActivity(), i4, this.currentAccount, getResourceProvider(), i3);
                        hk1Var.n1(ak1Var);
                        hk1Var.m1(this.c, true);
                        long j = this.a;
                        hk1Var.o1(j);
                        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
                        if (N0 != null) {
                            hk1Var.K2 = new h31(this, N0, b);
                        }
                        showDialog(hk1Var);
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
                if (!km3.a(this.y, this.H)) {
                    if (!(this.H instanceof TLRPC.TL_emojiStatusCollectible)) {
                    }
                }
                if (!oj2.t(this.I, this.J)) {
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
        if (!km3.a(this.y, this.H)) {
        }
        if (!oj2.t(this.I, this.J)) {
        }
        int i422 = i2;
        if (getParentActivity() == null) {
        }
    }

    public final void g1() {
        h8c h8cVar = this.resourceProvider;
        if (h8cVar instanceof zk1) {
            al1 al1Var = ((zk1) h8cVar).a;
            al1Var.N = !al1Var.N;
            al1Var.s1();
            al1Var.o1(false);
        } else {
            this.N = !this.N;
            s1();
        }
        j1(this.N, true);
        o1(false);
        l8c.wm++;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        if (this.d) {
            return null;
        }
        return this.Q;
    }

    public final int h1() {
        int i = 0;
        if (this.e != this.f) {
            gq7 gq7Var = getMessagesController().K3;
            fq7 d = gq7Var == null ? null : gq7Var.d(this.f);
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().r4.k2.f());
        }
        if (this.r != this.s) {
            gq7 gq7Var2 = getMessagesController().L3;
            fq7 d2 = gq7Var2 != null ? gq7Var2.d(this.s) : null;
            if (d2 != null) {
                i = Math.max(i, d2.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, V0());
        }
        if (!km3.a(this.y, this.H)) {
            i = Math.max(i, R0());
        }
        return !oj2.t(this.I, this.J) ? Math.max(i, a1()) : i;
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
                vj9 vj9Var = this.O;
                vj9Var.L(z ? vj9Var.e[0] : 0);
                vj9 vj9Var2 = this.O;
                if (vj9Var2 != null) {
                    vj9Var2.start();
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
        String M0 = xo6.M0(2131752359, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131752358, null);
        alertDialog$Builder.g(xo6.M0(2131751292, null), new we(this) { // from class: gk1
            public final /* synthetic */ al1 b;

            {
                this.b = this;
            }

            @Override // we
            public final void y(ef efVar2, int i) {
                byte b2 = b;
                al1 al1Var = this.b;
                switch (b2) {
                    case 0:
                        al1Var.finishFragment();
                        break;
                    default:
                        al1Var.I0();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.j(xo6.M0(2131754169, null), new we(this) { // from class: gk1
            public final /* synthetic */ al1 b;

            {
                this.b = this;
            }

            @Override // we
            public final void y(ef efVar2, int i) {
                byte b22 = b2;
                al1 al1Var = this.b;
                switch (b22) {
                    case 0:
                        al1Var.finishFragment();
                        break;
                    default:
                        al1Var.I0();
                        break;
                }
            }
        });
        showDialog(efVar);
        n9c.X((TextView) efVar.d(-2), l8c.k7, getResourceProvider());
    }

    public final void l1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        if (tL_premium_boostsStatus != null) {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.a));
            this.c = tL_premium_boostsStatus;
            int i = tL_premium_boostsStatus.level;
            this.b = i;
            if (N0 != null) {
                N0.level = i;
            }
            nk1 nk1Var = this.R;
            if (nk1Var != null) {
                nk1Var.f();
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
            pr2 pr2Var = new pr2(R.drawable.mini_switch_lock, 0);
            pr2Var.n = 1;
            this.M.setSpan(pr2Var, 0, 1, 33);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.M).append((CharSequence) xo6.G(h1, "BoostLevelRequired", new Object[0]));
        this.T.g(spannableStringBuilder, z);
    }

    public void o1(boolean z) {
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null) {
            v4bVar.updateColors();
        } else {
            this.actionBar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(l8c.u8) : -1);
            this.actionBar.L((!this.d || this.s == -1) ? getThemedColor(l8c.p8) : -1, false);
            this.actionBar.K(getThemedColor(l8c.n8), false);
        }
        if (z) {
            return;
        }
        this.R.f();
        cn.e0(this.Q, new ap0(this));
        if (this.d) {
            this.S.setBackgroundColor(getThemedColor(l8c.U6));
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
        getNotificationCenter().b(this, j38.Y2);
        getNotificationCenter().b(this, j38.v3);
        getNotificationCenter().b(this, j38.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, j38.Y2);
        getNotificationCenter().n(this, j38.v3);
        getNotificationCenter().n(this, j38.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.d || this.S == null) {
            return;
        }
        int M = cn.M(68.0f) + i4;
        ViewGroup.LayoutParams layoutParams = this.S.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.S.setLayoutParams(layoutParams);
        }
        if (this.S.getPaddingLeft() != i || this.S.getPaddingRight() != i3 || this.S.getPaddingBottom() != i4) {
            this.S.setPadding(i, 0, i3, i4);
        }
        zi0.i(this.Q, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), cn.M(68.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            H0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        b36 b36Var = this.mSystemInsets;
        onInsets(b36Var.a, b36Var.b, b36Var.c, b36Var.d);
    }

    public final void p1(boolean z) {
        fi7 messageObject;
        View K0 = K0(this.W);
        View K02 = K0(this.X ? 1 : 0);
        View K03 = K0(this.Y);
        View K04 = K0(this.a0);
        if (K0 instanceof mbc) {
            mbc mbcVar = (mbc) K0;
            eg2[] cells = mbcVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                eg2 eg2Var = cells[i];
                if (eg2Var != null && (messageObject = eg2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = s39.e(this.L, this.currentAccount, this.J, this.N);
            this.L = e;
            mbcVar.setOverrideBackground(e);
        }
        if (K02 instanceof zk8) {
            ((zk8) K02).a(this.f, z);
        } else if (K02 instanceof rk1) {
            ((rk1) K02).a(this.f, z);
        }
        if (K03 instanceof ok1) {
            ok1 ok1Var = (ok1) K03;
            ok1Var.a(this.currentAccount, this.f, true);
            ok1Var.c(this.n, false, z);
        }
        if (K04 instanceof yk1) {
            yk1 yk1Var = (yk1) K04;
            String h = oj2.h(this.J);
            if (h == null && this.J == null && this.K != null) {
                h = "❌";
            }
            yk1Var.a(h, z);
            yk1Var.setGalleryWallpaper(this.K);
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
        if (K0 instanceof tk1) {
            TLRPC.EmojiStatus emojiStatus = this.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                tk1 tk1Var = (tk1) K0;
                sk1 sk1Var = tk1Var.b;
                fq7 a = fq7.a(emojiStatus);
                sk1Var.c(a, true);
                tk1Var.a.c(a, true);
                sk1Var.d(((TLRPC.TL_emojiStatusCollectible) this.H).pattern_document_id, true, true);
            } else {
                tk1 tk1Var2 = (tk1) K0;
                sk1 sk1Var2 = tk1Var2.b;
                int i = this.s;
                sk1Var2.b(i, true);
                tk1Var2.a.b(tk1Var2.h.currentAccount, i, true);
                sk1Var2.d(this.x, false, true);
            }
            tk1 tk1Var3 = (tk1) K0;
            sk1 sk1Var3 = tk1Var3.b;
            sk1Var3.e(km3.f(this.H), false, true);
            sk1Var3.a(this.f);
            tk1Var3.updateColors();
        }
        if (K02 instanceof zk8) {
            ((zk8) K02).a(this.s, true);
        } else if (K02 instanceof rk1) {
            ((rk1) K02).a(this.f, true);
        }
        if (K03 instanceof ok1) {
            ok1 ok1Var = (ok1) K03;
            ok1Var.a(this.currentAccount, this.s, false);
            ok1Var.c(this.x, false, true);
        }
        if (K04 instanceof ok1) {
            TLRPC.EmojiStatus emojiStatus2 = this.H;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((ok1) K04).b(fq7.a(emojiStatus2));
            } else {
                ((ok1) K04).a(this.currentAccount, this.s, false);
            }
            ((ok1) K04).c(km3.f(this.H), km3.A(this.H), true);
        }
        boolean z = K05 instanceof ok1;
        long j = this.a;
        if (z) {
            ok1 ok1Var2 = (ok1) K05;
            ok1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull O0 = getMessagesController().O0(-j);
            if (O0 == null || (stickerSet2 = O0.emojiset) == null) {
                ok1Var2.c(0L, false, false);
            } else {
                ok1Var2.c(P0(stickerSet2), false, false);
            }
        }
        if (K06 instanceof ok1) {
            TLRPC.ChatFull O02 = getMessagesController().O0(-j);
            if (O02 == null || (stickerSet = O02.stickerset) == null) {
                ((ok1) K06).c(0L, false, false);
            } else {
                ((ok1) K06).d(O0(stickerSet));
            }
        }
        r1();
    }

    public void r1() {
        nk1 nk1Var;
        nk1 nk1Var2;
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
            if (!z && (nk1Var = this.R) != null) {
                nk1Var.i(10);
                this.R.g(this.g0);
            }
        } else {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (nk1Var2 = this.R) != null) {
                nk1Var2.s(i);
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
        j8c i2;
        View K0;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (l8c.Q0(string) == null || l8c.Q0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (l8c.Q0(string2) == null || !l8c.Q0(string2).o()) {
            string2 = "Dark Blue";
        }
        k8c k8cVar = l8c.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (k8cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            k8c Q0 = !this.N ? l8c.Q0(str2) : l8c.Q0(str);
            this.v0.clear();
            String[] strArr = new String[1];
            String str3 = Q0.d;
            T0 = str3 == null ? l8c.T0(null, str3, strArr) : l8c.T0(new File(Q0.b), null, strArr);
            iArr = l8c.Zl;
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
            this.C0.setColor(l8c.u0(l8c.X6, this.resourceProvider));
            this.L = s39.e(this.L, this.currentAccount, this.J, this.N);
            K0 = K0(this.W);
            if (K0 instanceof mbc) {
                return;
            }
            ((mbc) K0).setOverrideBackground(this.L);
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
        iArr = l8c.Zl;
        if (iArr != null) {
        }
        while (i < T0.size()) {
        }
        i2 = Q0.i(false);
        if (i2 != null) {
        }
        this.C0.setColor(l8c.u0(l8c.X6, this.resourceProvider));
        this.L = s39.e(this.L, this.currentAccount, this.J, this.N);
        K0 = K0(this.W);
        if (K0 instanceof mbc) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(h8c h8cVar) {
        this.u0 = h8cVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public void i1(int i) {
    }
}

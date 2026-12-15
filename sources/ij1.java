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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class ij1 extends e implements nv7 {
    public TLRPC.EmojiStatus E;
    public TLRPC.WallPaper F;
    public TLRPC.WallPaper G;
    public TLRPC.WallPaper H;
    public Drawable I;
    public SpannableStringBuilder J;
    public boolean K;
    public db9 L;
    public t7 M;
    public dg9 N;
    public vi1 O;
    public FrameLayout P;
    public o61 Q;
    public ri1 R;
    public int S;
    public int T;
    public boolean U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public boolean b0;
    public TL_stories.TL_premium_boostsStatus c;
    public int c0;
    public boolean d;
    public int d0;
    public int e;
    public int e0;
    public int f;
    public int f0;
    public int g0;
    public long h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public e m0;
    public long n;
    public si1 n0;
    public float o0;
    public ValueAnimator p0;
    public boolean q0;
    public int r;
    public yxb r0;
    public int s;
    public final SparseIntArray s0;
    public final z97 t0;
    public final z97 u0;
    public final z97 v0;
    public long w;
    public final z97 w0;
    public long x;
    public final Drawable x0;
    public TLRPC.EmojiStatus y;
    public final Drawable y0;
    public final Paint z0;

    public ij1(long j) {
        super(null);
        boolean o = cyb.I.o();
        this.K = o;
        this.S = 0;
        this.q0 = o;
        this.s0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.z0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(cyb.u0(cyb.X6, this.resourceProvider));
        this.x0 = a.b.getDrawable(R.drawable.msg_check_s).mutate();
        this.y0 = a.b.getDrawable(R.drawable.msg_halfcheck).mutate();
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            this.b = M0.level;
        }
        lj7.s1(this.currentAccount).G0().a(j, new y0(this, M0, (byte) 15));
        this.resourceProvider = new hj1(this);
        this.t0 = new z97(0, false, false, this.resourceProvider);
        this.u0 = new z97(0, false, true, this.resourceProvider);
        this.v0 = new z97(0, true, false, this.resourceProvider);
        this.w0 = new z97(0, true, true, this.resourceProvider);
    }

    public static void g1(View view) {
        if (view instanceof wi1) {
            ((wi1) view).updateColors();
            return;
        }
        if (view instanceof wub) {
            ((wub) view).updateColors();
        } else if (view instanceof zi1) {
            ((zi1) view).updateColors();
        } else if (view instanceof gj1) {
            ((gj1) view).updateColors();
        }
    }

    public void A0() {
        z0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(cyb.m8));
        }
        dg9 dg9Var = this.N;
        if (dg9Var != null && this.d) {
            dg9Var.setBackgroundColor(getThemedColor(cyb.U6));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(cyb.U6));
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
    public final void B0() {
        byte b;
        byte b2;
        byte b3;
        boolean z;
        TLRPC.PeerColor peerColor;
        int i;
        int i2;
        long j;
        ?? r13;
        if (this.c == null || this.Q.R) {
            return;
        }
        int i3 = this.b;
        int a1 = a1();
        long j2 = this.a;
        byte b4 = 1;
        if (i3 < a1) {
            this.Q.setLoading(true);
            getMessagesController().G0().b(j2, this.c, new mi1(this, b4));
            return;
        }
        int[] iArr = {0};
        final tv0 tv0Var = new tv0((Object) this, (Object) new boolean[]{false}, (Object) new int[]{0}, (Object) iArr, (byte) 2);
        long j3 = -j2;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j3));
        if (M0 == null) {
            bg4.d("channel is null in ChannelColorAcitivity");
            zu2.u(null, 2131743437, m41.b0(this), R.raw.error, 36);
            return;
        }
        this.Q.setLoading(true);
        if (this.e == this.f) {
            b = 3;
            if (this.h == this.n) {
                b2 = 3;
                z = true;
                b3 = 0;
                if (this.r == this.s || this.w != this.x) {
                    TLRPC.TL_channels_updateColor tL_channels_updateColor = new TLRPC.TL_channels_updateColor();
                    tL_channels_updateColor.channel = getMessagesController().h1(j3);
                    tL_channels_updateColor.for_profile = z;
                    peerColor = M0.profile_color;
                    if (peerColor == null) {
                        peerColor = new TLRPC.TL_peerColor();
                        M0.profile_color = peerColor;
                        M0.flags2 |= 256;
                    }
                    i = this.s;
                    if (i < 0) {
                        tL_channels_updateColor.flags |= 4;
                        tL_channels_updateColor.color = i;
                        i2 = peerColor.flags | 1;
                        peerColor.flags = i2;
                        peerColor.color = i;
                    } else {
                        i2 = peerColor.flags & (-2);
                        peerColor.flags = i2;
                    }
                    j = this.x;
                    if (j == 0) {
                        tL_channels_updateColor.flags |= 1;
                        tL_channels_updateColor.background_emoji_id = j;
                        peerColor.flags = i2 | 2;
                        peerColor.background_emoji_id = j;
                    } else {
                        peerColor.flags = i2 & (-3);
                        peerColor.background_emoji_id = 0L;
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b5 = b2;
                    getConnectionsManager().sendRequest(tL_channels_updateColor, new RequestDelegate(this) { // from class: ki1
                        public final /* synthetic */ ij1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b6 = b5;
                            tv0 tv0Var2 = tv0Var;
                            ij1 ij1Var = this.b;
                            switch (b6) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ij1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ij1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ij1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ij1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                }
                if (!hh2.t(this.F, this.G)) {
                    TLRPC.TL_messages_setChatWallPaper tL_messages_setChatWallPaper = new TLRPC.TL_messages_setChatWallPaper();
                    tL_messages_setChatWallPaper.peer = getMessagesController().j1(j2);
                    TLRPC.WallPaper wallPaper = this.G;
                    if (wallPaper != null) {
                        boolean isEmpty = TextUtils.isEmpty(hh2.h(wallPaper));
                        int i4 = tL_messages_setChatWallPaper.flags | 1;
                        if (isEmpty) {
                            tL_messages_setChatWallPaper.flags = i4;
                            TLRPC.WallPaper wallPaper2 = this.G;
                            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
                                TLRPC.WallPaper wallPaper3 = this.G;
                                tL_inputWallPaper.id = wallPaper3.id;
                                tL_inputWallPaper.access_hash = wallPaper3.access_hash;
                                tL_messages_setChatWallPaper.wallpaper = tL_inputWallPaper;
                            } else if (wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) {
                                TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                                tL_inputWallPaperNoFile.id = this.G.id;
                                tL_messages_setChatWallPaper.wallpaper = tL_inputWallPaperNoFile;
                            }
                        } else {
                            tL_messages_setChatWallPaper.flags = i4;
                            TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile2 = new TLRPC.TL_inputWallPaperNoFile();
                            tL_messages_setChatWallPaper.wallpaper = tL_inputWallPaperNoFile2;
                            tL_inputWallPaperNoFile2.id = 0L;
                            tL_messages_setChatWallPaper.flags |= 4;
                            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                            tL_messages_setChatWallPaper.settings = tL_wallPaperSettings;
                            tL_wallPaperSettings.flags |= 128;
                            tL_wallPaperSettings.emoticon = hh2.h(this.G);
                        }
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b6 = b3;
                    getConnectionsManager().sendRequest(tL_messages_setChatWallPaper, new RequestDelegate(this) { // from class: ki1
                        public final /* synthetic */ ij1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b6;
                            tv0 tv0Var2 = tv0Var;
                            ij1 ij1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ij1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ij1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ij1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ij1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                    TLRPC.ChatFull N0 = getMessagesController().N0(j3);
                    hh2.e(this.currentAccount).p(j2, this.G);
                    if (N0 != null) {
                        TLRPC.WallPaper wallPaper4 = this.G;
                        int i5 = N0.flags2;
                        if (wallPaper4 == null) {
                            N0.flags2 = i5 & (-129);
                            N0.wallpaper = null;
                        } else {
                            N0.flags2 = i5 | 128;
                            N0.wallpaper = wallPaper4;
                        }
                        getMessagesController().c4(N0);
                        rv7 notificationCenter = getNotificationCenter();
                        Boolean bool = Boolean.FALSE;
                        notificationCenter.k(rv7.V, N0, 0, bool, bool);
                    }
                }
                if (si3.a(this.y, this.E)) {
                    TLRPC.TL_channels_updateEmojiStatus tL_channels_updateEmojiStatus = new TLRPC.TL_channels_updateEmojiStatus();
                    tL_channels_updateEmojiStatus.channel = getMessagesController().h1(j3);
                    TLRPC.EmojiStatus emojiStatus = this.E;
                    if (emojiStatus == null || (emojiStatus instanceof TLRPC.TL_emojiStatusEmpty)) {
                        tL_channels_updateEmojiStatus.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        M0.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        M0.flags2 &= -513;
                    } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                        TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
                        tL_inputEmojiStatusCollectible.collectible_id = tL_emojiStatusCollectible.collectible_id;
                        tL_inputEmojiStatusCollectible.flags = tL_emojiStatusCollectible.flags;
                        tL_inputEmojiStatusCollectible.until = tL_emojiStatusCollectible.until;
                        tL_channels_updateEmojiStatus.emoji_status = tL_inputEmojiStatusCollectible;
                        M0.emoji_status = this.E;
                        M0.flags |= 512;
                    } else {
                        tL_channels_updateEmojiStatus.emoji_status = emojiStatus;
                        M0.emoji_status = emojiStatus;
                        M0.flags |= 512;
                    }
                    getMessagesController().y5(j2, this.E);
                    r13 = 0;
                    final byte b7 = 1;
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(tL_channels_updateEmojiStatus, new RequestDelegate(this) { // from class: ki1
                        public final /* synthetic */ ij1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b7;
                            tv0 tv0Var2 = tv0Var;
                            ij1 ij1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ij1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ij1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ij1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ij1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                } else {
                    r13 = 0;
                }
                if (iArr[r13] != 0) {
                    finishFragment();
                    this.Q.setLoading(r13);
                    return;
                }
                getMessagesController().b4(M0, r13);
                rv7 notificationCenter2 = getNotificationCenter();
                int i6 = lj7.w5;
                Object[] objArr = new Object[1];
                objArr[r13] = Integer.valueOf(TLObject.FLAG_19);
                notificationCenter2.k(2, objArr);
                return;
            }
        } else {
            b = 3;
        }
        TLRPC.TL_channels_updateColor tL_channels_updateColor2 = new TLRPC.TL_channels_updateColor();
        tL_channels_updateColor2.channel = getMessagesController().h1(j3);
        tL_channels_updateColor2.for_profile = false;
        TLRPC.PeerColor peerColor2 = M0.color;
        if (peerColor2 == null) {
            peerColor2 = new TLRPC.TL_peerColor();
            M0.color = peerColor2;
            M0.flags2 |= 128;
        }
        int i7 = tL_channels_updateColor2.flags;
        b2 = b;
        tL_channels_updateColor2.flags = i7 | 4;
        int i8 = this.f;
        tL_channels_updateColor2.color = i8;
        int i9 = peerColor2.flags;
        b3 = 0;
        int i10 = i9 | 1;
        peerColor2.flags = i10;
        peerColor2.color = i8;
        z = true;
        long j4 = this.n;
        if (j4 != 0) {
            tL_channels_updateColor2.flags = i7 | 5;
            tL_channels_updateColor2.background_emoji_id = j4;
            peerColor2.flags = i9 | 3;
            peerColor2.background_emoji_id = j4;
        } else {
            peerColor2.flags = i10 & (-3);
            peerColor2.background_emoji_id = 0L;
        }
        iArr[0] = iArr[0] + 1;
        final byte b8 = 2;
        getConnectionsManager().sendRequest(tL_channels_updateColor2, new RequestDelegate(this) { // from class: ki1
            public final /* synthetic */ ij1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b8;
                tv0 tv0Var2 = tv0Var;
                ij1 ij1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ij1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ij1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ij1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ij1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (this.r == this.s) {
        }
        TLRPC.TL_channels_updateColor tL_channels_updateColor3 = new TLRPC.TL_channels_updateColor();
        tL_channels_updateColor3.channel = getMessagesController().h1(j3);
        tL_channels_updateColor3.for_profile = z;
        peerColor = M0.profile_color;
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
        getConnectionsManager().sendRequest(tL_channels_updateColor3, new RequestDelegate(this) { // from class: ki1
            public final /* synthetic */ ij1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b52;
                tv0 tv0Var2 = tv0Var;
                ij1 ij1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ij1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ij1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ij1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            ij1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ij1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (!hh2.t(this.F, this.G)) {
        }
        if (si3.a(this.y, this.E)) {
        }
        if (iArr[r13] != 0) {
        }
    }

    public void C0() {
        dg9 dg9Var = new dg9(getParentActivity(), this.resourceProvider);
        this.N = dg9Var;
        dg9Var.setSections(false);
    }

    public final View D0(int i) {
        for (int i2 = 0; i2 < this.N.getChildCount(); i2++) {
            View childAt = this.N.getChildAt(i2);
            this.N.getClass();
            if (RecyclerView.T(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    public int E0() {
        return getMessagesController().n4.p2.f();
    }

    public int F0() {
        return 0;
    }

    public int G0() {
        return 0;
    }

    public final TLRPC.Document H0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null && stickerSet.thumb_document_id == 0) {
            TLRPC.TL_messages_stickerSet a0 = getMediaDataController().a0(stickerSet);
            if (!a0.documents.isEmpty()) {
                return a0.documents.get(0);
            }
        }
        return null;
    }

    public final long I0(TLRPC.StickerSet stickerSet) {
        if (stickerSet == null) {
            return 0L;
        }
        long j = stickerSet.thumb_document_id;
        if (j == 0) {
            TLRPC.TL_messages_stickerSet a0 = getMediaDataController().a0(stickerSet);
            if (!a0.documents.isEmpty()) {
                return a0.documents.get(0).id;
            }
        }
        return j;
    }

    public int J0() {
        return 2131752378;
    }

    public int K0() {
        return getMessagesController().n4.g2.f();
    }

    public int L0() {
        return 2131752379;
    }

    public int M0() {
        return 0;
    }

    public int N0() {
        return 3;
    }

    public int O0() {
        return getMessagesController().n4.f2.f();
    }

    public int P0() {
        return 2131752284;
    }

    public int Q0() {
        return 0;
    }

    public int R0() {
        return 0;
    }

    public int S0() {
        return 2131752222;
    }

    public int T0() {
        return getMessagesController().n4.o2.f();
    }

    public int U0() {
        return 2131752223;
    }

    public final boolean V0() {
        return (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && si3.a(this.y, this.E) && hh2.t(this.F, this.G)) ? false : true;
    }

    public boolean W0() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X0(TLRPC.ChatFull chatFull, View view, int i) {
        long j;
        long f;
        byte b = 0;
        if (!(view instanceof wi1)) {
            if (i == this.f0) {
                this.s = -1;
                this.x = 0L;
                if (this.E instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.E = null;
                }
                j1();
                f1(true);
                k1();
                h1(true);
                return;
            }
            if (i == this.Y) {
                Activity parentActivity = getParentActivity();
                yxb yxbVar = this.resourceProvider;
                mi1 mi1Var = new mi1(this, b);
                pv2 pv2Var = new pv2(this);
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
                int i2 = vg2.b2;
                b32 b32Var = new b32(parentActivity, this, false, false, false, yxbVar);
                b32Var.Y0(hi6.M0(2131752098, null));
                b32Var.d3 = new mg2(b32Var, tL_premium_boostsStatus, yxbVar, pv2Var, this.a, mi1Var, this);
                b32Var.X0(1, false);
                b32Var.v0();
                b32Var.p1.getClass();
                ChatAttachAlertPhotoLayout.E0();
                b32Var.show();
                return;
            }
            return;
        }
        int i3 = this.k0;
        long j2 = this.a;
        if (i == i3) {
            if (chatFull != null) {
                wj5 wj5Var = new wj5(-j2);
                wj5Var.k0(chatFull);
                presentFragment(wj5Var);
                return;
            }
            return;
        }
        if (i == this.V) {
            f = this.n;
        } else if (i == this.d0) {
            f = this.x;
        } else {
            if (i != this.g0) {
                j = 0;
                if (i != this.i0) {
                    int M0 = M0();
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.c;
                    if (tL_premium_boostsStatus2 != null && tL_premium_boostsStatus2.level < M0) {
                        b1(29);
                        return;
                    }
                    wj5 wj5Var2 = new wj5(-j2, 0);
                    wj5Var2.k0(chatFull);
                    presentFragment(wj5Var2);
                    return;
                }
                wi1 wi1Var = (wi1) view;
                boolean z = i == this.g0;
                li1 li1Var = new li1(this, i, view);
                int u0 = this.E instanceof TLRPC.TL_emojiStatusCollectible ? cyb.u0(cyb.p6, this.resourceProvider) : wi1Var.f;
                if (this.R == null) {
                    om omVar = wi1Var.c;
                    baa[] baaVarArr = new baa[1];
                    boolean z2 = ((float) (wi1Var.getHeight() + wi1Var.getTop())) > ((float) this.N.getMeasuredHeight()) / 2.0f;
                    float M = bm.M(330.0f);
                    Point point = bm.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                    Drawable[] drawableArr = omVar.f;
                    Drawable drawable = drawableArr[1];
                    if (drawable != null) {
                        if (drawable instanceof qm) {
                            ((qm) drawable).n(omVar);
                        }
                        drawableArr[1] = null;
                    }
                    omVar.f();
                    wi1Var.f();
                    Rect rect = bm.Q;
                    rect.set(omVar.getBounds());
                    int M2 = z2 ? (bm.M(12.0f) + (-rect.centerY())) - min : (-(wi1Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                    qi1 qi1Var = new qi1(this, this, getParentActivity(), Integer.valueOf(rect.centerX() - (point.x - min2)), z ? z2 ? 10 : 9 : z2 ? 5 : 7, getResourceProvider(), z2 ? 24 : 16, u0, li1Var, baaVarArr);
                    qi1Var.h1 = true;
                    qi1Var.setSelected(j == 0 ? null : Long.valueOf(j));
                    qi1Var.setSaveState(3);
                    qi1Var.y(omVar, wi1Var);
                    ri1 ri1Var = new ri1(this, qi1Var);
                    this.R = ri1Var;
                    baaVarArr[0] = ri1Var;
                    ri1Var.showAsDropDown(wi1Var, 0, M2, 53);
                    baaVarArr[0].a();
                    return;
                }
                return;
            }
            TLRPC.EmojiStatus emojiStatus = this.E;
            f = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id : si3.f(emojiStatus);
        }
        j = f;
        if (i != this.i0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y0(ii1 ii1Var) {
        int i;
        int i2;
        if (this.e != this.f) {
            bj7 bj7Var = getMessagesController().H3;
            aj7 d = bj7Var == null ? null : bj7Var.d(this.f);
            if (d != null && d.l(this.d) > this.b) {
                i = d.l(this.d);
                byte b = 24;
                if (this.r != this.s) {
                    bj7 bj7Var2 = getMessagesController().I3;
                    aj7 d2 = bj7Var2 != null ? bj7Var2.d(this.s) : null;
                    if (d2 != null && d2.l(this.d) > this.b) {
                        i = d2.l(this.d);
                        i2 = 24;
                        int i3 = i;
                        if (this.h != this.n && getMessagesController().n4.e2.f() > this.b) {
                            i2 = 27;
                        }
                        if (this.w != this.x && O0() > this.b) {
                            i2 = 28;
                        }
                        if (!si3.a(this.y, this.E) && K0() > this.b) {
                            i2 = !(this.E instanceof TLRPC.TL_emojiStatusCollectible) ? 26 : 25;
                        }
                        if (!hh2.t(this.F, this.G)) {
                            i2 = !TextUtils.isEmpty(hh2.h(this.G)) ? 22 : 23;
                        }
                        int i4 = i2;
                        if (getParentActivity() == null || getParentActivity() == null) {
                            return;
                        }
                        pi1 pi1Var = new pi1(this, getParentActivity(), i4, this.currentAccount, getResourceProvider(), i3);
                        pi1Var.m1(ii1Var);
                        pi1Var.l1(this.c, true);
                        long j = this.a;
                        pi1Var.n1(j);
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                        if (M0 != null) {
                            pi1Var.H2 = new i41(this, M0, b);
                        }
                        showDialog(pi1Var);
                        this.Q.setLoading(false);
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
                if (!si3.a(this.y, this.E)) {
                    if (!(this.E instanceof TLRPC.TL_emojiStatusCollectible)) {
                    }
                }
                if (!hh2.t(this.F, this.G)) {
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
        byte b2 = 24;
        if (this.r != this.s) {
        }
        i2 = 20;
        int i322 = i;
        if (this.h != this.n) {
        }
        if (this.w != this.x) {
        }
        if (!si3.a(this.y, this.E)) {
        }
        if (!hh2.t(this.F, this.G)) {
        }
        int i422 = i2;
        if (getParentActivity() == null) {
        }
    }

    public final void Z0() {
        yxb yxbVar = this.resourceProvider;
        if (yxbVar instanceof hj1) {
            ij1 ij1Var = ((hj1) yxbVar).a;
            ij1Var.K = !ij1Var.K;
            ij1Var.l1();
            ij1Var.h1(false);
        } else {
            this.K = !this.K;
            l1();
        }
        c1(this.K, true);
        h1(false);
        cyb.wm++;
    }

    public final int a1() {
        int i = 0;
        if (this.e != this.f) {
            bj7 bj7Var = getMessagesController().H3;
            aj7 d = bj7Var == null ? null : bj7Var.d(this.f);
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().n4.e2.f());
        }
        if (this.r != this.s) {
            bj7 bj7Var2 = getMessagesController().I3;
            aj7 d2 = bj7Var2 != null ? bj7Var2.d(this.s) : null;
            if (d2 != null) {
                i = Math.max(i, d2.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, O0());
        }
        if (!si3.a(this.y, this.E)) {
            i = Math.max(i, K0());
        }
        return !hh2.t(this.F, this.G) ? Math.max(i, T0()) : i;
    }

    public final void c1(boolean z, boolean z2) {
        if (this.q0 != z) {
            this.q0 = z;
            if (z2) {
                db9 db9Var = this.L;
                db9Var.L(z ? db9Var.e[0] : 0);
                db9 db9Var2 = this.L;
                if (db9Var2 != null) {
                    db9Var2.start();
                    return;
                }
                return;
            }
            int i = z ? this.L.e[0] - 1 : 0;
            this.L.J(i, false, true);
            this.L.L(i);
            t7 t7Var = this.M;
            if (t7Var != null) {
                t7Var.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        t7 c;
        lj7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (M0 != null) {
            int F = bf2.F(M0);
            this.f = F;
            this.e = F;
            long G = bf2.G(M0);
            this.n = G;
            this.h = G;
            int I = bf2.I(M0);
            this.s = I;
            this.r = I;
            long J = bf2.J(M0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = M0.emoji_status;
            this.E = emojiStatus;
            this.y = emojiStatus;
        }
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            TLRPC.WallPaper wallPaper = N0.wallpaper;
            this.G = wallPaper;
            this.F = wallPaper;
            String h = hh2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.H = this.F;
            }
        }
        u8 u8Var = new u8(this, (byte) 22);
        bva bvaVar = this.simpleActionBar;
        if (bvaVar != null) {
            bvaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setTitle(hi6.M0(2131752395, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(u8Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setTitle(hi6.M0(2131752395, null));
            this.actionBar.setActionBarMenuOnItemClick(u8Var);
        }
        db9 db9Var = new db9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
        this.L = db9Var;
        db9Var.h = true;
        if (this.K) {
            db9Var.I(35);
            this.L.L(36);
        } else {
            db9Var.L(0);
            this.L.I(0);
        }
        this.L.a0 = true;
        int u0 = cyb.u0(cyb.D9, this.resourceProvider);
        this.L.M(u0, "Sunny");
        this.L.M(u0, "Path 6");
        this.L.M(u0, "Path");
        this.L.M(u0, "Path 5");
        bva bvaVar2 = this.simpleActionBar;
        if (bvaVar2 != null) {
            hva D = bvaVar2.D();
            db9 db9Var2 = this.L;
            D.getClass();
            c = D.b(1, 0, null, db9Var2, bm.M(48.0f), null);
        } else {
            c = this.actionBar.x().c(1, this.L);
        }
        this.M = c;
        FrameLayout frameLayout = new FrameLayout(context);
        k1();
        C0();
        if (this.d) {
            this.N.setBackgroundColor(getThemedColor(cyb.U6));
        } else {
            setHasOwnBackground(true);
            this.N.setSectionsDrawBackground(true);
        }
        dg9 dg9Var = this.N;
        vi1 vi1Var = new vi1(this);
        this.O = vi1Var;
        dg9Var.setAdapter(vi1Var);
        new ac5(3);
        this.N.setLayoutManager(new nb6());
        frameLayout.addView(this.N, h3f.d(-1, -1.0f, rv7.D1, 0.0f, 0.0f, 0.0f, this.d ? 68.0f : 0.0f));
        byte b = 5;
        this.N.setOnItemClickListener(new l0(this, N0, b));
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.N.setItemAnimator(ve3Var);
        o61 o61Var = new o61(this.resourceProvider, context, true);
        o61Var.setRoundRadius(24);
        this.Q = o61Var;
        o61Var.i(hi6.M0(2131754203, null), false, true);
        this.Q.setOnClickListener(new x81(this, (byte) 8));
        f1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P = frameLayout2;
        if (this.d) {
            ezb.h(cyb.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.P));
        }
        this.P.addView(this.Q, h3f.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.P, h3f.e(-1, 68, 80));
        setBulletinDelegate(new dz(this, b));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d1() {
        if (getVisibleDialog() != null) {
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = hi6.M0(2131752394, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131752393, null);
        alertDialog$Builder.g(hi6.M0(2131751328, null), new vd(this) { // from class: oi1
            public final /* synthetic */ ij1 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void o(de deVar2, int i) {
                byte b2 = b;
                ij1 ij1Var = this.b;
                switch (b2) {
                    case 0:
                        ij1Var.finishFragment();
                        break;
                    default:
                        ij1Var.B0();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.j(hi6.M0(2131754201, null), new vd(this) { // from class: oi1
            public final /* synthetic */ ij1 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void o(de deVar2, int i) {
                byte b22 = b2;
                ij1 ij1Var = this.b;
                switch (b22) {
                    case 0:
                        ij1Var.finishFragment();
                        break;
                    default:
                        ij1Var.B0();
                        break;
                }
            }
        });
        showDialog(deVar);
        ezb.X((TextView) deVar.d(-2), cyb.k7, getResourceProvider());
    }

    @Override // nv7
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.s3;
        byte b = 2;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                e1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == rv7.Y2) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return;
            }
            getMessagesController().G0().a(j, new mi1(this, b));
        } else if (i == rv7.A1 && j == ((Long) objArr[0]).longValue()) {
            fr5 fr5Var = this.parentLayout;
            if (fr5Var == null || fr5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    public final void e1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        if (tL_premium_boostsStatus != null) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.a));
            this.c = tL_premium_boostsStatus;
            int i = tL_premium_boostsStatus.level;
            this.b = i;
            if (M0 != null) {
                M0.level = i;
            }
            vi1 vi1Var = this.O;
            if (vi1Var != null) {
                vi1Var.f();
            }
            f1(true);
        }
    }

    public void f1(boolean z) {
        if (this.Q == null || this.c == null) {
            return;
        }
        int a1 = a1();
        if (this.b >= a1) {
            this.Q.g(null, z);
            return;
        }
        if (this.J == null) {
            this.J = new SpannableStringBuilder("l");
            ip2 ip2Var = new ip2(R.drawable.mini_switch_lock, 0);
            ip2Var.n = 1;
            this.J.setSpan(ip2Var, 0, 1, 33);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.J).append((CharSequence) hi6.G(a1, "BoostLevelRequired", new Object[0]));
        this.Q.g(spannableStringBuilder, z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        if (this.d) {
            return null;
        }
        return this.N;
    }

    public void h1(boolean z) {
        bva bvaVar = this.simpleActionBar;
        if (bvaVar != null) {
            bvaVar.updateColors();
        } else {
            this.actionBar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(cyb.u8) : -1);
            this.actionBar.L((!this.d || this.s == -1) ? getThemedColor(cyb.p8) : -1, false);
            this.actionBar.K(getThemedColor(cyb.n8), false);
        }
        if (z) {
            return;
        }
        this.O.f();
        bm.e0(this.N, new jn0(this));
        if (this.d) {
            this.P.setBackgroundColor(getThemedColor(cyb.U6));
        }
        this.Q.updateColors();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void i1(boolean z) {
        ab7 messageObject;
        View D0 = D0(this.T);
        View D02 = D0(this.U ? 1 : 0);
        View D03 = D0(this.V);
        View D04 = D0(this.X);
        if (D0 instanceof b1c) {
            b1c b1cVar = (b1c) D0;
            yd2[] cells = b1cVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                yd2 yd2Var = cells[i];
                if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = jv8.e(this.I, this.currentAccount, this.G, this.K);
            this.I = e;
            b1cVar.setOverrideBackground(e);
        }
        if (D02 instanceof tc8) {
            ((tc8) D02).a(this.f, z);
        } else if (D02 instanceof zi1) {
            ((zi1) D02).a(this.f, z);
        }
        if (D03 instanceof wi1) {
            wi1 wi1Var = (wi1) D03;
            wi1Var.a(this.currentAccount, this.f, true);
            wi1Var.c(this.n, false, z);
        }
        if (D04 instanceof gj1) {
            gj1 gj1Var = (gj1) D04;
            String h = hh2.h(this.G);
            if (h == null && this.G == null && this.H != null) {
                h = "❌";
            }
            gj1Var.a(h, z);
            gj1Var.setGalleryWallpaper(this.H);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return !this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !V0() || this.b < a1();
    }

    public final void j1() {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        View D0 = D0(this.a0);
        View D02 = D0(this.c0);
        View D03 = D0(this.d0);
        View D04 = D0(this.g0);
        View D05 = D0(this.i0);
        View D06 = D0(this.k0);
        if (D0 instanceof bj1) {
            TLRPC.EmojiStatus emojiStatus = this.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                bj1 bj1Var = (bj1) D0;
                aj1 aj1Var = bj1Var.b;
                aj7 a = aj7.a(emojiStatus);
                aj1Var.c(a, true);
                bj1Var.a.c(a, true);
                aj1Var.d(((TLRPC.TL_emojiStatusCollectible) this.E).pattern_document_id, true, true);
            } else {
                bj1 bj1Var2 = (bj1) D0;
                aj1 aj1Var2 = bj1Var2.b;
                int i = this.s;
                aj1Var2.b(i, true);
                bj1Var2.a.b(bj1Var2.h.currentAccount, i, true);
                aj1Var2.d(this.x, false, true);
            }
            bj1 bj1Var3 = (bj1) D0;
            aj1 aj1Var3 = bj1Var3.b;
            aj1Var3.e(si3.f(this.E), false, true);
            aj1Var3.a(this.f);
            bj1Var3.updateColors();
        }
        if (D02 instanceof tc8) {
            ((tc8) D02).a(this.s, true);
        } else if (D02 instanceof zi1) {
            ((zi1) D02).a(this.f, true);
        }
        if (D03 instanceof wi1) {
            wi1 wi1Var = (wi1) D03;
            wi1Var.a(this.currentAccount, this.s, false);
            wi1Var.c(this.x, false, true);
        }
        if (D04 instanceof wi1) {
            TLRPC.EmojiStatus emojiStatus2 = this.E;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((wi1) D04).b(aj7.a(emojiStatus2));
            } else {
                ((wi1) D04).a(this.currentAccount, this.s, false);
            }
            ((wi1) D04).c(si3.f(this.E), si3.A(this.E), true);
        }
        boolean z = D05 instanceof wi1;
        long j = this.a;
        if (z) {
            wi1 wi1Var2 = (wi1) D05;
            wi1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 == null || (stickerSet2 = N0.emojiset) == null) {
                wi1Var2.c(0L, false, false);
            } else {
                wi1Var2.c(I0(stickerSet2), false, false);
            }
        }
        if (D06 instanceof wi1) {
            TLRPC.ChatFull N02 = getMessagesController().N0(-j);
            if (N02 == null || (stickerSet = N02.stickerset) == null) {
                ((wi1) D06).c(0L, false, false);
            } else {
                ((wi1) D06).d(H0(stickerSet));
            }
        }
        k1();
    }

    public void k1() {
        vi1 vi1Var;
        vi1 vi1Var2;
        this.T = 0;
        this.U = true;
        this.V = 2;
        this.W = 3;
        this.X = 4;
        this.Y = 5;
        this.Z = 6;
        this.a0 = 7;
        this.c0 = 8;
        this.S = 10;
        this.d0 = 9;
        if (this.x != 0 || this.s >= 0 || (this.E instanceof TLRPC.TL_emojiStatusCollectible)) {
            boolean z = this.f0 >= 0;
            this.S = 11;
            this.f0 = 10;
            if (!z && (vi1Var = this.O) != null) {
                vi1Var.i(10);
                this.O.g(this.d0);
            }
        } else {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (vi1Var2 = this.O) != null) {
                vi1Var2.s(i);
                this.O.g(this.d0);
            }
        }
        int i2 = this.S;
        this.e0 = i2;
        this.g0 = i2 + 1;
        this.S = i2 + 3;
        this.h0 = i2 + 2;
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
    public final void l1() {
        SparseIntArray R0;
        int[] iArr;
        int i;
        ayb i2;
        View D0;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (cyb.O0(string) == null || cyb.O0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (cyb.O0(string2) == null || !cyb.O0(string2).o()) {
            string2 = "Dark Blue";
        }
        byb bybVar = cyb.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (bybVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            byb O0 = !this.K ? cyb.O0(str2) : cyb.O0(str);
            this.s0.clear();
            String[] strArr = new String[1];
            String str3 = O0.d;
            R0 = str3 == null ? cyb.R0(null, str3, strArr) : cyb.R0(new File(O0.b), null, strArr);
            iArr = cyb.Zl;
            if (iArr != null) {
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    this.s0.put(i3, iArr[i3]);
                }
            }
            for (i = 0; i < R0.size(); i++) {
                this.s0.put(R0.keyAt(i), R0.valueAt(i));
            }
            i2 = O0.i(false);
            if (i2 != null) {
                i2.d(R0, this.s0);
            }
            this.z0.setColor(cyb.u0(cyb.X6, this.resourceProvider));
            this.I = jv8.e(this.I, this.currentAccount, this.G, this.K);
            D0 = D0(this.T);
            if (D0 instanceof b1c) {
                return;
            }
            ((b1c) D0).setOverrideBackground(this.I);
            return;
        }
        str = string;
        if (!this.K) {
        }
        this.s0.clear();
        String[] strArr2 = new String[1];
        String str32 = O0.d;
        if (str32 == null) {
        }
        iArr = cyb.Zl;
        if (iArr != null) {
        }
        while (i < R0.size()) {
        }
        i2 = O0.i(false);
        if (i2 != null) {
        }
        this.z0.setColor(cyb.u0(cyb.X6, this.resourceProvider));
        this.I = jv8.e(this.I, this.currentAccount, this.G, this.K);
        D0 = D0(this.T);
        if (D0 instanceof b1c) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.b < a1() || !V0()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        d1();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onFragmentCreate() {
        getMediaDataController().a1();
        getNotificationCenter().b(this, rv7.Y2);
        getNotificationCenter().b(this, rv7.s3);
        getNotificationCenter().b(this, rv7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rv7.Y2);
        getNotificationCenter().n(this, rv7.s3);
        getNotificationCenter().n(this, rv7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.d || this.P == null) {
            return;
        }
        int M = bm.M(68.0f) + i4;
        ViewGroup.LayoutParams layoutParams = this.P.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.P.setLayoutParams(layoutParams);
        }
        if (this.P.getPaddingLeft() != i || this.P.getPaddingRight() != i3 || this.P.getPaddingBottom() != i4) {
            this.P.setPadding(i, 0, i3, i4);
        }
        oh0.i(this.N, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), bm.M(68.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            A0();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        uw5 uw5Var = this.mSystemInsets;
        onInsets(uw5Var.a, uw5Var.b, uw5Var.c, uw5Var.d);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(yxb yxbVar) {
        this.r0 = yxbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public final void z0() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        aVar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(cyb.u8) : -1);
        this.actionBar.L((!this.d || this.s == -1) ? getThemedColor(cyb.p8) : -1, false);
    }

    public void b1(int i) {
    }
}
